package com.jeeva.StudentProject.service;

import com.jeeva.StudentProject.dto.AddStudentRequestDTO;
import com.jeeva.StudentProject.dto.StudentDTO;

import java.awt.print.Pageable;
import java.util.List;
import java.util.Map;

public interface StudentService {

    List<StudentDTO> getAllStudents();

    StudentDTO getStudentById(Long id);

    StudentDTO createNewStudent(AddStudentRequestDTO addStudentRequestDTO);

    void deleteStudentById(Long id);

    StudentDTO updateStudent(Long id, AddStudentRequestDTO addStudentRequestDTO);

    StudentDTO updatePartialStudent(Long id, Map<String, Object> updates);

    List<StudentDTO> createStudents(List<AddStudentRequestDTO> students);
}
