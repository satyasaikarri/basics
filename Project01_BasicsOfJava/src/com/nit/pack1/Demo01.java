package com.nit.pack1;

public class Demo01 {

	public static void main(String[] args) {
			System.out.println("Thread Id\t:"+Thread.currentThread().getId());
			System.out.println("Thread Name\t:"+Thread.currentThread().getName());
			System.out.println("Thread Priority\t:"+Thread.currentThread().getPriority());
			System.out.println("Thread Class\t:"+Thread.currentThread().getClass());
			System.out.println("Thread State\t:"+Thread.currentThread().getState());
			System.out.println("Thread ContextLoader\t:"+Thread.currentThread().getContextClassLoader());
			System.out.println("Thread Group NameName\t:"+Thread.currentThread().getThreadGroup().getName());
		System.out.println("=========================");
			Thread   th1 =new Thread("thread1");
			System.out.println("Thread current Id\t:"+Thread.currentThread().getId());
			System.out.println("Thread Id\t:"+th1.getId());
			System.out.println("Thread threadId\t:"+th1.threadId());
			System.out.println("Thread current Name\t:"+Thread.currentThread().getName());
			System.out.println("Thread Name\t:"+th1.getName());
			System.out.println("Thread Group name\t:"+th1.getThreadGroup());
			System.out.println("======================================");
			Thread   th2 =new Thread("thread2");
			System.out.println("Thread current Id\t:"+Thread.currentThread().getId());
			System.out.println("Thread Id\t:"+th1.getId());
			System.out.println("Thread threadId\t:"+th1.threadId());
			System.out.println("Thread current Name\t:"+Thread.currentThread().getName());
			System.out.println("Thread Name\t:"+th1.getName());
			System.out.println("Thread Group name\t:"+th1.getThreadGroup());
			System.out.println(th2);
			
		
			

			
			
	}

}
