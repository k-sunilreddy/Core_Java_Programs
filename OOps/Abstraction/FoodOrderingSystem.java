package com.OOps.Abstraction;

// Create an abstract class food order system with abstract methods such as calculate bill() and prepare order().
// Create bill classes Pizza Order, Burger Order, Biryani Order and implement the methods differently.

abstract class FoodOrder
{
	abstract void calculatebill();
	
	abstract void prepareOrder();
	
}
class PizzaOrder extends FoodOrder
{
	@Override
	void calculatebill()
	{
		double bill=200;
		
		System.out.println("Pizza calculate bill Rs. "+bill);
	}
	
	@Override
	void prepareOrder()
	{
		System.out.println("Your Order is prepared");
	}
	
}

class BurgerOrder extends FoodOrder
{
	@Override
	void calculatebill()
	{
		double bill=150;
		System.out.println("Burger calculate bill Rs. "+bill);
	}
	
	@Override
	void prepareOrder()
	{
		System.out.println("Your Order is prepared");
	}
}

public class FoodOrderingSystem {

	public static void main(String[] args) {
		
	}

}
