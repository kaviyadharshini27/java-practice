public class program27 {
    public static void main(String[] args) {
     char a[] ="849@!#875".toCharArray();
                  // i
     for(int i=0,j=a.length-1;i<j;i++,j--){
       while(i<j && !(a[i]>='a'&&a[i]<='z'||a[i]>='0' &&a[i]<='9'))
        i++;
       while(i<j && !(a[j]>='a'&&a[j]<='z'||a[j]>='0' &&a[j]<='9'))
        j--;
       char t= a[i];
       a[i]=a[j];
       a[j]=t;
     }
     System.out.println(String.copyValueOf(a));
     
     
    }
}

//Reverse only alphanumeric chars in string
