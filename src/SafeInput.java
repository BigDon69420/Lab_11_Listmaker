import java.util.Scanner;
public class SafeInput {
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = ""; // Set this to zero length. Loop runs until it isn't
        do
        {
            System.out.print("\n" +prompt + ": "); // show prompt add space
            retString = pipe.nextLine();
        }while(retString.length() == 0);
        return retString;
    }
    public static int getInt(Scanner pipe, String prompt){
        int retInt = 0;
        String trash = "";
        boolean done = false;
        do {
            System.out.println("\n" +prompt + ": ");

            if(pipe.hasNextInt()) {
                retInt = pipe.nextInt();
                pipe.nextLine();
                done = true;
            }else {
                trash = pipe.nextLine();
                System.out.println("Please enter an integer. " + trash + " is not an integer.");
            }
        }while(!done);
        return retInt;
    }
    public static double getDouble(Scanner pipe, String prompt) {
        double retDouble = 0;
        String trash = "";
        boolean done = false;
        do {
            System.out.println("\n" +prompt + ": ");
            if(pipe.hasNextDouble()) {
                retDouble = pipe.nextDouble();
                pipe.nextLine();
                done = true;
            } else {
                trash = pipe.nextLine();
                System.out.println("Please enter a double. " + trash + " is not a double value.");
            }
        }while(!done);
        return retDouble;
    }
    public static int  getRangedInt(Scanner pipe, String prompt, int low,  int high) {
        int retInt = 0;
        String trash = "";
        boolean done = false;
        do {
            System.out.println("\n" +prompt + " (Low: " + low + " High: " + high + "): ");
            if(pipe.hasNextInt()) {
                retInt = pipe.nextInt();
                pipe.nextLine();
                if (retInt >= low &&  retInt <= high) {
                    done = true;
                }else  {
                    System.out.println("Value not in range. " + retInt + " is not in range of: " + low + " to " + high);
                }
            }else  {
                trash = pipe.nextLine();
                System.out.println("Please enter an integer. " + trash + " is not an integer.");
            }
        }while(!done);
        return retInt;
    }
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        double retDouble = 0;
        String trash = "";
        boolean done = false;
        do {
            System.out.println("\n" +prompt + " (Low: " + low + " High: " + high + "): ");
            if(pipe.hasNextDouble()) {
                retDouble = pipe.nextDouble();
                pipe.nextLine();
                if (retDouble >= low &&  retDouble <= high) {
                    done = true;
                }else   {
                    System.out.println("Value not in range. " + retDouble + " is not in range of: " + low + " to " + high);
                }
            }else   {
                trash = pipe.nextLine();
                System.out.println("Please enter an integer. " + trash + " is not an integer.");
            }
        }while(!done);
        return retDouble;
    }
    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        boolean done = false;
        String trash = "";
        boolean yesOrNo = false;
        String retString = "";
        do
        {
            System.out.print("\n" +prompt + " (Y/N): "); // show prompt add space
            retString = pipe.nextLine();
            if(retString.equals("y")) {
                done = true;
                yesOrNo = true;
            } else if (retString.equals("Y")) {
                done = true;
                yesOrNo = true;
            }else if (retString.equals("n")) {
                done = true;
            }else if (retString.equals("N")) {
                done = true;
            }
        }while(!done);
        return yesOrNo;
    }
    public static String getRegExString(Scanner pipe,String prompt, String regExPattern) {
        String retString = "";
        boolean done = false;
        do {
            System.out.println("\n" +prompt + ": ");
            retString = pipe.nextLine();
            if(retString.matches(regExPattern)) {
                done = true;
            }else   {
                System.out.println(retString + " is not a valid value.");
            }
        }while(!done);
        return retString;
    }
    public static String getPrettyHeader(Scanner pipe, String prompt) {
        String retString = "";
        boolean done = false;
        int ROW = 3;
        int COL = 60;
        System.out.println("\n" +prompt + ": ");
        retString = pipe.nextLine();
        for ( int row = 3; row <= ROW; row++) {
            System.out.printf("*");
            for ( int col = 3; col <= COL; col++) {
                System.out.printf("*");
            }
            System.out.println("");
        }
        int textRoom = 54 - retString.length();
        int spacing = textRoom / 2;
        String spacingString = " ";
        System.out.print("***");
        for  (int i = 0; i < spacing; i++) {
            System.out.printf(spacingString);
        }
        System.out.printf(retString);
        for  (int i = 0; i < spacing; i++) {
            System.out.printf(spacingString);
        }
        System.out.print("***");
        System.out.println("");
        for ( int row = 3; row <= ROW; row++) {
            System.out.printf("*");
            for ( int col = 3; col <= COL; col++) {
                System.out.printf("*");
            }
            System.out.println("");
        }
        return retString;
    }
}
