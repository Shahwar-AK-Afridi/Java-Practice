public class Main{

    public static void main(String args[]){

        PriceCalculator calculate = new PriceCalculator();
        double finalPrice;
        
        calculate.setDiscountStrategy(new NoDiscount());
        finalPrice = calculate.calculateFinalPrice(5000.0);
        System.out.println(finalPrice);
        
        calculate.setDiscountStrategy(new TenPercentDiscount());
        finalPrice = calculate.calculateFinalPrice(5000.0);
        System.out.println(finalPrice);
        
        calculate.setDiscountStrategy(new TwentyPercentDiscount());
        finalPrice = calculate.calculateFinalPrice(5000.0);
        System.out.println(finalPrice);
    }
}

interface DiscountStrategy{

    public double applyDiscount(double price);
}

class NoDiscount implements DiscountStrategy{

    @Override
    public double applyDiscount(double price){

        return price;
    }    
}


class TenPercentDiscount implements DiscountStrategy{

    @Override
    public double applyDiscount(double price){

        return 0.9*price;
    }
    
}

class TwentyPercentDiscount implements DiscountStrategy{

    @Override
    public double applyDiscount(double price){

        return 0.8*price;
    }
    
}


class PriceCalculator{

    private DiscountStrategy discountStrategy;
    
    public void setDiscountStrategy(DiscountStrategy strategy){

        this.discountStrategy = strategy;
    }

    public double  calculateFinalPrice(double price){

        if(this.discountStrategy == null){

            System.out.println("No Discount Strategy Selected");
            return 0.0;
        
        }else{

            return this.discountStrategy.applyDiscount(price);
            
        }
        
    }
}


