package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] names = new String[5];
        String[] subj = {"Math", "Science", "English"};
        int[][] grades = new int[5][3];

        // get student name and grades

        for (int i = 0; i < 5; i++) {

            names[i] = scanner.nextLine();
            for (int j = 0; j < 3; j++) {
                grades[i][j] = scanner.nextInt();
                while (0 > grades[i][j] || grades[i][j] > 100) {
                    System.out.println("invalid grade\n" +" grade from: 0 to 100\n ");
                    grades[i][j] = scanner.nextInt();
                }
            }
            scanner.nextLine();
        }

        int choose;
        do {
            System.out.println("========== Student Grade Manager ==========\n" +
                    "\n" +
                    "            1. Students Names\n" +
                    "            2. Students Grades\n" +
                    "            3. Search Student by Name\n" +
                    "            4. Count Passed Students\n" +
                    "            0. Exit\n" +
                    "\n" +
                    "            Choose an option:");
             choose = scanner.nextInt();
            // students names
            if (choose == 1) {
                for (int i = 0; i < 5; i++) {
                    System.out.print("  " + names[i] + "      ");
                    System.out.println();
                }
             //Students Grades
            } else if (choose == 2) {
                System.out.print("student   ");
                for (int i = 0; i < 3; i++) {
                    System.out.print(subj[i] + "    ");
                }
                System.out.println();
                for (int i = 0; i < 5; i++) {
                    System.out.print("  " + names[i] + "      ");
                    for (int j = 0; j < 3; j++) {

                        if (grades[i][j] >= 85) {
                            System.out.print(grades[i][j]+ "(A)" + "     ");
                        } else if (grades[i][j] >= 75) {
                            System.out.print(grades[i][j]+"(B)"  + "     ");
                        } else if (grades[i][j] >= 65) {
                            System.out.print(grades[i][j]+"(C)"  + "     ");
                        } else if (grades[i][j] >= 50) {
                            System.out.print(grades[i][j]+"(D)"  + "     ");

                        } else {
                            System.out.print(grades[i][j]+"(F)"  + "     ");
                        }
                    }
                    System.out.println();
                }
             //Search Student by Name
            } else if (choose == 3) {
                boolean isthere = false;
                scanner.nextLine();
                String search = scanner.nextLine();
                for (int i = 0; i < 5; i++) {
                    if (names[i].equalsIgnoreCase(search)) {
                        System.out.println("Student: " + names[i]);
                        for (int j = 0; j < 3; j++) {
                            if (grades[i][j] >= 85) {
                                System.out.print(subj[j] + ": " +grades[i][j]+ "(A)" + "     ");
                            } else if (grades[i][j] >= 75) {
                                System.out.print(subj[j] + ": " +grades[i][j]+"(B)"  + "     ");
                            } else if (grades[i][j] >= 65) {
                                System.out.print(subj[j] + ": " +grades[i][j]+"(C)"  + "     ");
                            } else if (grades[i][j] >= 50) {
                                System.out.print(subj[j] + ": " +grades[i][j]+"(D)"  + "     ");

                            } else {
                                System.out.print(subj[j] + ": " +grades[i][j]+"(F)"  + "     ");
                            }
                            System.out.println();
                        }
                        isthere = true;
                    }
                }
                if (!isthere) {
                    System.out.println("Student not found");
                }
            //Count Passed Students
            } else if (choose == 4) {
                int count = 0;

                for (int i = 0; i < 5; i++) {
                    int passedSubj=0;
                    for (int j = 0; j < 3; j++) {
                       if(grades[i][j]>=50){
                           passedSubj++;
                       }
                    }
                    if(passedSubj ==3){
                        count++;
                    }
                }
                System.out.println(count + "  students passed");
            }

        } while (choose != 0);
        int maxgrade =0;
        String subjName = "";
        String studName = "";
        if(choose==0){
            for (int i = 0; i < 5; i++){
                for (int j = 0; j < 3; j++){
                    if(grades[i][j] > maxgrade){
                        maxgrade = grades[i][j];
                        subjName = subj[j];
                        studName = names[i];
                    }
                }

            }
            System.out.println("Highest Grade: "+ maxgrade+"\n"
                    +"Subject: "+subjName+"\n"
                    +"Student: "+studName);

        }


    }
}
