import java.io.*;

public class Main {

    public static int CautaBinar_Iterativ(int[] a, int x) {
        int p = 0;
        int q = a.length - 1;
        while (p <= q) {
            int mid = (p + q) / 2;
            if (a[mid] == x) return mid;
            if (a[mid] < x)
                p = mid + 1;
            else
                q = mid - 1;
        }
        return -1;
    }



    public static void main(String[] args) {
        String inFile = "in.txt";
        String outFile = "out.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(inFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(outFile))) {

            String line = reader.readLine();
            if (line == null) throw new IOException("Missing count of numbers");
            int n = Integer.parseInt(line.trim());

            line = reader.readLine();
            String[] numStr = line.trim().split(" ");
            int[] num = new int[n];

            for (int i = 0; i < n; i++) {
                num[i] = Integer.parseInt(numStr[i].trim());
            }

            int max = Integer.MIN_VALUE;
            int min = Integer.MAX_VALUE;
            for (int value : num) {
                if (value > max) max = value;
                if (value < min) min = value;
            }

            writer.write("Max: " + max + "\n");
            writer.write("Min: " + min + "\n");




        } catch (IOException e) {
            e.printStackTrace();
        } catch (NumberFormatException e) {
            System.err.println("Invalid number format in input file: " + e.getMessage());
        }
    }
}
