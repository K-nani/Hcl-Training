
package org.project.service;

import org.project.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {

    private StudentService service;

    @BeforeEach
    void setUp() {
        service = new StudentService();
        System.out.println("Junit test cases : \n");
    }

    // Test Case 1: Add Student
    @Test
    void testAddStudent() {

        Student s = new Student(101, "Rahul", "CSE", 85);

        service.addStudent(s);

        Student result = service.searchStudent(101);

        assertNotNull(result);
        assertEquals("Rahul", result.getName());
        assertEquals("CSE", result.getDepartment());
        assertEquals(85, result.getMarks());
    }

//    // Test Case 2: Search Existing Student
//    @Test
//    void testSearchStudent() {
//
//        Student s = new Student(102, "Arun", "ECE", 90);
//
//        service.addStudent(s);
//
//        Student result = service.searchStudent(102);
//
//        assertNotNull(result);
//        assertEquals("Arun", result.getName());
//    }
//
//    // Test Case 3: Search Non-existing Student
//    @Test
//    void testSearchInvalidStudent() {
//
//        Student result = service.searchStudent(999);
//
//        assertNull(result);
//    }
//
//    // Test Case 4: Update Student
//    @Test
//    void testUpdateStudent() {
//
//        Student s = new Student(103, "Kiran", "CSE", 70);
//
//        service.addStudent(s);
//
//        service.updateStudent(103, "Kiran Kumar", "IT", 95);
//
//        Student result = service.searchStudent(103);
//
//        assertNotNull(result);
//        assertEquals("Kiran Kumar", result.getName());
//        assertEquals("IT", result.getDepartment());
//        assertEquals(95, result.getMarks());
//    }
//
//    // Test Case 5: Update Non-existing Student
//    @Test
//    void testUpdateInvalidStudent() {
//
//        service.updateStudent(999, "Test", "CSE", 80);
//
//        assertNull(service.searchStudent(999));
//    }
//
//    // Test Case 6: Delete Student
//    @Test
//    void testDeleteStudent() {
//
//        Student s = new Student(104, "Ravi", "MECH", 75);
//
//        service.addStudent(s);
//
//        service.deleteStudent(104);
//
//        assertNull(service.searchStudent(104));
//    }
//
//    // Test Case 7: Delete Non-existing Student
//    @Test
//    void testDeleteInvalidStudent() {
//
//        assertDoesNotThrow(() -> service.deleteStudent(999));
//    }
//
//    // Test Case 8: Duplicate Student ID
//    @Test
//    void testDuplicateStudentId() {
//
//        Student s1 = new Student(105, "Rahul", "CSE", 85);
//        Student s2 = new Student(105, "Arun", "ECE", 90);
//
//        service.addStudent(s1);
//        service.addStudent(s2);
//
//        Student result = service.searchStudent(105);
//
//        assertNotNull(result);
//        assertEquals("Rahul", result.getName());
//        assertEquals("CSE", result.getDepartment());
//    }

}
