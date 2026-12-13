package command;

import user.User;
import util.entity.BaseEntity;

import java.util.LinkedList;
import java.util.Scanner;

public class UserInterface {

    private final Scanner sc = new Scanner(System.in);

    /* return: LIST_WITH_PARAMETHERS -> (SHOULD_RETURN|COMMAND|PARAMETER1|PARAMETER2) */

    private UserInterface() {}

    public LinkedList<Object> getInput() {

        LinkedList<Object> list = new LinkedList<>();

        System.out.print("What command do you want to do: ");
        String command = sc.nextLine();

        list.add(command);

        switch (command){

            case "register user" -> getInputForUser(list);


        }


        return list;
    }


    private void getInputForUser(LinkedList<Object> list) {

        list.add(new User(inputString("first name"), inputString("last name"), inputString("address"), inputString("email"), inputString("password")));
    }


    private String inputString(String field) {

        System.out.printf("Type %s: ", field);
        return sc.nextLine();
    }

    private int inputInt(String field) {

        System.out.printf("Type %s: ", field);
        return sc.nextInt();
    }

    private double inputDouble(String field) {

        System.out.printf("Type %s: ", field);
        return sc.nextDouble();
    }

}
