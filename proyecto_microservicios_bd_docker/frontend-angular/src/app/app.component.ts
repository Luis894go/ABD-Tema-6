import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

interface Student { id?: number; name: string; lastname: string; age: number; email: string; idCourse: number; }
interface Course { id?: number; name: string; teacher: string; }

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit {
  students: Student[] = [];
  courses: Course[] = [];
  studentForm: Student = { name: '', lastname: '', age: 0, email: '', idCourse: 1 };
  courseForm: Course = { name: '', teacher: '' };
  editingStudentId: number | null = null;
  editingCourseId: number | null = null;

  constructor(private http: HttpClient) {}
  ngOnInit() { this.loadStudents(); this.loadCourses(); }

  loadStudents() { this.http.get<Student[]>('/api/student/all').subscribe(data => this.students = data); }
  loadCourses() { this.http.get<Course[]>('/api/courses/all').subscribe(data => this.courses = data); }

  saveStudent() {
    if (this.editingStudentId) {
      this.http.put(`/api/student/update/${this.editingStudentId}`, this.studentForm).subscribe(() => { this.loadStudents(); this.resetStudent(); });
    } else {
      this.http.post('/api/student/create', this.studentForm).subscribe(() => { this.loadStudents(); this.resetStudent(); });
    }
  }
  editStudent(s: Student) { this.editingStudentId = s.id || null; this.studentForm = { name: s.name, lastname: s.lastname, age: s.age, email: s.email, idCourse: s.idCourse }; }
  deleteStudent(id?: number) { if(id && confirm('¿Eliminar estudiante?')) this.http.delete(`/api/student/delete/${id}`).subscribe(() => this.loadStudents()); }
  resetStudent() { this.editingStudentId = null; this.studentForm = { name: '', lastname: '', age: 0, email: '', idCourse: 1 }; }

  saveCourse() {
    if (this.editingCourseId) {
      this.http.put(`/api/courses/update/${this.editingCourseId}`, this.courseForm).subscribe(() => { this.loadCourses(); this.resetCourse(); });
    } else {
      this.http.post('/api/courses/create', this.courseForm).subscribe(() => { this.loadCourses(); this.resetCourse(); });
    }
  }
  editCourse(c: Course) { this.editingCourseId = c.id || null; this.courseForm = { name: c.name, teacher: c.teacher }; }
  deleteCourse(id?: number) { if(id && confirm('¿Eliminar curso?')) this.http.delete(`/api/courses/delete/${id}`).subscribe(() => this.loadCourses()); }
  resetCourse() { this.editingCourseId = null; this.courseForm = { name: '', teacher: '' }; }
}
