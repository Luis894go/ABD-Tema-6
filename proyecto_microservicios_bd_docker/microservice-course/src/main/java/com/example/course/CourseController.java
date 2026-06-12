package com.example.course;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "*")
public class CourseController {
  private final CourseRepository repository;
  public CourseController(CourseRepository repository){ this.repository = repository; }
  @GetMapping("/all") public List<Course> all(){ return repository.findAll(); }
  @GetMapping("/search/{id}") public Course search(@PathVariable Long id){ return repository.findById(id).orElse(null); }
  @PostMapping("/create") public Course create(@RequestBody Course course){ return repository.save(course); }
  @PutMapping("/update/{id}") public Course update(@PathVariable Long id, @RequestBody Course course){ course.setId(id); return repository.save(course); }
  @DeleteMapping("/delete/{id}") public void delete(@PathVariable Long id){ repository.deleteById(id); }
}
