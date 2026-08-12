package com.sast.astbenchmark.example;

public class CrossMethodDataFlowExample {
    public static String cmd;
    
    public static void processData(String data) throws Exception {
        // Simulate a sink, e.g., executing a command
        Runtime.getRuntime().exec(cmd);
    }
    @PostMapping("Async_Multithread_001_T/{cmd}")
    public static void main(String userInput) throws Exception {
        
        cmd = userInput;
    }
}