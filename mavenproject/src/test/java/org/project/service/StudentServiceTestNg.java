package org.project.service;

import org.project.model.Student;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class StudentServiceTestNg {

    private StudentService service;

    // Runs before every test case
    @BeforeMethod
    public void setUp() {

        service = new StudentService();
        service.addStudent(
                new Student(101, "Rahul", "CSE", 85)
        );
        System.out.println("\nTestNg pass cases : \n");
    }

    // 1. Test Add Student
//    @Test
//    public void testAddStudent() {
//
//        Student student =
//                new Student(102, "Arun", "ECE", 90);
//
//        service.addStudent(student);
//
//        Student result = service.searchStudent(102);
//
//        Assert.assertNotNull(result);
//        Assert.assertEquals(result.getName(), "Arun");
//
//        System.out.println("Add Student Test Passed");
//    }

    // 2. Test Search Student
    @Test
    public void testSearchStudent() {

        Student result = service.searchStudent(101);

        Assert.assertNotNull(result);
        Assert.assertEquals(result.getName(), "Rahul");
        Assert.assertEquals(result.getDepartment(), "CSE");

        System.out.println("Search Student Test Passed");
    }

    // 3. Test Search Invalid Student
    @Test
    public void testSearchInvalidStudent() {

        Student result = service.searchStudent(999);

        Assert.assertNull(result);

        System.out.println("Invalid Search Test Passed");
    }

    // 4. Test Update Student
    @Test
    public void testUpdateStudent() {

        service.updateStudent(
                101, "Rahul Kumar", "ECE", 95
        );

        Student result = service.searchStudent(101);

        Assert.assertEquals(result.getName(), "Rahul Kumar");
        Assert.assertEquals(result.getDepartment(), "ECE");
        Assert.assertEquals(result.getMarks(), 95.0);

        System.out.println("Update Student Test Passed");
    }

    // 5. Test Delete Student
    @Test
    public void testDeleteStudent() {

        service.deleteStudent(101);

        Student result = service.searchStudent(101);

        Assert.assertNull(result);

        System.out.println("Delete Student Test Passed");
    }

    // 6. Test Duplicate Student ID
    @Test
    public void testDuplicateStudent() {

        int before = service.searchStudent(101) != null ? 1 : 0;

        service.addStudent(
                new Student(101, "Arun", "ECE", 90)
        );

        Student result = service.searchStudent(101);

        Assert.assertNotNull(result);
        Assert.assertEquals(result.getName(), "Rahul");

        System.out.println("Duplicate Student Test Passed");
    }

    // 7. Test Update Invalid Student
    @Test
    public void testUpdateInvalidStudent() {

        service.updateStudent(
                999, "Arun", "ECE", 90
        );

        Assert.assertNull(service.searchStudent(999));

        System.out.println("Invalid Update Test Passed");
    }

    // 8. Test Delete Invalid Student
    @Test
    public void testDeleteInvalidStudent() {

        int before = service.searchStudent(101) != null ? 1 : 0;

        service.deleteStudent(999);

        Assert.assertNotNull(service.searchStudent(101));

        System.out.println("Invalid Delete Test Passed");
    }
}
