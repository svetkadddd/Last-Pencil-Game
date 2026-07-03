package lastpencil;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("How many pencils would you like to use:");
        int pencilsOnTable;

        while (true) {
            String inputPencils = sc.nextLine();
            if (inputPencils.matches("\\d+")) {
                pencilsOnTable = Integer.parseInt(inputPencils);
            } else {
                System.out.println("The number of pencils should be numeric");
                continue;
            }
            if (pencilsOnTable < 0) {
                System.out.println("The number of pencils should be numeric");
            } else if (pencilsOnTable != 0) {
                break;
            } else {
                System.out.println("The number of pencils should be positive");
            }
        }


        System.out.println("Who will be the first (John, Jack):");
        String first;
        String second;
        while (true) {
            String inputPlayerFirst = sc.next();
            if (inputPlayerFirst.equals("John") || inputPlayerFirst.equals("Jack")) {
                first = inputPlayerFirst;
                if (first.equals("John")) {
                    second = "Jack";
                } else {
                    second = "John";
                }
                break;
            } else {
                System.out.println("Choose between 'John' and 'Jack'");
            }
        }

        String player = first;

        while (pencilsOnTable > 0) {
            for (int j = 0; j < pencilsOnTable; j++) {
                System.out.print("|");
            }
            System.out.println();
            System.out.println(player + "'s turn!");
            int removePencils = 0;

            while (true) {
                if (player.equals("Jack")) {
                    if (pencilsOnTable % 4 == 0) {
                        removePencils = 3;
                    } else if (pencilsOnTable % 2 == 0) {
                        removePencils = 1;
                    } else {
                        removePencils = 2;
                    }
                    while (removePencils > pencilsOnTable) {
                        removePencils--;
                    }
                    System.out.println(removePencils);
                    break;
                }
                String inputRemovePencils = sc.next();
                if (inputRemovePencils.matches("\\d+")) {
                    removePencils = Integer.parseInt(inputRemovePencils);
                } else {
                    System.out.println("Possible values: '1', '2' or '3'");
                    continue;
                }
                if (removePencils < 1 || removePencils > 3) {
                    System.out.println("Possible values: '1', '2' or '3'");
                } else if (removePencils > pencilsOnTable) {
                    System.out.println("Too many pencils were taken");
                } else {
                    break;
                } // comment
            }

            pencilsOnTable -= removePencils;

            if (player.equals(first)) {
                player = second;
            } else {
                player = first;
            }

            if (pencilsOnTable == 0) {
                System.out.println(player + " won!");
            }
        }

        sc.close();
    }
}
