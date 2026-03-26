import java.io.*;
import java.util.*;
class wood {
	private int widget;
	private double price;
	
	public wood(int widget, double price) {
		this.widget=widget;
		this.price=price;
	}
	public int getWidget() {
		return widget;
	}

	public double getPrice() {
		return price;
	}

	public void setWidget(int widget) {
		this.widget=widget;
	}

	public void setPrice(double price) {
		this.price=price;
	}
}
public class MyClass {
    public static void main(String args[]) throws IOException{
        BufferedReader data = new BufferedReader(new FileReader("/uploads/data.txt"));
        LinkedList<wood> oakList = new LinkedList<>();
        LinkedList<wood> cherryList = new LinkedList<>();
        int oak=0;
        int oakTotal=0;
        int cherry=0;
        int cherryTotal=0;
        int value=0;
        double prom=0;
        double price=0;
        double total=0;
        while(data.ready()!=false){
            String line = data.readLine();
            String[] str = line.split("\\s+");
            if(str[0].equals("R")){
                value=Integer.parseInt(str[2]);
                price=Double.parseDouble(str[3].substring(1));
                if(str[1].equals("O")){
                    oakList.add(new wood(value, price));
                    oak=oak+value;
                    oakTotal=oakTotal+oak;
                    System.out.printf("%s oak widgets received priced at $%.0f a widget\n", value, price);;
                }
                if(str[1].equals("C")){
                    cherryList.add(new wood(value, price));
                    cherry=cherry+value;
                    cherryTotal=cherryTotal+cherry;
                    System.out.printf("%s cherry widgets received priced at $%.0f a widget\n", value, price);;
                }
            }
            if(str[0].equals("S")){
                value=Integer.parseInt(str[2]);
                if(str[1].equals("O")){
                    if(value<=oakList.get(0).getWidget()){
                        price=oakList.get(0).getPrice();
                        oakList.get(0).setWidget(oakList.get(0).getWidget()-value);
                        oakTotal=oakTotal-value;
                        System.out.printf("%s widgets of oak wood sold for $%.2f for a total of $%.2f\n" ,value,price*1.4,(value*(price*1.4))-((value*(price*1.4))*prom));
                    }else{
                        System.out.printf("Order of %s oak widgets\n",value);
                        if(value>oakTotal){
                            while(oakList.size()!=0){
                                value=value-oakList.get(0).getWidget();
                                price=oakList.get(0).getWidget()*(oakList.get(0).getPrice()*1.4);
                                price=price-(price*prom);
                                System.out.printf("   %s oak widgets at $%.2f each   Sales:$%.2f\n", oakList.get(0).getWidget(),oakList.get(0).getPrice()*1.4, price);
                                oakList.remove(0);
                            }
                            System.out.printf("Remainder of %s pieces of Oak wood not available\n", value);
                            oakTotal=0;
                        }
                        if(value<oakTotal){
                            oakTotal=oakTotal-value;
                            while(value!=0){
                                if(value>oakList.get(0).getWidget()){
                                    price=oakList.get(0).getWidget()*(oakList.get(0).getPrice()*1.4);
                                    System.out.printf("   %s at %.2f each   Sales:$%.2f\n",oakList.get(0).getWidget(),oakList.get(0).getPrice()*1.4, price);
                                    value=value-oakList.get(0).getWidget();
                                    total=total+price;
                                    oakList.remove(0);
                                }
                                if(value<oakList.get(0).getWidget()){
                                    price=value*(oakList.get(0).getPrice()*1.4);
                                    total=total+price;
                                    oakList.get(0).setWidget(oakList.get(0).getWidget()-value);
                                    System.out.printf("   %s at %.2f each   Sales:$%.2f\n", value,oakList.get(0).getPrice()*1.4, price);
                                    value=0;
                                }
                            }
                            total=total-(total*prom);
                            System.out.printf("   Total sale: $%.2f\n", total);
                            
                        }
                    }
                }
                if(str[1].equals("C")){
                    if(value<=cherryList.get(0).getWidget()){
                        price=cherryList.get(0).getPrice();
                        cherryTotal=cherryTotal-value;
                        cherryList.get(0).setWidget(cherryList.get(0).getWidget()-value);
                        System.out.printf("%s widgets of cherry wood sold for $%.2f for a total of $%.2f \n" ,value,price*1.4,(value*(price*1.4))-((value*(price*1.4))*prom));
                    }else{
                        System.out.printf("Order of %s cherry widgets\n",value);
                        if(value>cherryTotal){
                            while(cherryList.size()!=0){
                                value=value-cherryList.get(0).getWidget();
                                price=cherryList.get(0).getWidget()*(cherryList.get(0).getPrice()*1.4);
                                System.out.printf("  %s cherry widgets at %s each   Sales:$%.2f\n", cherryList.get(0).getWidget(),cherryList.get(0).getPrice()*1.4, price);
                                cherryList.remove(0);
                            }
                            System.out.printf("Remainder of %s pieces of cherry wood not available\n", value);
                            cherryTotal=0;
                        }
                        if(value<cherryTotal){
                            cherryTotal=cherryTotal-value;
                            while(value!=0){
                                if(value>cherryList.get(0).getWidget()){
                                    price=cherryList.get(0).getWidget()*(cherryList.get(0).getPrice()*1.4);
                                    System.out.printf("   %s at $%.2f each   Sales:$%.2f\n",cherryList.get(0).getWidget(),cherryList.get(0).getPrice()*1.4,price);
                                    value=value-cherryList.get(0).getWidget();
                                    total=total+price;
                                    cherryList.remove(0);
                                }
                                if(value<cherryList.get(0).getWidget()){
                                    price=value*(cherryList.get(0).getPrice()*1.4);
                                    total=total+price;
                                    cherryList.get(0).setWidget(cherryList.get(0).getWidget()-value);
                                    System.out.printf("   %s at $%.2f each   Sales:$%.2f\n", value,cherryList.get(0).getPrice()*1.4, price);
                                    value=0;
                                }
                            }
                            total=total-(total*prom);
                            System.out.printf("   Total sale: $%.2f\n", total);
                        }
                    }
                }
                prom=0;
                total=0;
            }
            if(str[0].equals("P")){
               prom=(Double.parseDouble(str[1].substring(0, str[1].length() - 1)))/100;
               System.out.printf("Promotion for next sale %%%.0f off\n", prom*100);
            }
            oak=0;
            cherry=0;
        }
        System.out.println("The remaining widgets:");
        while(oakList.size()!=0){
            System.out.printf("%s oak widgets for a price of %s\n", oakList.get(0).getWidget(),oakList.get(0).getPrice());
            oakList.remove(0);
        }
        while(cherryList.size()!=0){
            System.out.printf("%s cherry widgets for a price of %s\n", cherryList.get(0).getWidget(),cherryList.get(0).getPrice());
            cherryList.remove(0);
        }
    }
}