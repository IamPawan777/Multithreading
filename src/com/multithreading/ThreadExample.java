package com.multithreading;


/* 1. every task write in run method only..........
* 2.  call only start() method...if want to achieve Multithreading....
*     if we call to run() method program behave like single thread.........
* 3.  Thread  -> implicitly import java.lang.Thread package 
*/

//1..every java program have single default thread name-"main", priority:"5"
public class ThreadExample {
	public static void main(String[] args) {

		System.out.println("Thread Name: "+Thread.currentThread().getName());
		System.out.println("Priority: "+Thread.currentThread().getPriority());
	}
}




////2...Can change the name and priority of default thread......
//public class ThreadExample {
//	public static void main(String[] args) {
//		Thread thread = Thread.currentThread();
//		thread.setName("harry");
//		thread.setPriority(1);
//		
//		String name=thread.getName();
//		int pri=thread.getPriority();
//		System.out.println("Thread Name: "+name+" | Priority: "+pri);
//	}
//}





////3...A..Thread class extends......
//class Example extends Thread{
//	@Override
//	public void run() {
//		for(int i=0;i<5;i++) {
//			System.out.println("Thread :"+i);
//		}
//	}
//}
//public class ThreadExample {
//	public static void main(String[] args) throws InterruptedException {
//		Example obj=new Example();
//		obj.start();
//		obj.join();
//		
//		Example obj2=new Example();
//		obj2.start();
//		obj2.join();
//		
//		Example obj3=new Example();
//		obj3.start();
//		// obj.run();			//start() method not initialized i.e. runnable state m nhi jayega (start -> run)
//	}
//}






//// 4....B.. Anonymous class implementation.....
//public class ThreadExample {
//	public static void main(String[] args) {
//		Thread thread=new Thread(new Runnable() {
//			@Override
//			public void run() {
//				System.out.println("Anonymous Runnable class");				
//			}
//		});
//		// OR....
//		Thread thread2=new Thread(() -> System.out.println("Anonymous Runnable class")	);
//		
//		thread.start();
//		thread2.start();
//	}
//}





//// 5. Multiple Thread.....
//import java.util.Scanner;
//class Demo extends Thread{
//	  public void run() {
//		  System.out.println("Demo class");
//		  Scanner sc = new Scanner(System.in);
//		  System.out.println("Enter first number: ");
//		  int a = sc.nextInt();
//		  System.out.println("Enter second number: ");
//		  int b = sc.nextInt(); 
//		  System.out.println("Sum is: "+(a+b));
//		  System.out.println("******************");
//	}
//}
//class Demo2 extends Thread {
//	public void run() {
//	  System.out.println("Demo2 class");
//	  try {
//	      for (int i = 1; i <= 3; i++) {
//	    	  System.out.println("for loop.."+i);
//	    	  Thread.sleep(3000);
//	      }
//	  } 
//	  catch (Exception e) {
//	      System.out.println(e);
//	  }
//	  
//	  System.out.println("after sleep.");
//	  System.out.println("---------------");
//	}
//}
//
//public class ThreadExample {
//	public static void main(String[] args) {
//		System.out.println("Main Thread");
//		Demo demo=new Demo();
//		Demo2 demo2=new Demo2();
//		demo.start();
//		demo2.start();
//	}
//}





////6.1..runnable interface implements.........
//import java.util.Scanner;
//class Demo implements Runnable{
//    public void run() {
//        System.out.println("Demo class");
//    }
//}
//class Demo2 implements Runnable {
//    public void run() {
//        System.out.println("Demo2 class");
//        for (int i = 1; i <= 3; i++)
//        System.out.println("for loop.."+i);
//    }
//}
//class ThreadExample {
//    public static void main(String[] args) {
//        Demo obj = new Demo();                      //..no thread created....
//        Demo2 obj2 = new Demo2();
//        
//        Thread t1 = new Thread(obj);                //..now here thread created.....
//        Thread t2 = new Thread(obj2);
//        t1.start();
//        t2.start();
//    }
//}






////6.2...single run() method but multiple threads and start..........
//import java.util.Scanner;
//class Demo extends Thread{
//  public void run() {
//      String tname = Thread.currentThread().getName();
//      if(tname.equals("sumNum"))          //...*here executes both some time sumName() and some time forLoop() method
//          sumNum();
//      else
//          forLoop();
//  }
//  void sumNum() {
//      System.out.println("sumNum........................");
//      Scanner sc = new Scanner(System.in);
//      System.out.println("Enter number: ");
//      int a = sc.nextInt();
//      System.out.println("Enter 2nd number: ");
//      int b = sc.nextInt();
//      int c = a+b;
//      System.out.println("Sum is:"+c);
//      System.out.println("sumNum........................ended");
//  }
//  void forLoop() {
//     System.out.println("forLoop.....................");
//      try {
//          for (int i = 1; i <= 3; i++) {
//        	  System.out.println("for loop.."+i);
//          	  Thread.sleep(3000);
//          }
//      } 
//      catch (Exception e) {
//          System.out.println(e);
//      }
//      System.out.println("forLoop........................ended");
//  }
//}
//public class ThreadExample {
//  public static void main(String[] args) {
//      System.out.println("main thread..");
//      Demo obj = new Demo();                     
//      Demo obj2 = new Demo();
//
//      obj.setName("sumNum");
//      obj2.setName("forLoop");        
//     
//      obj.start();             
//      obj2.start();
//  }
//}





