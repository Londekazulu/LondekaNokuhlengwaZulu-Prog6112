/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mainapp1;

import java.util.Scanner;
import teacher1.TeacherManagement;
import tvstream.Tvstream;


public class Mainapp1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Welcome to the Application =====");
            System.out.println("1. Teacher Management");
            System.out.println("2. TV Stream Management");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            String choice = input.nextLine();

            switch (choice) {
                case "1":
                    TeacherManagement.main(null); // call Teacher Management program
                    break;
                case "2":
                    Tvstream.main(null); // call TV Stream program
                    break;
                case "3":
                    System.out.println("Exiting program... Goodbye!");
                    input.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}

       
