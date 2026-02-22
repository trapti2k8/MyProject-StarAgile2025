package com.MyTests;

public class QuestionInterview {
	public static void main(String[] args) {
        try {
            int a = 5 / 0;
        } catch(ArithmeticException e) {
            System.out.println("Catch");
        } finally {
            System.out.println("Finally");
        }
        System.out.println("End");
    }


}
