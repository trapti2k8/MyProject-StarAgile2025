package com.Utils;

public class WaitUtils {
	public static void wait(int seconds) {
        try {
            Thread.sleep(seconds * 1000);  // simple static wait
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}


