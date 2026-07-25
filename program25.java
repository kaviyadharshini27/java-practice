import java.util.*;
public class program25 {
    public static void main(String[] args) {
            //    i
      String a = "2um 2uM evlo???";
      int vow = 0,cons=0,spl=0,num=0;
      String vowel = "aeiouAEIOU";
  for(char k : a.toCharArray()){
    if(vowel.indexOf(k) != -1)
      vow++;
    else if(k >=65&&k <=90 || k>='a' &&k<='z')
     cons++;
    else if(k>='0'&&k<='9')
     num++;
    else 
     spl++;
  }     
  System.out.println(vow);
  System.out.println(cons);
  System.out.println(num);
  System.out.println(spl);
      
    }
}