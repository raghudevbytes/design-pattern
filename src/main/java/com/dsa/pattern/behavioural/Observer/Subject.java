package com.dsa.pattern.behavioural.Observer;

/**
 * Subject interface defines the contract for any class that wants to act as a data provider in the Observer pattern.
 * It allows observers to register, unregister, and receive notifications when data changes.
 * This abstraction helps decouple the data source from its consumers.
 */
public interface Subject {
    /**
     * Registers an observer so it can receive updates.
     * @param o the observer to register
     */
    void registerObserver(Observer o);

    /**
     * Removes an observer so it no longer receives updates.
     * @param o the observer to remove
     */
    void removeObserver(Observer o);

    /**
     * Notifies all registered observers about data changes.
     */
    void notifyObservers();
}
