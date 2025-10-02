package com.dsa.pattern.behavioural.Observer;

/**
 * ObserverPattern demonstrates the Observer design pattern in action.
 * It creates a WeatherData subject and two observers (DigitalDisplay and AnalogueDisplay).
 * The main method simulates weather changes and shows how observers are updated automatically.
 */
public class ObserverPattern {
    /**
     * Main method to run the Observer pattern demo.
     * Steps:
     * 1. Create WeatherData (Subject)
     * 2. Create DigitalDisplay and AnalogueDisplay (Observers) and register them
     * 3. Change weather data and observe automatic updates on both displays
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        WeatherData weatherData = new WeatherData(); // Step 1: Create subject
        DigitalDisplay digitalDisplay = new DigitalDisplay(weatherData); // Step 2: Register digital observer
        AnalogueDisplay analogueDisplay = new AnalogueDisplay(weatherData); // Step 2: Register analogue observer
        // Step 3: Simulate weather changes
        weatherData.setMeasurements(30, 65, 1013.1f); // Both displays update
        weatherData.setMeasurements(28, 70, 1012.5f); // Both displays update
        weatherData.setMeasurements(25, 90, 1011.8f); // Both displays update
    }
}
