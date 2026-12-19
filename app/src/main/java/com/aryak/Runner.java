package com.aryak;

public class Runner {
    public static void main(String[] args) {
        PrintService service = new PrintService();
        service.print(new com.aryak.data.MessageModel("Hi from Gradle"));
    }
}