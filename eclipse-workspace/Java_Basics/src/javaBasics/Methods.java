package javaBasics;

public class Methods {

	
		void add()
		{
			int a= 15;
			int b = 15;
			
			int sum = a+b;
			System.out.println(sum);		
		}
		
		
		
		int sub()
		{
			int c = 20;
			int d = 5;
			
			int sub = c-d;
			System.out.println(sub);
			return sub;
		
		
	}
		
		public static void main(String args[])
		{
			Methods obj = new Methods();
			obj.add();
			obj.sub();
		}
}
	



