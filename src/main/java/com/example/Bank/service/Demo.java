package com.example.Bank.service;


class students{
	int id;
	String name;
	
	students(int id,String name){
		this.id=id;
		this.name=name;
	}
}

public class Demo {
	
	public static void main(String[] args) {
		
		students sc = new students(1,"barani");
        System.out.println(sc.id);
        System.out.println(sc.name);
		

	}

}
