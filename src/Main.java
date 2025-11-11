import jdk.jshell.execution.Util;

import java.util.Scanner;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        boolean done = false;
        System.out.println("Welcome to the list!");
        System.out.println();
        do {
            System.out.println(Menu());
            String userInput = SafeInput.getRegExString(input, "Please select one of the options above", "[AaDdIiPpQq]");

            if (userInput.equals("A")) {
                String userAdd = SafeInput.getNonZeroLenString(input, "Please enter what you want to add to the list");
                list.add(userAdd);
            } else if (userInput.equals("D")) {
                System.out.println(NumberedList(input,list));
                int size = list.size();
                int userDel = SafeInput.getRangedInt(input, "Please enter what item number you want to delete",0,size-1 );
                list.remove(userDel);
            } else if (userInput.equals("I")) {
                String userInsert = SafeInput.getNonZeroLenString(input, "Please enter you want to insert");
                int size = list.size();
                System.out.println(NumberedList(input,list));
                int userInsertNumber = SafeInput.getRangedInt(input, "Please enter where you want to insert this using a location number",0,size-1);
                list.add(userInsertNumber,userInsert);
            } else if (userInput.equals("P")) {
                System.out.println();
                System.out.println(list);
                System.out.println();
            } else if (userInput.equals("Q")) {
                done = SafeInput.getYNConfirm(input, "Are you sure you want to exit?");
            }
        }while (!done);
    }
    private static String NumberedList(Scanner input, ArrayList listToGrabDataFrom) {
        int listSize = listToGrabDataFrom.size();
        ArrayList<String> numberedList = new ArrayList<>();
        for (int i = 0; i < listSize; i++) {
            numberedList.add(i + " " + listToGrabDataFrom.get(i).toString());
        }
        return numberedList.toString();
    }
    private static String Menu() {
        String menu = "";
        System.out.println("A for add");
        System.out.println("D for delete");
        System.out.println("I for insert");
        System.out.println("P for print");
        System.out.println("Q for quit");
        return menu;
    }
}
