package com.tka.jan1;

public class Student {
	
   private int roll;
   private String name;
   private int marks;
   
   public Student(int r, String n, int m){
       roll = r;
       name = n;
       marks = m;
   
}
     public int getroll() {
    	 return roll;
    	 
     }
   public void setroll(int newroll) {
	   roll = newroll;
	   
   }
     public String getname() {
    	 return name;
     }
   public void setname(String newname) {
    	 name = newname;
     }
    
  
 public int getmarks() {
	 return marks;
	 
 }
   public void  setmarks(int newmarks) {
	   marks = newmarks;
	   
   }
}