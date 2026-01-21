package cc;
// u are given a number u have to find the list of prime number from that number to + 30 . eg n= 80 prime number 110 . you have to print tha pair of prime cousin whose difference is 4 .

import java.util.*;

//step
// 1 check prime n ; 

public class prime_no_diff_4 {
  private static boolean prime(int n){
    for(int i = 2 ; i <= n/2 ; i++){
      if(n % i == 0) return false ; 
    }
    return true ;
  }

  private static boolean diffour(int i , int j){
    if((j-i)%4 == 0) return true;
    return false ;
  }

  public static void main(String[] args) {
    List<Integer> l = new ArrayList<>() ;
    
    
    // input 
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the number : ");
    int n = sc.nextInt();



    for(int i = n ; i < n+30 ;i++){
      if(prime(i)) l.add(i) ;
    }
    for(int i = 0 ; i < l.size()-1;i++){
      if(diffour(l.get(i), l.get(i+1))){
        System.out.print("[" + l.get(i) + " "+ l.get(i+1) + "] ");
      }
    }
  }
}
