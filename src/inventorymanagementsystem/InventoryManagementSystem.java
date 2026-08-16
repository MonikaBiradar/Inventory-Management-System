package inventorymanagementsystem;

class Product
{
    private int productId;
    private String productName;
    private double productPrice;
    private int currentStock;
    
    public Product(int productId,String productName,double productPrice,int currentStock)
    {
        this.productId=productId;
        this.productName=productName;
        this.productPrice=productPrice;
        this.currentStock=currentStock;
        
    }
    
    public int getProductId()
    {
        return productId;
    }
    public int getCurrentStock()
    {
        return currentStock;
    }
    public String getProductName()
    {
        return productName;
    }
    
    public boolean addStock(int Quantity)
    {
        if(Quantity>0)
        {
            currentStock+=Quantity;
            return true;
        }
        else
        {
            System.out.println("Buy Quantity cannot be Negative. Try again.");
            return false;
        }
    }
    
    public boolean removeStock(int Quantity)
    {
        if(Quantity>0)
        {
            if(Quantity<=currentStock)
            {
                currentStock-=Quantity;
                return true;
            }
            else
            {
                System.out.println("Not Enough Stock");
                return false;
            }
        }
        else
        {
            System.out.println("Sell Quantity cannot be Negative. Try again.");
            return false;
        }
    }
    
    public double calculateInventoryValue()
    {
        return currentStock * productPrice;
    }
    @Override
    public String toString()
    {
        return "Product Id: "+productId+
                ", Product Name:"+productName+
                ", Product Price: Rs."+productPrice+
                ", Current Stock:"+currentStock;
    }
}

class Inventory
{
    Product[] product = new Product[200];
    int count=0;
    
    public void addProduct(int productId,String productName,double productPrice,int currentStock)
    {
       if(productPrice>0 && currentStock>=0)
       {
            Product prd = searchProduct(productId);
            if(prd!=null)
            {
                System.out.println("Product Id already exists. Try again.");
            }
            else
            {
                product[count]=new Product(productId,productName,productPrice,currentStock);
                count++;
            }
        }
        else
           System.out.println("ProductPrice cannot be Negative.");
    }
    
    public void displayAllProduct()
    {
        for(int i=0;i<count;i++)
        {
            System.out.println(product[i]);
        }
    }
    
    public Product searchProduct(int productId)
    {
        for(int i=0;i<count;i++)
        {
            if(productId==product[i].getProductId())
            {
                return product[i];
            }
        }
        return null;
    }
    
    public void sellProduct(int productId,int sellQuantity)
    {
        Product prd = searchProduct(productId);
        if(prd!=null)
        {
           if(prd.removeStock(sellQuantity))
               System.out.println("Product: "+prd.getProductName()+" Status: Sold."); 
        }
        else
        {
            System.out.println("Product not Available.");
        }
        
    }
    
    public void buyProduct(int productId,int BuyQuantity)
    {
        Product prd = searchProduct(productId);
        if(prd!=null)
        {
            if(prd.addStock(BuyQuantity))
                System.out.println("Product: "+prd.getProductName()+" Status: Bought.");
        }
        else
        {
            System.out.println("Product not Available.");
        }
    }
    public void removeProduct(int productId)
    {
        boolean found=false;
        int index=0;
        for(int i=0;i<count;i++)
        {
            if(productId==product[i].getProductId())
            {
                index=i;
                found=true;
                break;
            }
        }
        if(found)
        {
            for(int i=index;i<count-1;i++)
            {
                product[i]=product[i+1];
            }
            product[count-1]=null;
            count--; 
        }
        else
            System.out.println("Product Not Found");
    }
    
    public void displayProductInStock()
    {
        for(int i=0;i<count;i++)
        {
            if(product[i].getCurrentStock()>0)
                System.out.println(product[i]);
        }
    }
    
    public String totalInventoryValue()
    {
        double sum=0;
        for(int i=0;i<count;i++)
        {
            sum+= product[i].calculateInventoryValue();
        }
        return "Total Inventory Value: Rs." + sum;
    }
}

public class InventoryManagementSystem {

    public static void main(String[] args) 
    {
        Inventory It = new Inventory();
        It.addProduct(110, "Chocos", 20, 6);
        It.addProduct(114, "Pasta", 79.9, 2);
        It.addProduct(132, "Bournvitta", 238.8, 1);
        It.addProduct(119, "Rice", 499.9, 2);
        It.addProduct(119, "Tomato", 120, 4);
        
        It.buyProduct(114, 3);
        It.sellProduct(110, 4);
        
        It.sellProduct(132, 3);
        
        It.sellProduct(144, 2);
        
        It.removeProduct(119);
        It.sellProduct(132, 1);
        
        It.displayAllProduct();
        
        System.out.println(It.totalInventoryValue());
      
        It.displayProductInStock();
        

        
    }
    
}
