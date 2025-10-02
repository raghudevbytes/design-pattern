package com.dsa.pattern.behavioural.Observer;

import lombok.Data;
import java.util.ArrayList;
import java.util.List;

/**
 * WeatherData acts as the Subject in the Observer design pattern.
 * It stores weather parameters and notifies all registered observers whenever the data changes.
 * This class demonstrates how to decouple data producers from consumers, making the system flexible and extensible.
 */
@Data
public class WeatherData implements Subject {
    /** Current temperature value */
    private float temperature;
    /** Current humidity value */
    private float humidity;
    /** Current pressure value */
    private float pressure;
    /** List of observers interested in weather updates */
    private List<Observer> observers = new ArrayList<>();

    /**
     * Default constructor initializes the observers list.
     * No additional setup required as observers is already initialized.
     */
    public WeatherData() {
        // No initialization needed here
    }

    /**
     * Updates weather measurements and notifies all registered observers.
     * This method is called whenever new weather data is available.
     * @param temperature new temperature value
     * @param humidity new humidity value
     * @param pressure new pressure value
     */
    public void setMeasurements(float temperature, float humidity, float pressure) {
        this.temperature = temperature; // Store new temperature
        this.humidity = humidity;       // Store new humidity
        this.pressure = pressure;       // Store new pressure
        notifyObservers();              // Inform all observers about the change
    }

    /**
     * Registers a new observer to receive weather updates.
     * @param o the observer to register
     */
    @Override
    public void registerObserver(Observer o) {
        observers.add(o); // Add observer to the list
    }

    /**
     * Removes an observer so it no longer receives updates.
     * @param o the observer to remove
     */
    @Override
    public void removeObserver(Observer o) {
        observers.remove(o); // Remove observer from the list
    }

    /**
     * Notifies all registered observers with the latest weather data.
     * This ensures all displays are updated in real time.
     */
    @Override
    public void notifyObservers() {
        // Loop through each observer and send updated data
        for (Observer o : observers) {
            o.update(temperature, humidity, pressure);
        }
    }
}