////7...join method.....after completing first thread second thread execute..........
//
//import java.util.Scanner;
//
//class Demo extends Thread{
//  public void run() {
//      Scanner sc = new Scanner(System.in);
//      System.out.println("Enter 1st number: ");
//      int a = sc.nextInt();
//      System.out.println("Enter 2nd number: ");
//      int b = sc.nextInt();
//      System.out.println("sum is: "+(a+b));
//  }
//}
//
//class Demo2 extends Thread {
//  public void run() {
//      try {
//          for (int i = 1; i <= 3; i++) {
//              System.out.println("for loop.."+i);
//              Thread.sleep(2000);
//          }
//      } catch (Exception e) {
//          System.out.println("catch block");
//      }       
//  }
//}
//
//class ThreadExample {
//  public static void main(String[] args) throws InterruptedException {
//      System.out.println("main thread..");
//      Demo obj = new Demo();                      //..no thread created....
//      Demo2 obj2 = new Demo2();
//      
//      obj.start();
//      obj2.join();
//      obj2.start();
//  }
//}





////8.1..Synchronized method...  [ thread safety ]......
//class Demo extends Thread{
//	public synchronized void disp(String name) {
//		for(int i = 0; i < 2; i++) {
//			try {
//				Thread.sleep(1000);
//			} 
//			catch (InterruptedException e) {
//				e.printStackTrace();
//			}
//			System.out.println(name);
//		}
//	}
//}
//
//class ThreadExample extends Thread{
//	Demo ob;
//	String name;
//	
//	ThreadExample(Demo d, String name){
//		this.ob = d;
//		this.name = name;
//	}
//	public void run() {
//		ob.disp(name);
//	}
//	public static void main(String[] args) {
//		Demo obx = new Demo();
//		ThreadExample obj1 = new ThreadExample(obx, "aaaa");
//		ThreadExample obj2 = new ThreadExample(obx, "bbbb");
//		ThreadExample obj3 = new ThreadExample(obx, "cccc");
//		
//		obj1.start();
//		obj2.start();
//		obj3.start();
//	}
//}





////8.2.....Syncronized keyword..............
//class MyThread implements Runnable {
//  public void run() {
//      try {
//          System.out.println(Thread.currentThread().getName()+ " Online booking.........");         //..booking always together
//          Thread.sleep(2000);        
//      synchronized(this) {                                                      				  //..single car allotment one by one...lock
//          System.out.println(Thread.currentThread().getName()+" start the Car.........");
//          Thread.sleep(2000);
//          System.out.println(Thread.currentThread().getName()+" Got the car and drive.........");
//          Thread.sleep(2000);
//          System.out.println(Thread.currentThread().getName()+" Come back and pack again.........");
//          Thread.sleep(2000);
//      }            
//      } catch (Exception e) {
//          System.out.println(e);    
//      }
//  }
//}
//class ThreadExample {
//  public static void main(String[] args) {
//      MyThread obj = new MyThread();
//      
//      Thread t1 = new Thread(obj);                 //....thread 1.......
//      Thread t2 = new Thread(obj);                 //....thread 2......
//      Thread t3 = new Thread(obj);                  //....thread 3.......
//
//      t1.setName("1-person -> ");
//      t2.setName("2-person -> ");
//      t3.setName("3-person -> ");
//
//      t1.start();
//      t2.start();
//      t3.start();
//  }
//}






////.....9.setPriority() & setname() and getpriority() & getName().....
//class V extends Thread {
//}
//class R extends Thread {
//}
//class D extends Thread {
//}
//public class ThreadExample extends Thread {
//	public static void main(String[] args) {
//		V v = new V();
//		v.setName("Virat kohli");
//		R r = new R();
//		r.setName("Rohit Sharma");
//		D d = new D();
//		d.setName("M S Dhoni");
//		
//		v.setPriority(MAX_PRIORITY);
//		System.out.println("priority: "+v.getPriority()+" name: "+v.getName());
//		r.setPriority(v.getPriority()-1);
//		System.out.println("prioriyt: "+r.getPriority()+" name: "+r.getName());
//		d.setPriority(r.getPriority()-1);
//		System.out.println("priority: "+d.getPriority()+" name: "+d.getName());
//		
//	}
//}





////...........10.check theard -> is daemon, is alive...........
//public class ThreadExample extends Thread{
//	public void run() {
//		for(int i=0; i<5; i++) {
//			System.out.println("hiiiiiiiiiiiiiiiiii");
//		}
//	}
//	public static void main(String[] args) {
//		ThreadExample obj = new ThreadExample();
//		obj.start();
//		System.out.println(obj.isDaemon());				//return privious thread
//		System.out.println(obj.isAlive());      		//return current thread
//		System.out.println(obj.isInterrupted());        //return if two or more thread interrupt to each other
//	}
//}






// class MyThread1 extends Thread{
// 	public void run() {
// 		System.out.println("T1");
// 	}
// }
// class MyThread2 extends Thread{
// 	public void run() {
// 		System.out.println("T2");
// 	}
// }
// class MyThread3 extends Thread{
// 	public void run() {
// 		System.out.println("T3");
// 	}
// }
// public class ThreadExample{
// 	public static void main(String[] args) throws InterruptedException {
// 		MyThread1 obj1=new MyThread1();
// 		MyThread2 obj2=new MyThread2();
// 		MyThread3 obj3=new MyThread3();
// 		obj1.start();
// 		obj1.join();
		
// 		obj3.start();
// 		obj3.join();
		
// 		obj2.start();
// 	}
// }


