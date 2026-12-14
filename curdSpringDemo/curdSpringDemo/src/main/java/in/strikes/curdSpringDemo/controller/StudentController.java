package in.strikes.curdSpringDemo.controller;

import in.strikes.curdSpringDemo.entity.Student;
import in.strikes.curdSpringDemo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private StudentService studentService;
     public StudentController(StudentService studentService){ //constuctor injection
         this.studentService = studentService;

     }


    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){


        //System.out.println(student.getName());
        //System.out.println(student.getEmail());
        Student createdStudent = studentService.createStudent(student);



        return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent);



    }

    @GetMapping("/get")
    public ResponseEntity<Student> getStudent(@RequestParam Long id){
         Student studentResp=studentService.getStudent(id);
         if(studentResp == null){
             return  ResponseEntity.notFound().build();

         }
         return ResponseEntity.ok(studentResp);


    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getAllStudent(){
        List<Student> studentsList=studentService.getAllStudent();
        if(studentsList.isEmpty()){
            return  ResponseEntity.notFound().build();

        }
        return ResponseEntity.ok(studentsList);



    }

    @PutMapping("/update")
    public ResponseEntity<Student> updateStudent(@RequestParam Long id, @RequestBody Student studentReq){
        Student studentResp=studentService.updateStudent(id, studentReq);
        if(studentResp == null){
            return  ResponseEntity.notFound().build();

        }
        return ResponseEntity.ok(studentResp);


    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteStudent(@RequestParam Long id){
         Boolean isDeleted= studentService.deleteStudent(id);
         if(!isDeleted){
             return ResponseEntity.notFound().build();
         }
         return ResponseEntity.ok("Record deleted");


    }

    @PatchMapping("/delete-soft")
    public ResponseEntity<String>  deleteStudnetSoftly(@RequestParam  long id){
         Boolean isDeleted= studentService.deleteStudentSoftly(id);
         if (!isDeleted){
             return ResponseEntity.notFound().build();
         }
         return ResponseEntity.ok("record deleted");

    }


}
