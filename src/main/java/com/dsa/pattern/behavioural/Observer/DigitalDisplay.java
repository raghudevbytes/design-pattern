package com.dsa.pattern.behavioural.Observer;

/**
 * DigitalDisplay is an Observer that displays weather data in a digital format.
 * It registers itself with WeatherData to receive updates whenever the weather changes.
 * This class shows how different observers can present the same data differently.
 */
public class DigitalDisplay implements Observer {
    /** Reference to the WeatherData subject */
    private WeatherData weatherData;
    /** Latest temperature value received from WeatherData */
    private float temperature;
    /** Latest humidity value received from WeatherData */
    private float humidity;
    /** Latest pressure value received from WeatherData */
    private float pressure;

    /**
     * Constructor registers this display as an observer to WeatherData.
     * @param weatherData the subject to observe
     */
    public DigitalDisplay(WeatherData weatherData) {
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
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        display();
    }

    /**
     * Displays the latest weather data in digital format.
     * This method is called after every update.
     */
    public void display() {
        System.out.println("Digital Display: ");
        System.out.println("Temperature: " + temperature);
        System.out.println("Humidity: " + humidity);
        System.out.println("Pressure: " + pressure);
    }
}
