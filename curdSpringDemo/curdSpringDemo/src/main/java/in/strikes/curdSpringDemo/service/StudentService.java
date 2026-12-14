package in.strikes.curdSpringDemo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import in.strikes.curdSpringDemo.entity.Student;
import in.strikes.curdSpringDemo.repository.StudentRepository;

@Component
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;


    }

    public Student createStudent(Student studentReq) {
          studentReq.setDeleted(false);
        Student studentResp = studentRepository.save(studentReq);


        return studentResp;

    }

    public Student getStudent(Long id) {
        Optional<Student> studentResp = studentRepository.findByIdAndDeletedIsFalse(id);
        if (studentResp.isPresent()) {
            return studentResp.get();

        }
        return null;

    }

    public List<Student> getAllStudent() {
        List<Student> studentList = studentRepository.findByDeletedIsFalse();
        return studentList;

    }

    public Student updateStudent(Long id, Student studentReq) {
        Optional<Student> exitingStudent= studentRepository.findByIdAndDeletedIsFalse(id);
        if (exitingStudent.isEmpty()) {
            return null;


        }
        Student studentToSave=exitingStudent.get();
        studentToSave.setName(studentReq.getName());
        studentToSave.setRollNo(studentReq.getRollNo());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setEmail(studentReq.getEmail());
        studentToSave.setSubject(studentReq.getSubject());
        studentToSave.setDeleted(false);
        return studentRepository.save(studentToSave);
    }

    public Boolean deleteStudent(Long id){
        Boolean isStudent= studentRepository.existsById(id);

        if(!isStudent)  return false;

        studentRepository.deleteById(id);

        return true;


    }

    public Boolean deleteStudentSoftly(Long id) {

        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);

        if (existingStudent.isEmpty()) {
            return false;
        }
        Student studentToSave = existingStudent.get();
        studentToSave.setDeleted(true);
        studentRepository.save(studentToSave);
        return true;
    }


}

