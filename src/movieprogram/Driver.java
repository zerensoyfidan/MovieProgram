/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieprogram;
import java.util.Scanner;

//Driver class for the main method
public class Driver {
    
     public static void main(String[] args) {
        
        Scanner input= new Scanner(System.in);
        boolean control=true;  //Control variable to control the while loop
        MovieProgram mp=new MovieProgram();
        
        //While loop prints the menu while control is true
        while(control){
            System.out.println("What do you want to do(Choose a number): ");
            System.out.println("1.Add to List\n2.Delete from List\n3.Search Movie\n4.Print List\n5.Exit Program");
            int choice=input.nextInt();
            input.nextLine();
            
            //Switch case directs the program to the choosen methods
            switch(choice){
                case 1:      //If choice is 1, add method runs
                    mp.add(input);
                    break;
                case 2:     //If choice is 2, delete method runs
                    mp.delete(input);
                    break;   
                case 3:    //If choice is 3, search method runs
                    mp.search(input);
                    break;
                case 4:   //If choice is 4, print method runs
                    mp.print(input);
                    break;
                case 5:  //If choice is 5, exit method runs
                    mp.exit();
                    control=false;  //Control is set to false so while loop finishes
                    break;
            }
        }
    }
}
