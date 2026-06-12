package com.example.student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
@Component
public class StudentDataLoader implements CommandLineRunner {
  private final StudentRepository repository;
  public StudentDataLoader(StudentRepository repository){this.repository=repository;}
  @Override public void run(String... args){
    if(repository.count()==0){
      repository.save(new Student(null,"Luis","Gomez",24,"luis@email.com",1L));
      repository.save(new Student(null,"Ana","Lopez",21,"ana@email.com",2L));
      repository.save(new Student(null,"Carlos","Perez",22,"carlos@email.com",3L));
    }
  }
}
