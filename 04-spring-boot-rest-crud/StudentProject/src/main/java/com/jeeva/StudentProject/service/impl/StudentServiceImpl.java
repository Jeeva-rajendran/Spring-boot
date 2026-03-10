package com.jeeva.StudentProject.service.impl;

import com.jeeva.StudentProject.dto.AddStudentRequestDTO;
import com.jeeva.StudentProject.dto.StudentDTO;
import com.jeeva.StudentProject.entity.Student;
import com.jeeva.StudentProject.repository.StudentRepository;
import com.jeeva.StudentProject.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.awt.print.Pageable;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDTO> getAllStudents() {

        List<Student> students = studentRepository.findAll();
        return students.
                stream()
                .map(student -> modelMapper.map(
                        student, StudentDTO.class
                )).toList();
    }

    @Override
    public StudentDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found with id " + id));
        return modelMapper.map(student, StudentDTO.class);

    }

    @Override
    public StudentDTO createNewStudent(AddStudentRequestDTO addStudentRequestDTO) {

        Student newStudent = modelMapper.map(addStudentRequestDTO, Student.class);
        Student student = studentRepository.save(newStudent);
        return modelMapper.map(student, StudentDTO.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student does not Exists by id :" + id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDTO updateStudent(Long id, AddStudentRequestDTO addStudentRequestDTO) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id " + id));
        modelMapper.map(addStudentRequestDTO, student);
        student = studentRepository.save(student);
        return modelMapper.map(student, StudentDTO.class);
    }

    @Override
    public StudentDTO updatePartialStudent(Long id, Map<String, Object> updates) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id " + id));
        updates.forEach((field, value) -> {
            switch (field){
                case "first_name" :
                    student.setFirst_name((String) value);
                    break;
                case "last_name" :
                    student.setLast_name((String) value);
                    break;
                case "email":
                    student.setEmail((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("Field is not supported");
            }
        });

        Student savedStudent = studentRepository.save(student);
        return modelMapper.map(savedStudent, StudentDTO.class);
    }

    @Override
    public List<StudentDTO> createStudents(List<AddStudentRequestDTO> students) {

        List<Student> studentList = students.stream()
                .map(dto -> modelMapper.map(dto, Student.class))
                .toList();

        List<Student> savedStudents = studentRepository.saveAll(studentList);

        return savedStudents.stream()
                .map(student -> modelMapper.map(student, StudentDTO.class))
                .toList();
    }
}
