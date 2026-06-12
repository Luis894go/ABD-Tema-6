package com.example.student;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/student")
@CrossOrigin(origins = "*")
public class StudentController {
  private final StudentRepository repository;
  public StudentController(StudentRepository repository){ this.repository = repository; }
  @GetMapping("/all") public List<Student> all(){ return repository.findAll(); }
  @GetMapping("/search/{id}") public Student search(@PathVariable Long id){ return repository.findById(id).orElse(null); }
  @PostMapping("/create") public Student create(@RequestBody Student student){ return repository.save(student); }
  @PutMapping("/update/{id}") public Student update(@PathVariable Long id, @RequestBody Student student){
    student.setId(id); return repository.save(student);
  }
  @DeleteMapping("/delete/{id}") public void delete(@PathVariable Long id){ repository.deleteById(id); }
}
