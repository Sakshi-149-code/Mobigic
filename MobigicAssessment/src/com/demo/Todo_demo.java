package com.demo;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Todo_demo 
{
   static public Map<String,Double> converter(List<List<Student_demo>> student)
   {     
	     
	     if(student.size()<5 || student.size()>10)
	     {
	    	 throw new IllegalArgumentException("List<List<Student>> size must be between 5 and 10.");
	     }
	     
         Set<Integer> set=new HashSet<>();
                  
	     return student.stream().flatMap(List::stream)
	    		 .map(obj->(Student_demo)obj).peek(s->{
	    			 if(!set.add(s.getIdentifier()))
	    			 {
	    				 throw new RuntimeException(new StudentExistsException("Duplicate Student found with id:"+s.getIdentifier()));
	    			 }
	    		 })
	         .collect(Collectors.toMap(Student_demo::getName, Student_demo::getPercentage));
	   
   }
}
