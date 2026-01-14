package cc;
import java.util.* ;


public class train_arrv_dept {
  private static int total_platform(float[] s , float[] e , int n){
    Arrays.sort(s);
    Arrays.sort(e);

    int platform_needed = 0;
    int mx_platform = 0 ;

    int i = 0 ; // arrival
    int j = 0 ; // deperature

    while( i < n && j < n){
      if(s[i] <= e[j]){ // next event arrival  platform incr
        platform_needed++ ;
        i++ ;
      } else {
        platform_needed-- ; // next event deperature , platform decr
        j++ ;
      }
      if(platform_needed > mx_platform){
        mx_platform = platform_needed ;
      }
    }
    return mx_platform ;
  }
  public static void main(String[] args) {
    float[] s = new float[] {2f,2.1f,3f,3.2f,3.5f,5f};
    float[] e = new float[] {2.3f,3.4f,3.2f,4.3f,4f,5.2f} ;
    System.out.println(total_platform(s,e,6));
  }
}
