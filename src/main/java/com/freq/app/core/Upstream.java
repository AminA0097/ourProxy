package com.freq.app.core;

public class Upstream {
    private final String url;
    private volatile boolean health = true;
    private volatile int consecutiveFailures = 0;
    private volatile int consecutiveSuccess = 0;
    private volatile long lastFailureTime = 0;
    private volatile long lastSuccessTime = 0;
    private volatile String error = "";

    public Upstream(String url) {
        this.url = url;
    }
    public String getUrl() {
        return url;
    }
    public boolean isHealth() {
        return health;
    }
    public void setHealth(boolean health) {
        this.health = health;
    }

    public int getConsecutiveFailures() {
        return consecutiveFailures;
    }

    public void setConsecutiveFailures(int consecutiveFailures) {
        this.consecutiveFailures = consecutiveFailures;
    }

    public int getConsecutiveSuccess() {
        return consecutiveSuccess;
    }

    public void setConsecutiveSuccess(int consecutiveSuccess) {
        this.consecutiveSuccess = consecutiveSuccess;
    }

    public long getLastFailureTime() {
        return lastFailureTime;
    }

    public void setLastFailureTime(long lastFailureTime) {
        this.lastFailureTime = lastFailureTime;
    }


    public long getLastSuccessTime() {
        return lastSuccessTime;
    }

    public void setLastSuccessTime(long lastSuccessTime) {
        this.lastSuccessTime = lastSuccessTime;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }
    public void onFail(){
        consecutiveFailures++;
        lastFailureTime = System.currentTimeMillis();
    }
    public void onSuccess(){
        consecutiveSuccess++;
        lastSuccessTime = System.currentTimeMillis();
    }
}
