package Multithreading;

public class Main {
	public static void main(String[] args) throws InterruptedException {
			Mythread t = new Mythread();
			t.start();
			
			for(int i=1;i<=1000;i++) {
				CountingMachine.update();
			}
			t.join();
			System.out.println(CountingMachine.count);
	}
	}