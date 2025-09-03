/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa_midterm_exam;

/**
 *
 * @author User
 */
public class Car{
    String Name;
    String Model;
    int Year;
    String Color;


//constructor to initialize this car properties
public Car(String name,String model,int year,String color){
        this.Name = Name;
        this.Model = Model;
        this.Year = Year;
        this.Color = Color;
}

//Method to display car details
public void display(){
    System.out.println("Name: " + Name);
    System.out.println("model: " + Model);
    System.out.println("Year:" + Year);
    System.out.println("Color: " + Color);
}

    void displays() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
public class Main{
    public Main(String[] args){
        //Create on an array of Car object with an element
        Car[] Cars = new Car[1];
        
        //Initials the single Car object with properties
        Cars[0] = new Car("Toyota", "Camry", 2012, "Red");
        
        //Display the Car details
        Cars[0].displays();
    }
}
        
    
    
    

    
