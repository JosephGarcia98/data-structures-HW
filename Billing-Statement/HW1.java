import java.util.*;
import java.io.*;
public class MyClass {
    public static void main(String args[]) throws IOException {
        File master= new File("/uploads/Master.txt");
        File transaction= new File("/uploads/Transaction.txt");
        Scanner infile= new Scanner (transaction);
        Scanner file= new Scanner (master);
        ArrayList<String> order=new ArrayList<>();
        ArrayList<String> pay=new ArrayList<>();
        ArrayList<Integer> IDlist=new ArrayList<>();
        ArrayList<Integer> tran=new ArrayList<>();
        int mID=file.nextInt();
        IDlist.add(mID);
        String mName=file.next();
        double oBalance=file.nextDouble();
        char check=infile.next().charAt(0);
        int id=infile.nextInt();
        while(1!=2){
            boolean state=false;
            double nBalance=0;
            while(mID==id){
                if(check=='O' && state==false){
                    int cID=infile.nextInt();
                    state=checkTran(tran, cID);
                    tran.add(cID);
                    order.add(tran.get(tran.size()-1)+ "");
                    order.add(infile.next());
                    double amount=infile.nextDouble();
                    double cost=infile.nextDouble();
                    amount=amount*cost;
                    nBalance=nBalance+amount;
                    order.add(amount+ "");
                }
                if(check=='P' && state==false){
                    int pID=infile.nextInt();
                    state=checkTran(tran, pID);
                    tran.add(pID);
                    pay.add(pID+ "");
                    double payment=infile.nextDouble();
                    double discount=infile.nextDouble();
                    payment=payment+(payment*(discount/100));
                    nBalance=nBalance+(payment*-1);
                    pay.add(payment+ "");
                }
                if(infile.hasNext()==false){
                    break;
                }
                check=infile.next().charAt(0);
                id=infile.nextInt();
            }
            nBalance=print(pay, order, mID, mName, nBalance, oBalance);
            if(infile.hasNext()==false){
                break;
            }
            mID=file.nextInt();
            boolean idCheck=checkTran(IDlist, mID);
            int random=3;
            while(random!=4){
                if(idCheck==false){
                    IDlist.add(mID);
                    mName=file.next();
                    oBalance=file.nextDouble();
                    random++;
            }else{
                mName=file.next();
                oBalance=file.nextDouble();
            }
            }
            order.clear();
            pay.clear();
        }
    }
    public static double print(ArrayList<String> pay, ArrayList<String> order, int id, String name, double nBalance, double oBalance){
        System.out.println(name+ "   " +id);
        int x=0;
        System.out.printf("%n\t\t\tPrevious Balance\t$%s%n%n", oBalance);
        while(x!=order.size()){
            if(x<=order.size()){
                System.out.printf("%s\t\t%s\t\t\t\t$%s0%n", order.get(x), order.get(x+1), order.get(x+2));
            }
            x=x+3;
        }
        x=0;
        nBalance=nBalance+oBalance;
        while(x!=pay.size()){
            if(x<=pay.size()){
                double payment=Double.parseDouble(pay.get(x+1));
                System.out.printf("%s\t\tPayment\t\t\t\t$%.2f%n", pay.get(x), payment);
            }
            x=x+2;
        }
        System.out.printf("%n\t\t\tBalance Due\t\t\t$%.2f%n%n%n%n", nBalance);
        return nBalance; 
    }
    public static boolean checkTran(ArrayList<Integer> tran, int id){
        int x=0;
        boolean repeat=false;
        while(x!=tran.size() || repeat!=false){
            if(id==tran.get(x)){
                repeat=true;
            }
            x++;
        }
        return repeat;
    }
}