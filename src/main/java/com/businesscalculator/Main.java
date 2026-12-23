import java.util.*;
class MainClass
{
    public static void main(String args[])
    {
        int index=-1;
        Scanner sc=new Scanner(System.in);
        System.out.println("Welcome to the Business Calculator");
        CREATEACCOUNT account=new CREATEACCOUNT();
        System.out.println("enter your escape word:");
        String exitWord=sc.nextLine();
        System.out.println("account created successfully");
        System.out.println("enter the product or service name:");
        String name=sc.nextLine();
        if(name.length()==0)
        {
            System.out.println("product/service name cannot be empty");
            return;
        }
        System.out.println("enter the number of different categories to the above item/service:");
        int len=sc.nextInt();
        sc.nextLine();
        String types[]=new String[len];
        int prices[]=new int[len];
        for(int i=0;i<len;i++)
        {
            
            System.out.println("enter the name of "+name+" type - "+(i+1));
            types[i]=sc.nextLine();
            if(types[i].length()==0)
            {
                System.out.println("type name cannot be empty");
                i--;
            }
        }
        for(int i=0;i<len;i++)
        {
            System.out.println("enter the price of "+types[i]+" - ");
            prices[i]=sc.nextInt();
            if(prices[i]<0)
            {
                System.out.println("price cannot be negative");
                i--;
            }
        }
        System.out.println("Enter the number of different types of bulk discounts applicable");
        int discountCount=sc.nextInt();
        while(discountCount<0)
        {
            System.out.println("discount count cannot be negative try again");
            discountCount=sc.nextInt();
        }
        int discountQuantity[]=new int[discountCount];
        double discounts[]=new double[discountCount];
        for(int i=0;i<discountCount;i++)
        {
            System.out.println("enter the quantity threshold for bulk purchase "+(i+1));
            discountQuantity[i]=sc.nextInt();
            if(discountQuantity[i]<0)
            {
                System.out.println("quantity threshold cannot be negative");
                i--;
            }
            System.out.println("enter the discount percentage for bulk purchase "+(i+1));
            discounts[i]=sc.nextDouble();
            if(discounts[i]<0)
            {
                System.out.println("discount percentage cannot be negative");
                i--;
            }
        }
        double sales=0;
        while(true)
        {
            sc.nextLine(); 
            System.out.println("your options for "+name+" are:");
            for(int i=0;i<len;i++)
            {
                System.out.println((i+1)+". "+types[i]);
            }
            boolean found=false;
            while(found==false)
            {
            System.out.println("enter the type of "+name+" you want to purchase:");
            String type=sc.nextLine();
            if(type.equalsIgnoreCase(exitWord))
            {
                System.out.println("enter your account name;");
                String checkName=sc.nextLine();
                System.out.println("enter your account password:");
                String password=sc.nextLine();
                boolean isValid=account.Check(checkName,password);
                if(isValid!=true)
                {
                    System.out.println("Invalid credentials. Please try again.");
                    continue;
                }
                else
                {
                    System.out.println("Total sales: "+sales);
                    System.out.println("Thank you for using the Business Calculator!");
                    System.exit(0);
                }

            }
            index=-1;
            for(int i=0;i<len;i++)
            {
                if(types[i].equalsIgnoreCase(type))
                {
                    index=i;
                    found=true;
                    break;
                }
                else if(types[i].toLowerCase().contains(type.toLowerCase()))
                {
                    index=i;
                    found=true;
                    break;
                }
            }
            }
            if(index==-1)
            {
                System.out.println("invalid type entered");
                continue;
            }
            System.out.println("enter the quantity of "+types[index]+" you want to purchase:");
            int quantity=sc.nextInt();
            if(quantity<0)
            {
                System.out.println("quantity cannot be negative");
                continue;
            }
            double totalPrice=prices[index]*quantity;
            int maxDiscount=-1;
            for(int i=0;i<discountCount;i++)
            {
                if(quantity>=discountQuantity[i] &&
                    (maxDiscount==-1 || discounts[i]>discounts[maxDiscount]))
                {
                    maxDiscount=i;
                }
            }
            if(maxDiscount!=-1)
            {
                totalPrice=totalPrice-(totalPrice*discounts[maxDiscount]/100);
            }
            System.out.println("Total price for "+quantity+" "+types[index]+" is: "+totalPrice);
        sales+=totalPrice;
        }

    }
}
class CREATEACCOUNT
{
    private String accountName;
    private String password;
    private String exitWord;
    CREATEACCOUNT()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your account username");
        accountName=sc.nextLine();
        System.out.println("set your password");
        password=sc.nextLine();
    }
    boolean Check(String accountName,String password)
    {
        if(this.accountName.equals(accountName) && this.password.equals(password))
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}
 