import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Main {
    final static String PATH = "input.txt";

    static String getWordPattern(String word) {
        StringBuilder sb = new StringBuilder();
        HashMap<Character, Integer> used = new HashMap<>();
        int count = 0;
        for(char c : word.toCharArray()){
            if(c == '?') {
                sb.append(c);
                continue;
            }
            if(!used.containsKey(c)) {
                used.put(c, count);
                count += 1;
            }
            sb.append(used.get(c));
        }
        return sb.toString();
    }

    static int analysePattern(String pattern) {
        char[] parr = pattern.toCharArray();
        // check all sizes starting from the cheapest
        for(int size = 1; size < parr.length; size++) {
            // create sub array
            char[] sub = new char[size];
            for(int i = 0; i < size; i++){
                sub[i] = parr[i];
            }
            boolean isOk = true;
            // move window to check if pattern works
            for(int i = size; i < parr.length && isOk; i += size) {
                for(int j = 0; j < sub.length; j++) {
                    if(i+j == parr.length) {
                        break;
                    }
                    if(sub[j] == parr[i+j] || parr[i+j] == '?'){
                        continue;
                    }
                    if(sub[j] == '?') {
                        sub[j] = parr[i+j];
                    }
                    if(sub[j] != parr[i+j]) {
                        isOk = false;
                        break;
                    }
                }
            }
            if(isOk) return size;
        }
        return parr.length;
    }

    public static void main(String[] args) {
        File input = new File(PATH);

        // Part 1
        ArrayList<String> barcodes = new ArrayList<>();
        try(Scanner reader = new Scanner(input)) {
            while(reader.hasNext()) {
                barcodes.add(getWordPattern(reader.nextLine()));
            }
        } catch (FileNotFoundException ex) {
            System.err.println("Could not find the input file");
            ex.printStackTrace();
        }

        int ans = 0;
        HashMap<String, Integer> verified = new HashMap<>();
        for(String pattern : barcodes) {
            if(!verified.containsKey(pattern)) {
                verified.put(pattern, analysePattern(pattern));
            }
            ans += verified.get(pattern);
        }
        System.out.println(ans);

        // Part 2
        StringBuilder sb = new StringBuilder();
        try(Scanner reader = new Scanner(input)) {
            while(reader.hasNext()) {
                sb.append(reader.nextLine());
            }
        } catch (FileNotFoundException ex) {
            System.err.println("Could not find the input file");
            ex.printStackTrace();
        }
        String barcode = getWordPattern(sb.toString());
        System.out.println(analysePattern(barcode));
    }
}
