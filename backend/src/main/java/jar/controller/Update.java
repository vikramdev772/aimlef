package jar.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jar.model.Student;
import jar.service.StudentService;

@RestController
@RequestMapping("/update")
public class Update {

    @Autowired
    StudentService service;

    @PutMapping("/{id}")
    Map<Object, Object> updateStudent(
            @PathVariable Long id,
            @RequestBody Student d) {

        return service.updateStudent(id, d);
    }
}
