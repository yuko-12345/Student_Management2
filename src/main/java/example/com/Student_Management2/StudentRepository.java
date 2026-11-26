package example.com.Student_Management2;

import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StudentRepository {
    @Select("SELECT * FROM student WHERE name = #{name}")
    Student searchByName(String name);

    //追加：全権取得
    @Select("SELECT * FROM student WHERE id = #{id}")
    Student searchById(Integer id);

    @Select("SELECT * FROM student")
    List<Student> searchAll();

    @Insert("INSERT INTO student (name, age, email, grade) values(#{name}, #{age}, #{email}, #{grade})")
    void registerStudent(Student student);

    @Update("UPDATE student SET name = #{name}, age = #{age}, email = #{email}, grade = #{grade} WHERE id = #{id}")
    void updateStudent(Student student);

    @Delete("DELETE FROM student WHERE id = #{id}")
    void deleteStudentById(Integer id);
}