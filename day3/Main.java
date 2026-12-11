import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.NoSuchAlgorithmException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.stream.Stream;

class Main {
    static final String PATH = "input.txt";

    public static void main(String[] args) throws NoSuchAlgorithmException{
        int size = 0;
        try(Stream<String> fs = Files.lines(Paths.get(PATH))) {
            size = (int) fs.count();
        } catch(IOException ex) {
            System.err.println("Could not read input file data");
            ex.printStackTrace();
        }

        char[][] matrix = new char[size][size];
        File file = new File(PATH);
        try(Scanner reader = new Scanner(file)) {
            int idx = 0;
            while(reader.hasNextLine()) {
                matrix[idx] = reader.nextLine().toCharArray();
                idx += 1;
            }
        } catch(FileNotFoundException ex) {
            System.err.println("Could not read from the input file");
            ex.printStackTrace();
        }

        // find all trees
        ArrayList<AbstractMap.SimpleEntry<Integer, Integer>> trees = new ArrayList<>();
        for(int col = 0; col < size; col++) {
            for(int row = 0; row < size; row++) {
                if(matrix[row][col] == '#') {
                    trees.add(new AbstractMap.SimpleEntry<>(row, col));
                }
            }
        }

        // compare trees and check if they create square
        int squareCount = 0;
        for(int row = 0; row < size; row++) {
            for(int col = 0; col < size; col++) {
                var tree1 = new AbstractMap.SimpleEntry<>(row, col);
                if(!trees.contains(tree1)) {
                    continue;
                }
                for(var tree3 : trees) {
                    int dx = tree3.getKey() - tree1.getKey();
                    int dy = tree3.getValue() - tree1.getValue();
                    if(dx < 1 || dy < 1 || dx != dy) {
                        continue;
                    }
                    var tree2 = new AbstractMap.SimpleEntry<>(
                        tree1.getKey(), tree3.getValue()
                    );
                    var tree4 = new AbstractMap.SimpleEntry<>(
                        tree3.getKey(), tree1.getValue()
                    );
                    if(trees.contains(tree2) && trees.contains(tree4)) {
                        squareCount += 1;
                    }
                }
            }
        }
        System.out.println(squareCount);

        // find rotated squares using vector translation
        squareCount = 0;
        for(int row = 0; row < size; row++) {
            for(int col = 0; col < size; col++) {
                var tree1 = new AbstractMap.SimpleEntry<>(row, col);
                if(!trees.contains(tree1)) {
                    continue;
                }
                for(var tree3 : trees) {
                    int dx = tree3.getKey() - tree1.getKey();
                    int dy = tree3.getValue() - tree1.getValue();
                    // check corners orientation
                    if(dx < 0 || dy < 0) continue;
                    if(dx == 0) continue;
                    // vector from tree1 to tree3
                    var v = new AbstractMap.SimpleEntry<>(
                        tree3.getKey() - tree1.getKey(),
                        tree3.getValue() - tree1.getValue()
                    );
                    // check if vector is not odd
                    if((v.getKey() + v.getValue()) % 2 == 1) {
                        continue;
                    }
                    // create missing tree2 and tree4
                    var tree2 = new AbstractMap.SimpleEntry<>(
                        tree1.getKey() + (v.getKey() - v.getValue()) / 2,
                        tree1.getValue() + (v.getValue() + v.getKey()) / 2
                    );
                    var tree4 = new AbstractMap.SimpleEntry<>(
                        tree1.getKey() + (v.getKey() + v.getValue()) / 2,
                        tree1.getValue() + (v.getValue() - v.getKey()) / 2
                    );
                    if(trees.contains(tree2) && trees.contains(tree4)) {
                        squareCount += 1;
                    }
                }
            }
        }
        System.out.println(squareCount);
    }
}
