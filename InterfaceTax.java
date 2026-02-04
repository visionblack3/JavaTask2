import java.util.*;

interface Taxable {
    double salesTax=7.0;
    double incomeTax=10.5;

    public abstract double calcTax();
}

class Emp implements Taxable
{
    int empId;
    String name;
    double salary;

    public Emp(int id,String name,double salary)
    {
        this.empId=id;
        this.name=name;
        this.salary=salary;
    }

    public double calcTax()
    {
        return ((incomeTax/100)*(this.salary))*12;
    }
}

class Product implements Taxable{
    int pid;
    double price;
    int quant;

    public Product(int id,double price,int quant)
    {
        this.pid=id;
        this.price=price;
        this.quant=quant;
    }

    public double calcTax()
    {
        return ((salesTax/100)*(price/quant));
    }
}
public class InterfaceTax
{
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x=0;
        while(x!=3)
        {
            System.out.print("Enter 1.Income Tax 2.Sales Tax 3.Exit: ");
            x=sc.nextInt();
            if(x==1)
            {
                System.out.print("Enter the id: ");
                int id=sc.nextInt();
                sc.nextLine();
                System.out.print("Enter the name: ");
                String name=sc.nextLine();
                System.out.print("Enter the salary: ");
                double salary=sc.nextDouble();

                Emp e1=new Emp(id,name,salary);
                System.out.println("Income Tax: "+e1.calcTax());
            }
            else if(x==2)
            {
                System.out.print("Enter the product id: ");
                int id=sc.nextInt();
                sc.nextLine();
                System.out.print("Enter the price of the product: ");
                double price=sc.nextDouble();
                System.out.print("Enter the Quantity: ");
                int quant=sc.nextInt();

                Product p1=new Product(id, price, quant);

                System.out.println("Sales Tax:"+p1.calcTax());
            }

        }
    }

}
