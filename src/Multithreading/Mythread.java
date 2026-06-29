package Multithreading;

public class Mythread extends Thread{
	@Override
	public void run() {
		for(int i = 1; i <= 1000; i++) {
			CountingMachine.update();
		}
	}
}
