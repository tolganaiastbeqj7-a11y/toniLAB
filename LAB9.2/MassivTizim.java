 import java.util.ArrayList;
import java.util.List;

    public class MassivTizim {

        public static void main(String[] args) {
            int[][] matrix = {
                    {1, 1, 1},
                    {2, 2, 2},
                    {3, 3, 3}
            };

            System.out.println("Двумерный массив matrix:");
            for (int i = 0; i < matrix.length; i++) {
                for (int j = 0; j < matrix[i].length; j++) {
                    System.out.print(matrix[i][j] + " ");
                }
                System.out.println();
            }

            List<ArrayList<Integer>> nums = new ArrayList<>();
            for (int i = 0; i < 3; i++) {
                nums.add(new ArrayList<>());
            }

            for (int i = 0; i < matrix.length; i++) {
                for (int j = 0; j < matrix[i].length; j++) {
                    nums.get(i).add(matrix[i][j]);
                }
            }

            System.out.println("\nДвумерный список nums:");
            for (int i = 0; i < nums.size(); i++) {
                for (int j = 0; j < nums.get(i).size(); j++) {
                    System.out.print(nums.get(i).get(j) + " ");
                }
                System.out.println();
            }
        }
    }

