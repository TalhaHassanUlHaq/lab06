package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable {

    /**
     * The name of the city.
     */
    private String city;

    /**
     * The province in which the city is located.
     */
    private String province;

    /**
     * Constructs a City with the given city name and province.
     *
     * @param city     The name of the city.
     * @param province The name of the province.
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city.
     *
     * @return The city name.
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Returns the name of the province.
     *
     * @return The province name.
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city to another object by city name, lexicographically.
     *
     * @param o The object to compare against.
     * @return A negative integer, zero, or a positive integer as this city name
     *         is less than, equal to, or greater than the other city's name.
     */
    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }
}
