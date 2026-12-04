package com.learn.me;

public class Hanoi_1 {
	public void move(int n, char from, char aux, char to) {
		if (n == 1) {
			System.out.println("move 1 from " + from + " to " + to);
			return;
		}
		move(n - 1, from, to, aux);
		System.out.println("move " + n + " from " + from + " to " + to);
		move(n - 1, aux, from, to);

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		Hanoi_1 h = new Hanoi_1();
		h.move(n, 'A', 'B', 'C');
	}

}
