import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double temperature=0d;
        String WeatherMsg="";

        // Step 2: Display a welcome message
        //System.out.println("Welcome to the Galactic Weather Advisor!");
        System.out.println("Enter the name of the planet (Mercury, Venus, Earth, Mars):");

        // Step 3: Take user input for planet and convert to lowercase
        String planet = scanner.nextLine();
        //MISSING (, , Venus, or Jupiter
        if (planet.equalsIgnoreCase("Mercury")) {

            // Step 4: Take current temperature as input
            System.out.println("Enter the temperature in Celsius:");
            temperature = scanner.nextDouble();
            if(temperature>350){WeatherMsg ="Warning: Extremely hot! Stay inside.";}
            else if(temperature>200){WeatherMsg = "Very hot weather! Wear protective gear.";}
            else {
                WeatherMsg="Temperature is moderate for Mercury.";
            }
        }else if (planet.equalsIgnoreCase("Venus")) {

            // Step 4: Take current temperature as input
            System.out.println("Enter the temperature in Celsius:");
            temperature = scanner.nextDouble();
            if(temperature>450){WeatherMsg="Warning: Extreme temperatures on Venus! Uninhabitable.";}
            else if(temperature>300){WeatherMsg="Warning: Extreme temperatures on Venus! Uninhabitable.";}
            else {
                WeatherMsg="Temperature is unusually low for Venus.";
            }
        }
        else if (planet.equalsIgnoreCase("Earth")) {

            // Step 4: Take current temperature as input
            System.out.println("Enter the temperature in Celsius:");
            temperature = scanner.nextDouble();
            if(temperature>40){WeatherMsg="It's a heatwave! Stay hydrated.";}
            else if(temperature<0){WeatherMsg="Freezing temperatures! Bundle up!";}
            else {
                WeatherMsg="Nice weather! Enjoy your day.";
            }
        }
        else if (planet.equalsIgnoreCase("Mars")) {

            // Step 4: Take current temperature as input
            System.out.println("Enter the temperature in Celsius:");
            temperature = scanner.nextDouble();
            if(temperature>20){WeatherMsg="Warm for Mars, enjoy the day.";}
            else if(temperature<-50){WeatherMsg="Warm for Mars, enjoy the day.";}
            else {
                WeatherMsg="Chilly but bearable.";
            }
        }
        System.out.println("\nGalaxy Weather Report:");
        System.out.println(WeatherMsg);
        String ternary = (temperature>50) ?"Note: Make sure to check your equipment for overheating.":"";
        if (!ternary.isEmpty()){System.out.println(ternary);}
        // System.out.println("Nice weather! Enjoy your day.");
        /*else
        {
            System.out.println("Unknown planet! Please enter a valid planet name.");
        }*/
        // Step 6: Compute response based on planet and temperature
        //MISSING

        // Step 7: Display response
        //System.out.println(advice);

        // Step 8: Close Scanner
        scanner.close();
    }
}