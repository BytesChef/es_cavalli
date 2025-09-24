package com.example;

import java.util.ArrayList;

/**
 * Hello world!
 */


   
    import java.util.ArrayList;

    public class GaraCavalli {
    
        public static void main(String[] args) throws InterruptedException {    
            Cavallo cavallo1 = new Cavallo("Cavallo1");
            Cavallo cavallo2 = new Cavallo("Cavallo2");
            Cavallo cavallo3 = new Cavallo("Cavallo3");
            Cavallo cavallo4 = new Cavallo("Cavallo4");
    
            cavallo1.start();
            cavallo2.start();
            cavallo3.start();
            cavallo4.start();
    

            cavallo1.join();
            cavallo2.join();
            cavallo3.join();
            cavallo4.join();
    
            System.out.println("Classifica finale:");
            ArrayList<String> classifica = Cavallo.getClassifica();
            for (int i = 0; i < classifica.size(); i++) {
                System.out.println((i + 1) + "  posto: " + classifica.get(i));
            }
        }
    }
