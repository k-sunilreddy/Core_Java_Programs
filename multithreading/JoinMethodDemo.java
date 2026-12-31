package com.multithreading;

class J1Thread extends Thread
{
	@Override
	public void run()
	{
		int sum=0;
		for(int i=0;i<50;i++)
		{
			System.out.println("Thread 1 :"+i);
			sum=sum+i;
		}
		System.out.println("Sum of Thread 1 :"+sum);
	}
}

class J2Thread extends Thread
{
	J3Thread j3;
	 public J2Thread(J3Thread j3)
	 {
		 this.j3=j3;
	 }
	@Override
	public void run()
	{
		int sum=0;
		for(int i=50;i<100;i++)
		{
			System.out.println("Thread 2 :"+i);
			sum=sum+i;
			if(i==75)
			{
				try 
				{
					j3.join();
				} 
				catch (InterruptedException e) 
				{
					e.printStackTrace();
				}
			}
		}
		System.out.println("Sum of Thread 2 :"+sum);
	}
}

class J3Thread extends Thread
{
	@Override
	public void run()
	{
		int sum=0;
		for(int i=100;i<150;i++)
		{
			System.out.println("Thread 3 :"+i);
			sum=sum+i;
		}
		System.out.println("Sum of Thread 3 :"+sum);
	}
}
public class JoinMethodDemo {

	public static void main(String[] args) {
		
	J1Thread j1=new J1Thread();
	j1.start();
	
	J3Thread j3= new J3Thread();
	j3.start();
	
	J2Thread j2=new J2Thread(j3);
	j2.start();
	
	
	
	
	}

}
