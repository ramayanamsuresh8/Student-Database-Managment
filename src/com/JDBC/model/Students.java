package com.JDBC.model;

public class Students {
     private int reg_no;
     private String sname;
     private int marks;
     
	 public int getReg_no() {
		 return reg_no;
	 }
	 public void setReg_no(int reg_no) {
		 this.reg_no = reg_no;
	 }
	 public String getSname() {
		 return sname;
	 }
	 public void setSname(String sname) {
		 this.sname = sname;
	 }
	 public int getMarks() {
		 return marks;
	 }
	 public void setMarks(int marks) {
		 this.marks = marks;
	 }
     
     public Students(int reg,String sn,int mark) {
    	 this.reg_no=reg;
    	 this.sname=sn;
    	 this.marks=mark;
     }
}
