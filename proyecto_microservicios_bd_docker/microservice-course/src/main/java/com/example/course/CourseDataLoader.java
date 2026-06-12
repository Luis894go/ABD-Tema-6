package com.example.course;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
@Component
public class CourseDataLoader implements CommandLineRunner {
  private final CourseRepository repository;
  public CourseDataLoader(CourseRepository repository){this.repository=repository;}
  @Override public void run(String... args){
    if(repository.count()==0){
      repository.save(new Course(null,"Programación","Ing. María"));
      repository.save(new Course(null,"Base de Datos","Ing. Carlos"));
      repository.save(new Course(null,"Redes","Ing. José"));
    }
  }
}
