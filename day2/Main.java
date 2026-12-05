import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

class Main {
    public static void distance() {
        char[] template = {'r', 'o', 'y', 'g', 'b', 'v'};

        File file = new File("input.txt");
        char[] arr = {};
        try(Scanner reader = new Scanner(file)) {
            if(reader.hasNextLine()) {
                arr = reader.nextLine().toCharArray();
            }
        } catch(FileNotFoundException ex) {
            System.err.println("Could not read from input file.");
            ex.printStackTrace();
        }

        int distance = 0;
        int i = 0;
        int last = 0;
        while(i < arr.length) {
            int d = 1;
            while(template[(last + d) % 6] != arr[i]) {
                d += 1;
            }
            distance += d;
            last = (last + d) % 6;
            i += 1;
        }
        System.out.println(distance);
    }

    public static void longestDistance() {
        char[] order = {'r', 'v', 'b', 'g', 'y', 'o'};

        File file = new File("input.txt");
        char[] arr = {};
        try(Scanner reader = new Scanner(file)) {
            if(reader.hasNextLine()) {
                arr = reader.nextLine().toCharArray();
            }
        } catch(FileNotFoundException ex) {
            System.err.println("Could not read from input file.");
            ex.printStackTrace();
        }

        HashMap<Character, Integer> counter = new HashMap<>();
        for(char c : arr) {
            counter.put(c, counter.getOrDefault(c, 0) + 1);
        }

        int distance = 0;
        int space = 0;
        for(int i = 0; i < order.length; i++) {
            Integer count = counter.get(order[i]);
            if(count == null) {
                space += 1;
            }
            else {
                distance += 6 - space;
                distance += (count - 1) * 6;
                space = 1;
            }
        }
        System.out.println(distance);
    }

    public static void main(String[] args) {
        // Prat 1
        distance();
        // Part 2
        longestDistance();
    }
}
