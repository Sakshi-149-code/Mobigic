package com.demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class Assessment
{
   public static void main(String[] args) throws StudentExistsException
   {
	   Student_demo s1=new Student_demo(1,"Sakshi",89.7,"9843746235","sakshi2gmail.com",22);
	  Student_demo s2=new Student_demo(2,"Rutuja",70.3,"9843673278","rutu13gmail.com",20);
	  Student_demo s3=new Student_demo(3,"Sanika",77,"9410843235","sanika90gmail.com",23);
	  Student_demo s4=new Student_demo(4,"Priya",90.1,"9842465487","priya43gmail.com",24);
	  Student_demo s5=new Student_demo(5,"Tejal",81.6,"9843532625","tej67gmail.com",22);
	  Student_demo s6=new Student_demo(5,"Kajal",50.34,"9643634365","kajal46gmail.com",21);
	  
	  List<List<Student_demo>> student2DList=new ArrayList<>();
	  student2DList.add(Arrays.asList(s1,s2));
	  student2DList.add(Arrays.asList(s3));
	  student2DList.add(Arrays.asList(s4));
	  student2DList.add(Arrays.asList(s5));
	  student2DList.add(Arrays.asList(s6));
	  
	  Map<String,Double> map=Todo_demo.converter(student2DList);
	  System.out.println("Converted map:"+map);
//	  map.forEach((name,percent)->System.out.println("Student Name:"+name+"  "+"Student Percentage:"+percent));
	  
   }
}

