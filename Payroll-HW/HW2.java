import java.util.*;
import java.io.*;
public class MyClass {
    public static void main(String args[]) throws IOException {
        BufferedReader payroll = new BufferedReader(new FileReader("payroll.txt"));
        BufferedReader peronnel = new BufferedReader(new FileReader("personnel.txt"));
        BufferedWriter output = new BufferedWriter(new FileWriter("output.txt"));
        ArrayList<Double> hours=new ArrayList<>();
        ArrayList<String> list=new ArrayList<>();
        int ID1=Integer.parseInt(payroll.readLine());
        int ID2=Integer.parseInt(peronnel.readLine());
        String str="";
        String s="";
        String line="";
        double hold=0;
        double pay=0;
        boolean check=true;
        int y=0;
        while(payroll.ready()!=false){
            while(ID1==ID2){
                String name=peronnel.readLine();
                String addr1=peronnel.readLine();
                String addr2=peronnel.readLine();
                String hour=peronnel.readLine();
                double[] arrPay=convertPL(hour);
                int amount=Integer.parseInt(payroll.readLine());
                for(int x=1; x<=amount; x++){
                    line=payroll.readLine();
                    String [] arr=line.split(" ");
                    String [] arr1=arr[0].split(":");
                    String [] arr2=arr[1].split(":");
                    hold=Double.parseDouble(arr1[0]);
                    hold=hold+ (Double.parseDouble(arr1[1])/60);
                    hours.add(hold);
                    hold=Double.parseDouble(arr2[0]);
                    hold=hold+ (Double.parseDouble(arr2[1])/60);
                    hours.add(hold);
                }
                pay=determinePay(hours, arrPay);
                hours.clear();
                str=str.format("%s\t000%s\t%.2f", name, ID1, pay);
                list.add(str);
                if(payroll.ready()==true){
                    s=payroll.readLine();
                    ID1=Integer.parseInt(payroll.readLine());
                    s=peronnel.readLine();
                    ID2=Integer.parseInt(peronnel.readLine());
                }else{
                    ID1=0;
                    break;
                }
            }
        }
        list=sortList(list);
        for(int q=0; q<list.size(); q++){
            output.write(list.get(q));
            output.newLine();
        }
        peronnel.close();
        payroll.close();
        output.close();
    }
    public static double [] convertPL(String str){
        double[] arr=new double[3];
        String[] Arr=str.split(" ");
        arr[0]=Double.parseDouble(Arr[0]);
        arr[1]=Double.parseDouble(Arr[1]);
        arr[2]=Double.parseDouble(Arr[2]);
        return arr;
    }
    public static ArrayList<String> sortList(ArrayList<String> list){
        int x=1;
        int y=0;
        String str="";
        while(y!=list.size()){
            while(x!=list.size()){
                if(list.get(y).compareTo(list.get(x))<0){
                    str=list.get(x);
                    list.set(x, list.get(y));
                    list.set(y, str);
                }
                x++;
            }
            y++;
            x=0;
        }
        return list;
    }
    public static double determinePay (ArrayList<Double> list, double [] arr){
        double pay=0;
        double pay2=0;
        double start=0;
        double end=0;
        int x=0;
        boolean q2=false;
        while(x!=list.size()){
            if(list.get(x)<=12 && list.get(x)>5){
                start=list.get(x)+12;
            }else{
                start=list.get(x);
            }
            if(list.get(x+1)<=12 && list.get(x+1)>6){
                end=list.get(x+1)+12;
            }else{
                end=list.get(x+1);
            }
            if(start<21 && start>17){
                pay=pay+((9-list.get(x))*arr[0]);
                q2=true;
            }
            if(start>=21){
                pay=pay+((12-list.get(x))*arr[1]);
            }
            if(start<=12){
                pay=pay+list.get(x)*arr[2];
            }
            if(end<21 & end>17){
                pay=pay+((9-list.get(x+1))*arr[0]);
                if(start<21 && start>17){
                    pay=((9-list.get(x+1))*arr[0])-((9-list.get(x))*arr[0]);
                }
            }
            if(end>21){
                pay=pay+((list.get(x+1)-9)*arr[1]);
                if(start>=21){
                    pay=((list.get(x+1)-9)*arr[1])-((list.get(x)-9)*arr[1]);
                }
            }
            if(end<=6){
                 pay=pay+list.get(x+1)*arr[2];
                 if(q2==true){
                     pay=pay+(3*arr[1]);
                 }
                 if(start<=6){
                     pay=((list.get(x+1))*arr[2])-((list.get(x))*arr[2]);
                 }
            }
            q2=false;
            pay2=pay2+pay;
            pay=0;
            x=x+2;
        }
        return pay2;
    }
}