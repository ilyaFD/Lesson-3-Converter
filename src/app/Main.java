package app;

public class Main {
    public static double TO_CELSIUS = 0.5555555555555556;
    public static void main () {
        int fahrenheit = 99;
        System.out.println("Temperature units converter app");
        System.out.println(toCelsius(fahrenheit) + " celsius in " + fahrenheit + " fahrenheit");
    }
    private static double toCelsius (int f) {
        return (f - 32) * TO_CELSIUS;
    }
}
