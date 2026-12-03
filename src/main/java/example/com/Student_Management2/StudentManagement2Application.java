package example.com.Student_Management2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.util.List;

@SpringBootApplication
@RestController
public class StudentManagement2Application {

    @Autowired
    private StudentRepository repository;

    public static void main(String[] args) {
        SpringApplication.run(StudentManagement2Application.class, args);
    }

    //idで取得
    @GetMapping("/student/{id}")
    public Student getStudentById(@PathVariable Integer id) {
        return repository.searchById(id);

    }

    //追加：一覧取得
    @GetMapping("/student")
    public List<Student> getAllStudents() {
        return repository.searchAll();
    }

    // 登録
    @PostMapping("/student")
    public void registerStudent(Student student) {
        repository.registerStudent(student);
    }

    // 更新
    @PatchMapping("/student")
    public void updateStudent(Student student) {
        System.out.println("name=" + student.getName() + ", email=" + student.getEmail());
        repository.updateStudent(student);

    }

    //　削除
    @DeleteMapping("/student/{id}")
    public void deleteStudentById(@PathVariable Integer id) {
        repository.deleteStudentById(id);
    }
}
