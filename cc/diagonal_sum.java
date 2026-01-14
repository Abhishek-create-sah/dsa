package cc;

//write a program to print the sum of diagonal elements of two matrices of same size cc
public class diagonal_sum {
  public static void main(String[] args) {
    String[][] m1 = {
    {"1", "2", "3"}, 
    {"4", "5", "6"}, 
    {"7", "8", "9"}
  };
  String[][] m2 = {
      {"1", "2", "3"}, 
      {"4", "5", "6"}, 
      {"7", "8", "9"}
    };

    String res[][] = new String[2][3] ;
    for(int i = 0 ; i <= 2 ;i++){
      res[0][i] = m1[i][i]+m2[i][i];
      res[1][i] = m1[i][2-i]+m2[i][2-i];
    }

    for(int i = 0 ; i < 2 ;i++){
      for(int j = 0 ; j < 3 ;j++){
        System.out.print(res[i][j] + " ");
      }
      System.out.println();
    }
  }
}
