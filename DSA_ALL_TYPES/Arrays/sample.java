import java.util.*;
public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    String[] arr = new String[n];
    
    for(int i = 0; i < n; i ++){
        arr[i] = sc.next();
    }
    
    int[] countArray = new int[26];
    
    for(int i = 0; i < 26; i ++){
        countArray[i] = 97+i;
    }
    
    int[] arr2 = new int[n];
    
    for(int i = 0; i < n; i ++){
        int sum = 0;
        String str = arr[i];
        for(int j = 0; j < str.length(); i ++){
            char ch = str.charAt(j);
            int no = 0;
            for(char h = 'a'; h <= 'z'; h ++){
               if(ch == h){
                sum += countArray[no];
               } 
               no ++;
            }
        }
        arr2[i] = sum;
    }
    
    int[] arr3 = new int[n];
    
    for(int i = 0; i < n ; i ++){
        arr3[i] = arr2[i];
    }
    
    Arrays.sort(arr2);
    String[] arr4 = new String[n];
    
    for(int i = 0; i < n; i ++){
        for(int j = 0; j < n; i ++){
            if(arr2[i] == arr3[j]){
                arr4[i] = str[j];
            }
        }
    }
    System.out.println(Arrays.toString(arr4));

}