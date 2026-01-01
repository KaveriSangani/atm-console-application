package my.Practice;

public class Shop {
	static int pizza=1000;
    public static void greetings() {
    	System.out.println("welcome to pizza store");
    }
    public void sellingPizza(int pizzacost) {
    	System.out.println("do you want extra cheese");
    	pizza+=pizzacost;
    }
    public static void buyingPizza(int pizzacost) {
    	System.out.println("how much ruppes");
    	pizza-=pizzacost;
    }
    public static void main(String args[]) {
    	Shop pizza=new Shop();
    	greetings();
    	System.out.println("pizza cost "+ pizza.getpizza());
    	pizza.sellingPizza(1000);
    	System.out.println("pizza cost "+ pizza.getpizza());
    	buyingPizza(400);
    	System.out.println("pizza cost "+ pizza.getpizza());
    }
	private int getpizza() {
		return pizza;
	}
    
    
    
}
