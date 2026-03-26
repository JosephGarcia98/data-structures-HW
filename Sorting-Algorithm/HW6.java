import java.util.*;
import java.io.*;
class sortArray{
    int bubbleCount;
    int quickCount;
    int selectionCount;
    
    public sortArray(){
        this.bubbleCount=0;
        this.quickCount=0;
        this.selectionCount=0;
    }
    
    public void bubbleSort(int [] array,int n){
        boolean swapped;
        int temp;
        do{
            swapped=false;
            for(int pos=0;pos<(n-1);pos++){
                if(array[pos]>array[pos+1]){
                    temp=array[pos];
                    array[pos]=array[pos+1];
                    array[pos+1]=temp;
                    swapped=true;
                    this.bubbleCount++;
                }
            }
        }while(swapped);
    }
    
    public void quickSort(int[] array, int low, int high){
        if(low<high){
            int var=partition(array,low,high);
            quickSort(array,low,var-1);
            quickSort(array,var+1,high);
        }
    }
    
    public int partition(int[] arr, int low, int high){
        int pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j <= high - 1; j++) {
            if (arr[j] < pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return (i + 1);
    }
    
    public void swap(int[] arr, int i, int j){
        this.quickCount++;
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    
    public void selectionSort(int[] array,int n){
        int pos=0;
        int temp=0;
        for (int x=0;x<(n-1);x++){
            pos=x;
            for (int q=0;q<(n-1);q++){
                if(array[q]>array[x]){
                    this.selectionCount++;
                    pos=q;
                    temp=array[pos];
                    array[pos]=array[x];
                    array[x]=temp;
                }
            }
        }
        
    }
    
    public String printArray(int[] array){
        String str="";
        for(int x=0;x<array.length;x++){
            str=str+array[x]+" ";
        }
        return str;
    }
    
    public String compareSort(){
        String str="";
        if(bubbleCount<quickCount && bubbleCount<selectionCount){
            str="The bubble sort was the most efficient sort for this array";
        }
        if(quickCount<bubbleCount && quickCount<selectionCount){
            str="The quick sort was the most efficient sort for this array";
        }
        if(selectionCount<bubbleCount && selectionCount<quickCount){
            str="The selection sort was the most efficient sort for this array";
        }
        return str;
    }
    
    public int [] copyArray(int[] array){
        int [] numb=new int[array.length];
        for(int x=0;x<array.length;x++){
            numb[x]=array[x];
        }
        return numb;
    }
    
}
public class MyClass {
    public static void main(String args[]) throws IOException{
        File data= new File("DATA.txt");
        Scanner file= new Scanner (data);
        BufferedWriter output = new BufferedWriter(new FileWriter("output.txt"));
        String str="";
        for(int x=0;x<9;x++){
            sortArray sort=new sortArray();
            str=file.nextLine();
            output.write(str);
            output.newLine();
            str=file.nextLine();
            output.write(str);
            output.newLine();
            int[] array=readArray(str);
            int[] array2=sort.copyArray(array);
            int[] array3=sort.copyArray(array);
            sort.bubbleSort(array,array.length);
            output.write("After bubble sort:");
            output.write(sort.printArray(array));
            output.newLine();
            output.write("The bubble sort swapped " +sort.bubbleCount+ " times");
            output.newLine();
            sort.quickSort(array2,0,array.length-1);
            output.write("After quick sort:");
            output.write(sort.printArray(array2));
            output.newLine();
            output.write("The quick sort swapped " +sort.quickCount+ " times");
            output.newLine();
            sort.selectionSort(array3,array3.length+1);
            output.write("After selection sort:");
            output.write(sort.printArray(array3));
            output.newLine();
            output.write("The selection sort swapped " +sort.selectionCount+ " times");
            output.newLine();
            str=sort.compareSort();
            output.write(str);
            output.newLine();
            output.newLine();
        }
        file.close();
        output.close();
    }
    public static int[] readArray(String str){
        String[] arr=str.split(" ");
        int amount=arr.length;
        int[] array=new int[amount];
        int x=0;
        while(x!=amount){
            array[x]=Integer.parseInt(arr[x]);
            x++;
        }
        return array;
    }
}