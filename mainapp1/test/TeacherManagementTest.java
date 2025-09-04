/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author lab_services_student
 */
public class TeacherManagementTest {
    
    public TeacherManagementTest() {
    }
    
    @Before
    public void setUp() {
         outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @After
    public void tearDown() {
        System.setOut(originalOut);
        System.setIn(System.in);
    }

    private void provideInput(String data) {
        ByteArrayInputStream testIn = new ByteArrayInputStream(data.getBytes());
        System.setIn(testIn);
    }

    // ------------------ TESTS ------------------

    @Test
    public void testAddTeacher() {
        provideInput("1\nJohn Doe\nT001\n3\n"); // 1=Add, Name, ID, 3=Exit
        TeacherManagement.main(null);

        String output = outContent.toString();
        assertTrue(output.contains("Teacher added successfully!"));
    }

    @Test
    public void testViewTeachers() {
        provideInput("1\nJane Smith\nT002\n2\n3\n"); // Add teacher, View, Exit
        TeacherManagement.main(null);

        String output = outContent.toString();
        assertTrue(output.contains("Name: Jane Smith, ID: T002"));
    }

    @Test
    public void testInvalidChoice() {
        provideInput("9\n3\n"); // Invalid menu option, then exit
        TeacherManagement.main(null);

        String output = outContent.toString();
        assertTrue(output.contains("Invalid choice"));
    }

}

