package com.example.student;
import jakarta.persistence.*;
@Entity
@Table(name = "students")
public class Student {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String name;
  private String lastname;
  private Integer age;
  private String email;
  private Long idCourse;
  public Student() {}
  public Student(Long id, String name, String lastname, Integer age, String email, Long idCourse) { this.id=id; this.name=name; this.lastname=lastname; this.age=age; this.email=email; this.idCourse=idCourse; }
  public Long getId(){return id;} public void setId(Long id){this.id=id;}
  public String getName(){return name;} public void setName(String name){this.name=name;}
  public String getLastname(){return lastname;} public void setLastname(String lastname){this.lastname=lastname;}
  public Integer getAge(){return age;} public void setAge(Integer age){this.age=age;}
  public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
  public Long getIdCourse(){return idCourse;} public void setIdCourse(Long idCourse){this.idCourse=idCourse;}
}
