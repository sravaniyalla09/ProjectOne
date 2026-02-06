package com.example;

public class App {
    public static void main(String[] args) {
        System.out.println("Hello from inside a Docker container!");
        // Keep it running for a bit
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

