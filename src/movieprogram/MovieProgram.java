/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package movieprogram;
import java.util.Scanner;
import java.util.ArrayList;

//MovieProgram class is for the methods
public class MovieProgram {
    ArrayList<Movie> movies=new ArrayList<>();
    
    /*Add method asks the user for movie name,
      release date and rating. Then adds movie to the ArrayList*/
    public void add(Scanner input){
        System.out.println("Enter movie name: ");
        String name=input.nextLine();
        System.out.println("Enter release year: ");
        int year=input.nextInt();
        System.out.println("Enter your rating(out of 5): ");
        double rating=input.nextDouble();
        
        Movie movie=new Movie(name,year,rating);  //Creating a new movie object to store the information
        movies.add(movie);                        // Adds said movie to the movies ArrayList
        System.out.println(name+" is succesfully added to your list!\n");
    }
    
    /*Delete methods takes a movie name from the user
    and deletes movie from the ArrayList*/
    public void delete(Scanner input){
        boolean found=false;                 //boolean variable to keep track if the movie is found
        System.out.println("Enter movie name: ");
        String name=input.nextLine();
        
        //For loop traverses through the ArrayList
       for(int i=0;i<movies.size();i++){
           if(movies.get(i).name.equals(name)){   //Checks if variable "name" matches with the movie name
               movies.remove(i);                 //Removes the movie from ArrayList
               System.out.println(name+" is deleted from your list\n");
               found=true;  
               return;
           }
           
           if(!found){
               System.out.println("Movie not found\n");
           }
       }
    }
    
    /*Search method takes a movie name from the user
   then searches given movie */
    public void search(Scanner input){
        boolean found=false;            //boolean variable to keep track if the movie is found
        System.out.println("Movie name: ");
        String name=input.nextLine();
         
        //For loop traverses through the ArrayList
        for(int i=0;i<movies.size();i++){
            if(movies.get(i).name.equals(name)){
                System.out.println(name+" is in your list\n");
                found=true;
                return;
            }
            
            if(!found){
               System.out.println(name+" is not on your list\n"); 
            }
        }
    }
    
    /*Print method prints the ArrayList with movie name,
    release date and rating */
    public void print(Scanner input){
        System.out.println("Printing your movie list: ");
        
        for(int i=0;i<movies.size();i++){
            System.out.println("Name: "+ movies.get(i).name+"\nRelease Date: "+movies.get(i).year+"\nYour Rating: "+movies.get(i).rating+"\n");
        }
    }
    public void exit(){
        System.out.println("Exiting program...");
    }
}
