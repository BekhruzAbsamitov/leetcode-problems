package arrays_and_hashing.easy;

import java.util.HashMap;
import java.util.Map;

class Logger {

    Map<String, Integer> map;

    public Logger() {
        this.map = new HashMap<>();
    }

    public boolean shouldPrintMessage(int timestamp, String message) {
        if (!map.containsKey(message) || timestamp >= map.get(message)) {
            map.put(message, timestamp + 10);
            return true;
        }
        return false;
    }
}