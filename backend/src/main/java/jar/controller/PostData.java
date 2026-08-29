package jar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jar.model.Student;
import jar.service.StudentService;

@RestController
public class PostData {

    @Autowired
    StudentService service;

    @PostMapping("/api/post")
    String p(@RequestBody Student s) {
        return service.addStudent(s);
    }
}
