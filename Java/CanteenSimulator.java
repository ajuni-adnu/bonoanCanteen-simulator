import java.time.LocalDateTime;
import java.util.Scanner;

public class CanteenSimulator {
    public static void main(String args[]) {
            
            
        JbiFoodStop jbifoodstop = new JbiFoodStop();
        KuyasPlatter kuyasplatter = new KuyasPlatter();
        KuyaKimCuisine kuyakimcuisine = new KuyaKimCuisine();
        BamBams bambams = new BamBams();
        MrdFoodStall mrdfoodstall = new MrdFoodStall();
        FlavorfulFiesta flavorfulfiesta = new FlavorfulFiesta();
        CocinaGrill cocinagrill = new CocinaGrill();
        PutingBahayEatery putingbahayeatery = new PutingBahayEatery();
        NoodleHouse noodlehouse = new NoodleHouse();

        Store[] stores = {jbifoodstop, kuyasplatter, kuyakimcuisine, bambams,
                          mrdfoodstall, flavorfulfiesta, cocinagrill,
                          putingbahayeatery, noodlehouse};
         
        SimulationClock clock = new SimulationClock(LocalDateTime.now());
        Queue queue = new Queue();
        Scanner input = new Scanner(System.in);
        int choice;
        
        do {
            clearscreen();
            System.out.println("======================================");
            System.out.println("       CANTEEN SIMULATION SYSTEM      ");
            System.out.println("======================================");
            System.out.println();
            System.out.println("       Welcome to the Canteen!");
            System.out.println();
        
                
            System.out.println("--------------------------------------");
            System.out.println("             MAIN MENU");
            System.out.println("--------------------------------------");
            System.out.println("[1] Vendor");
            System.out.println("[2] Customer");
            System.out.println("[3] Exit");
            System.out.println("--------------------------------------");
            System.out.print("Enter your choice:  ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                clearscreen();    
                vendorView.display(input, stores);
            } else if (choice == 2) {
                clearscreen();
                Customer customer = registerCustomer(input,clock);
                clearscreen();
                customerView.display(input, customer, stores, clock);
            } else if (choice == 3) {
                System.out.println("\nThank you for visiting!");
            } else {
                System.out.println("\nInvalid choice. Please try again.");
            }
        } while (choice != 3);
        input.close();
    }

    private static Customer registerCustomer(Scanner input, SimulationClock clock) {
    
        System.out.println("\n======================================");
        System.out.println("       CUSTOMER REGISTRATION");
        System.out.println("======================================");

        System.out.print("Name: ");
        String name = input.nextLine();

        System.out.println("Classification: [1] Student  [2] Faculty  [3] Other");
        System.out.print("Choice: ");
        int type = input.nextInt();
        input.nextLine();

        System.out.print("Are you a PWD? [1] Yes  [2] No: ");
        boolean pwd = input.nextInt() == 1;
        input.nextLine();

        boolean hasPwdId = false;
        if (pwd) {
            System.out.print("Do you have a PWD ID? [1] Yes  [2] No: ");
            hasPwdId = input.nextInt() == 1;
            input.nextLine();
        }

        System.out.print("Are you a senior citizen? [1] Yes  [2] No: ");
        boolean senior = input.nextInt() == 1;
        input.nextLine();

        boolean hasSeniorId = false;
        if (senior) {
            System.out.print("Do you have a senior ID? [1] Yes  [2] No: ");
            hasSeniorId = input.nextInt() == 1;
            input.nextLine();
        }

        System.out.print("Party size: ");
        int partySize = input.nextInt();
        input.nextLine();

        System.out.print("Starting floor (1 or 2): ");
        int floor = input.nextInt();
        input.nextLine();

        System.out.print("Cash balance: ");
        double cash = input.nextDouble();
        input.nextLine();

        System.out.print("GCash balance: ");
        double gcash = input.nextDouble();
        input.nextLine();

        System.out.print("Maya balance: ");
        double maya = input.nextDouble();
        input.nextLine();
        int month;
        
        System.out.print("When will you go?: \nNumber of Month: ");
        do{
            month = input.nextInt();
            input.nextLine();
            if(month < 1 || month > 12){
                System.out.println("There are only 12 kinds of months");
            }
        }while(month < 1 || month > 12);
        
        System.out.print("Day: ");
        int day= input.nextInt();
        input.nextLine();
        
        System.out.print("What time do you wanna go \nHour(24 hour time format): ");
        int hour= input.nextInt();
        input.nextLine();
        
        System.out.print("Minutes: ");
        int Minutes = input.nextInt();
        input.nextLine();
        
        clock.setTime(month,day,hour,Minutes);
       
        if (type == 1) {
            return new Student(name, pwd, senior, hasPwdId, hasSeniorId,
                    partySize, floor, cash, gcash, maya);
        } else if (type == 2) {
            return new Faculty(name, pwd, senior, hasPwdId, hasSeniorId,
                    partySize, floor, cash, gcash, maya);
        } else {
            return new OtherCustomer(name, pwd, senior, hasPwdId, hasSeniorId,
                    partySize, floor, cash, gcash, maya);
        }
    }
    public static void clearscreen(){
         System.out.print("\033[H\033[2J");
         System.out.flush();
    }
}