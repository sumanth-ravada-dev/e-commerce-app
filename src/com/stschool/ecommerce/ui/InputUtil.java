package com.stschool.ecommerce.ui;

import java.util.Scanner;

public class InputUtil {
    public static final Scanner scanner=new Scanner(System.in);

    public static int getIntInput(String message){
        System.out.println(message);
        return scanner.nextInt();
    }
    public static String getStringInput(String message){
        System.out.println(message);
        return scanner.nextLine();
    }
    public static Double getDoubleInput(String message){
        System.out.println(message);
        return scanner.nextDouble();
    }
    public static boolean getBooleanInput(String message){
        System.out.println(message);
        return scanner.nextBoolean();
    }
    public static char getCharInput(String message){
        System.out.println(message);
        return scanner.next().charAt(0);
    }
    public static Byte getByteInput(String message){
        System.out.println(message);
        return scanner.nextByte();
    }
    public static void closeScanner(){
        scanner.close();
    }
}
