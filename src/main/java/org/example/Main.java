package org.example;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static void main() {

      /*  int customerAge = 7;


        if (customerAge >= 6 && customerAge <=18){
            System.out.println("სკოლის მოსწავლის ბარათი");
        } 
        else if (customerAge >=19 && customerAge <=24){
            System.out.println("სტუდენტის ბარათი");
        }
        else if (customerAge >= 25 && customerAge <=64) {
            System.out.println("ბიზნეს ბარათი");
        }
        else if (customerAge > 64) {
            System.out.println("საპენსიო ბარათი");
        }
        else {
            System.out.println("ვერ გახსნის ბარათს");
        } */



       /* int finalScore = 85;

        if (finalScore >= 90){
            System.out.println("C დონის სერტიფიკატი");
        }
        else if (finalScore >= 80 ) {
            System.out.println("B დონის სერტიფიკატი");
        }
        else if (finalScore >= 70) {
            System.out.println("A დონის სერტიფიკატი");
        }
        else {
            System.out.println("ვერ გადმოგეცემათ სერტიფიკატი");
        }

        */

        int minAge = 22;

        int currentAge = 21;
       /*f (currentAge < minAge){
        //  System.out.println("არა");}//

        else {
                System.out.println("კი");
            }
     */
       /* int customerAge = 35;
        if (customerAge >= 6 && customerAge <= 18){
            System.out.println("სკოლა");
        }
         if (customerAge >= 19 && customerAge <= 24) {
            System.out.println("სტუდენტი");
        }
         if (customerAge >= 25 && customerAge <= 64) {
            System.out.println("ბიზნეს");
        }
        if (customerAge > 65){
            System.out.println("პენსია");
        }
        else {
            System.out.println("არა");
        }

        */
//        char grade ='B';
//
//        switch (grade){
//            case 'A':
//                System.out.println("ყოჩაღ A");
//                break;
//            case 'B':
//                System.out.println("საშუალო B");
//                break;
//            case 'C':
//                System.out.println("არაუშავს C");
//                break;
//            default:
//                System.out.println("არ გაიცემა სერტიფიკატი");
//        }


        String []names ={"ნიკა","გიორგი","ვასილი"};
        ArrayList<Character>arr = new ArrayList<Character>();

        for (int i=0; i< names.length; i++){
            System.out.println(names[i]);
            for (int j=0; j<names[i].length(); j++){
                arr.add(names[i].charAt(j));
                System.out.println(" ასოებზე დაატრიალა ");
            }


        }

        System.out.println("მასივებს შევეშვი ეხლა გადავედი არაიზე");

        System.out.println(arr);



    }

}