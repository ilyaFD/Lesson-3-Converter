package app;

public class Main {
    public static double TO_CELSIUS = 0.5555555555555556;
    public static double TO_FAHRENHEIT = 1.8;
    public static void main () {
        int fahrenheit = 99;
        int celsius = -2;
        System.out.println("Temperature units converter app");
        System.out.println(toCelsius(fahrenheit) + " celsius in " + fahrenheit + " fahrenheit");
        System.out.println(toFahrenheit(celsius) + " fahrenheit in " + celsius + " celsius");
    }
    private static double toCelsius (int f) {
        return (f - 32) * TO_CELSIUS;
    }
    private static double toFahrenheit (int c) {
        return (c * TO_FAHRENHEIT ) + 32 ;
    }
}
