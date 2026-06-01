package com.sa.RateLimitingAlgorithms.manual;

import java.time.Instant;

public class FixedWindowCounter {
    private final long windowSizeInSecond; //Size of each window in seconds
    private final long maxRequestsPerWindow; //Maximum number of request allowed per window
    private long currentWindowStart; //Start time of the current window
    private long requestCount;  //Number of requests in the current window

    public FixedWindowCounter(long windowSizeInSecond,long maxRequestsPerWindow){
        this.windowSizeInSecond=windowSizeInSecond;
        this.maxRequestsPerWindow=maxRequestsPerWindow;
        this.currentWindowStart= Instant.now().getEpochSecond();
        this.requestCount=0;

    }

    public synchronized boolean allowRequest(){

        long now=Instant.now().getEpochSecond();

        //Check if we've moved to a new window
        if(now-currentWindowStart>=windowSizeInSecond){
            currentWindowStart=now; //Start a new window
            requestCount=0;         // Reset the count for the new window
        }

        if(requestCount<maxRequestsPerWindow){
            requestCount++; //Increment the count for this window
            return true; // Allow the request
        }

        return false; // We've exceeded the limit for this window , deny the request
    }
    /*

    public static void main(String[] args) throws InterruptedException{

        FixedWindowCounter counter=new FixedWindowCounter(5,3);

        for(int i=1;i<=5;i++){
            System.out.println("Request " +i+":"+counter.allowRequest());
        }

        System.out.println("Waiting for next window...");
        Thread.sleep(6000);

        System.out.println("Request after window reset :"+counter.allowRequest());

    }

    */
}
