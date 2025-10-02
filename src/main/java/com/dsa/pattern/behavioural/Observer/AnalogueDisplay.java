package com.dsa.pattern.behavioural.Observer;

/**
 * AnalogueDisplay is an Observer that displays weather data in an analogue format.
 * It registers itself with WeatherData to receive updates whenever the weather changes.
 * This class demonstrates how observers can have different display logic.
 */
public class AnalogueDisplay implements Observer {
    /** Latest temperature value received from WeatherData */
    private float temperature;
    /** Latest humidity value received from WeatherData */
    private float humidity;
    /** Latest pressure value received from WeatherData */
    private float pressure;
    /** Reference to the WeatherData subject */
    private WeatherData weatherData;

    /**
     * Constructor registers this display as an observer to WeatherData.
     * @param weatherData the subject to observe
     */
    public AnalogueDisplay(WeatherData weatherData) {
        this.weatherData = weatherData;
        weatherData.registerObserver(this); // Register for updates
    }

    /**
     * Called by WeatherData when new data is available.
     * Updates internal state and displays the new values.
     * @param temperature latest temperature value
     * @param humidity latest humidity value
     * @param pressure latest pressure value
     */
    @Override
    public void update(float temperature, float humidity, float pressure) {
        this.temperature = temperature; // Store new temperature
        this.humidity = humidity;       // Store new humidity
        this.pressure = pressure;       // Store new pressure
        display();                      // Show updated values
    }

    /**
     * Displays the latest weather data in analogue format.
     * This method is called after every update.
     */
    public void display() {
        System.out.println("Analogue Display: ");
        System.out.println("Temperature: " + temperature);
        System.out.println("Humidity: " + humidity);
        System.out.println("Pressure: " + pressure);
    }
}
