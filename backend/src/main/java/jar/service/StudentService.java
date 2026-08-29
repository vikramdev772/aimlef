package jar.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jar.model.Student;
import jar.repo.StudentRepo;

@Service
public class StudentService {

    @Autowired
    StudentRepo db;

    public String addStudent(Student s) {
        Student data = new Student();
        data.setName(s.getName());
        data.setEmail(s.getEmail());
        data.setIp(s.getIp());
        db.save(data);

        return "user added successfully ... ✅ : " + s.getName();
    }

    public Map<Object, Object> updateStudent(Long id, Student d) {
        Map<Object, Object> res = new HashMap<>();
        Student entity = db.findById(id).orElse(null);

        if (entity == null) {
            res.put("status", 404);
            res.put("msg", "user not found");
            return res;
        }

        String x = d.getName();
        String y = d.getEmail();
        String z = d.getIp();
        entity.setName(x);
        entity.setEmail(y);
        entity.setIp(z);

        db.save(entity);

        res.put("status", 200);
        res.put("name", x);
        res.put("email", y);
        res.put("msg", "user updated successfully");
        return res;
    }
}
