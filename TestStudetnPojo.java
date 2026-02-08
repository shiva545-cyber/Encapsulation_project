package com.tka.jan1;

public class TestStudetnPojo {

	public static void main(String[] args) {
		
		Student s = new Student(125,"jay",88);
		System.out.println("----------------");
		System.out.println("Rollnum"+" "+s.getroll());
		System.out.println("Name"+" "+s.getname());
		System.out.println("Marks"+" "+s.getmarks());

	}

}
