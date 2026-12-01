/*1. Create a class called Time that has separate data member for hours, minutes and seconds.  
Define member functions to perform the following tasks:  
to display the time in the format hh: mm: ss.   
to add times passed as arguments.   
to check which among two times passed as arguments is greater.  
Write a program to test the class and its functions. Use constructor to initialize the instance  
variables of the class Time.*/

// Create a class called Time. 

import java.util.Scanner;

class Time{
    // Separate data members for hours, minutes, and seconds
    int hours, minutes, seconds;

    // Constructor to initialize instance variables
    public Time(int hours, int minutes, int seconds){
        // '/' gives you the quotient and '%' gives you the remainder
        // by dividing by 60 % you remove the minutes to get the seconds from the seconds suppose you have 75 seconds to make it one full minute divide % it by 60 what ever left off is the seconds
        // anything modulus 60 gives you the seconds
        //  when the number is less than 60, it stays the same as 60 fits less than it zero/0 times gives the same remainder as the dividend
        // In Java, the division operator / has higher precedence than the addition operator + in stack
        // % 60 gives you the total seconds removing the minutes and / 60 gives you the total minutes. 
        // seconds / 60 gives you the quotient 
        // 60 minutes = 1 hour, % 60 removes the hours from the minutes.
        // 3,600 seconds in one hour so (hours * 3600) coverts the hours in seconds
        // (totalSeconds % 3600) / 60 removes the hours and seconds and gives you the remaining minutes 
        // totalSeconds % 3600 gives the total seconds remving the hours
        // (totalSeconds % 3600) % 60 removes the hours and minutes and gives you the remaining seconds

        int totalSeconds = (hours * 3600) + (minutes * 60) + seconds;

        this.hours = totalSeconds / 3600; // removes the minutes and seconds
        this.minutes = (totalSeconds % 3600) / 60; // removes the seconds from the minutes
        this.seconds = (totalSeconds % 3600) % 60; // removes the minutes from the seconds 

    }

    // i. to display the time in the format hh: mm: ss. 
    // print as a 2-digit number, padded with a zero if needed
    public void displayTime() { // We can only concatenate a String with another String, a number, a boolean, or an object (which gets converted to a String). void is not a value.
        System.out.printf("%02d:%02d:%02d", hours, minutes, seconds);
    }

    // ii. to add times passed as arguments. 
    // In Java, you can pass objects as arguments to methods
    // a method can return an object of a class.
    public static Time addTimes(Time t1, Time t2){
        int totalSeconds = t1.seconds + t2.seconds;
        int totalMinutes = t1.minutes + t2.minutes;
        int totalHours = t1.hours + t2.hours;
        
        return new Time(totalHours, totalMinutes, totalSeconds);
    }

    // to check which among two times passed as arguments is greater.  
    public static void compareTimes(Time t1, Time t2){
        int totalSeconds1 = (t1.hours * 3600) + (t1.minutes * 60) + t1.seconds;
        int totalSeconds2 = (t2.hours * 3600) + (t2.minutes * 60) + t2.seconds;

        if (totalSeconds1 > totalSeconds2) {
            System.out.print("Time 1 ");
            t1.displayTime();
            System.out.print(" is greater than Time 2 ");
            t2.displayTime();
        }else if(totalSeconds1 < totalSeconds2){
            System.out.print("Time 2 ");
            t2.displayTime();
            System.out.print(" is greater than Time 1 ");
            t1.displayTime();
        }else{
            System.out.println("Both times " + "Time 1 " + totalSeconds1 + " and " + "Time 2 " + totalSeconds2 + " are equal.");
        }
    }
}

public class TimeTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter details for Time 1:");
        System.out.print("Hours: ");
        int h1 = sc.nextInt();
        System.out.print("Minutes: ");
        int m1 = sc.nextInt();
        System.out.print("Seconds: ");
        int s1 = sc.nextInt();
        Time t1 = new Time(h1, m1, s1);

        // Input for Time 2
        System.out.println("\nEnter details for Time 2:");
        System.out.print("Hours: ");
        int h2 = sc.nextInt();
        System.out.print("Minutes: ");
        int m2 = sc.nextInt();
        System.out.print("Seconds: ");
        int s2 = sc.nextInt();
        Time t2 = new Time(h2, m2, s2);

        System.out.print("Time 1: "); 
        t1.displayTime();
        System.out.println();

        System.out.print("Time 2: "); 
        t2.displayTime();
        System.out.println();

        // Static methods belong to the Class. Non-static methods belong to the Object

        Time t3 = Time.addTimes(t1, t2);
        System.out.print("\nSum of Time 1 and Time 2: ");
        t3.displayTime();

        System.out.println();

        Time.compareTimes(t1, t2);

        sc.close();
    }
}

/*
Enter details for Time 1:
Hours: 67
Minutes: 68
Seconds: 69

Enter details for Time 2:
Hours: 05
Minutes: 34
Seconds: 143
Time 1: 68:09:09
Time 2: 05:36:23

Sum of Time 1 and Time 2: 73:45:32
Time 1 68:09:09 is greater than Time 2 05:36:23
*/