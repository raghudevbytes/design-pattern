package com.dsa.pattern.behavioural.Observer;

/**
 * Observer interface defines the contract for any class that wants to receive updates from a Subject.
 * Classes implementing this interface must provide logic for handling updated data.
 * This abstraction allows multiple types of observers to react to data changes in their own way.
 */
public interface Observer {
    /**
     * Called by Subject to provide updated data to the observer.
     * @param temperature latest temperature value
     * @param humidity latest humidity value
     * @param pressure latest pressure value
     */
    void update(float temperature, float humidity, float pressure);
}
