import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {

        File file = new File("input.txt");
        ArrayList<String> input = new ArrayList<>();

        // read input from the text file
        try(Scanner reader = new Scanner(file)) {
            while(reader.hasNextLine()) {
                input.add(reader.nextLine());
            }
        } catch(FileNotFoundException e) {
            System.err.println("Could not find the input file");
            e.printStackTrace();
        }

        // map all values with find their count
        HashMap<String, Integer> counter = new HashMap<>();
        input.forEach(value -> {
            counter.put(value, counter.getOrDefault(value, 0) + 1);
        });

        // sort by value and return list of keys
        List<String> arr = counter
            .entrySet()
            .stream()
            .sorted(Map.Entry.<String, Integer>comparingByValue())
            .map(x -> x.getKey())
            .collect(Collectors.toList());

        // multiply the most common values and print result
        int mostCommon = arr
            .subList(arr.size()-3, arr.size())
            .stream()
            .map(x -> Integer.parseInt(x))
            .reduce(1, (x, y) -> x*y);

        // multiply the least common values and print result
        int leastCommon = arr
            .subList(0, 3)
            .stream()
            .map(x -> Integer.parseInt(x))
            .reduce(1, (x, y) -> x*y);

        System.out.printf(
            "Most common 3: %d, Least common 3: %d\n",
            mostCommon,
            leastCommon
        );
    }
}
