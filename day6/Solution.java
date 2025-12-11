package day6;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.lang.Character;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.concurrent.atomic.AtomicInteger;

public class Solution {
    
    public static void main(String[] args) {

        Path path = Path.of("file.txt");

        try (BufferedReader br = Files.newBufferedReader(path)) {
            List<List<Integer>> list = new ArrayList<>();
            int c;

            StringBuilder sb = new StringBuilder();

            int line = 0;
            int position = 0;

            List<Integer> currentList = new ArrayList<Integer>();
            List<Character> operators = new ArrayList<Character>();
            while ((c = br.read()) != -1) {
                char ch = (char) c;
                if (ch == '\n') {
                    line++;

                    if (!sb.isEmpty()) {
                        int currentNumber = Integer.parseInt(sb.toString());
                        currentList.add(currentNumber);
                        sb.setLength(0);
                        position++;
                    }
                    list.add(currentList);
                    currentList = new ArrayList<Integer>();
                    continue;
                }

                if (ch == ' ') {
                    if (!sb.isEmpty()) {
                        //System.out.println("Current sb: " + sb.toString());
                        int currentNumber = Integer.parseInt(sb.toString());
                        currentList.add(currentNumber);
                        sb.setLength(0);
                        position++;
                    }
                    continue;
                }

                if (line == 4) {
                    operators.add(ch);
                    continue;
                }
                sb.append(ch);

            }

            // System.out.println("Arrays");
            // System.out.println(currentList);

            // System.out.println("Operators");
            // System.out.println(operators);

            BigInteger currentSum = BigInteger.valueOf(0);

            System.out.println("List size: " + list.get(0).size());
            System.out.println("Operators size: " + operators.size());


            for (int j = 0; j < list.get(0).size(); j++) {
                int line1Num = list.get(0).get(j);
                int line2Num = list.get(1).get(j);
                int line3Num = list.get(2).get(j);
                int line4Num = list.get(3).get(j);

                System.out.println(String.valueOf(line1Num) + "," + String.valueOf(line2Num) + "," + String.valueOf(line3Num) + "," + String.valueOf(line4Num));

                if (operators.get(j).compareTo('+') == 0) {
                    BigInteger now = BigInteger.valueOf(line1Num);
                    now = now.add(BigInteger.valueOf(line2Num));
                    now = now.add(BigInteger.valueOf(line3Num));
                    now = now.add(BigInteger.valueOf(line4Num));
                    
                    currentSum = currentSum.add(now);
                }

                if (operators.get(j).compareTo('*') == 0) {
                    BigInteger now = BigInteger.valueOf(line1Num);
                    now = now.multiply(BigInteger.valueOf(line2Num));
                    now = now.multiply(BigInteger.valueOf(line3Num));
                    now = now.multiply(BigInteger.valueOf(line4Num));
                    
                    currentSum = currentSum.add(now);
                }

                System.out.println(currentSum);
            }
            
            System.out.println("Final sum: " + currentSum.toString());
            
        } catch (IOException e) {
            System.err.println("Erro ao abrir o arquivo: " + e.getMessage());
        }
    }
    
}
