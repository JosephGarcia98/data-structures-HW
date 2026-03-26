class Main {
    public static void main(String[] args) {
        int x=9;
        int[] arr=new int[9];
        printArr(arr,x);
    }
    
    public static int printArr(int [] arr, int x){
      if(x==1){
          return x;
      }
      x--;
      printArr(arr,x);
      for(int p=0; p<arr.length; p++){
          System.out.printf("%s%s\t\t", p, x);
      }
      System.out.println("");
      return x;
    }
}