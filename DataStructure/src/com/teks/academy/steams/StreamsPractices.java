package com.teks.academy.steams;

import java.util.*;
import java.util.stream.*;

public class StreamsPractices {

	public static void main(String[] args) {
		List < Product > productsList = new ArrayList < Product > ();
        // Adding Products
		
		Product p = new Product(1,"Dell",12);
        productsList.add(new Product(1,"Dell",12));
        productsList.add(new Product(2, "Dell Laptop", 12));
        productsList.add(new Product(3, "Lenevo Laptop", 56));
        productsList.add(new Product(4, "Sony Laptop", 45));
        productsList.add(new Product(5, "Apple Laptop", 34));
        
        //find third 95  price product
        
        productsList.stream()
        .map(e ->e.getPrice())
        .sorted(Comparator.reverseOrder()).skip(94).findFirst();
        
        
//find third   price product
        
     Optional<Integer> thirdProduct =   productsList.stream()
        .map(e ->e.getPrice())
        .sorted(Comparator.reverseOrder()).skip(2).findFirst();
     if(thirdProduct.isPresent()) {
    	 int num = thirdProduct.get();
    	// System.out.println("num "+num);
     }
     
     
   //1)Find the sum of all element in a list using strams
 	List<Integer> nums = Arrays.asList(1,2,3,4,5,15);
 	int[] numss = {1,2,3};
 	int sum = nums.stream().mapToInt(Integer::intValue).sum();
 	System.out.println("Sum of All "+sum);
 	
 	
 	//find the maximum element using streams
    Optional<Integer> maxOption =	nums.stream().sorted(Comparator.reverseOrder()).distinct().findFirst();
    
    if(maxOption.isPresent()) {
 	   int max = maxOption.get();
 	   System.out.println("max "+max);
    }
	
	//find the minimum element using streams 
   Optional<Integer> minOption =	nums.stream().sorted(Comparator.naturalOrder()).distinct().findFirst();
   
   if(minOption.isPresent()) {
	   int min = minOption.get();
	   System.out.println("min "+min);
   }
  
 //write a streams to find words starts with specific letter
	List<String> fruits = Arrays.asList("Cherry","Coconut","berry");
	long count = fruits.stream().filter(fruit -> fruit.startsWith("C")).count();
	 System.out.println("count  "+count);
	 
	 
	 
	//convert List of String to Upper case
 	fruits.stream().map(String::toUpperCase).forEach(System.out::println);
 	fruits.stream().map(str -> str.toUpperCase()).forEach(System.out::println);
 	
 	//Given a list of Integer write a program to filter out even numbers using streams
 	long evenCount = nums.stream().filter(num -> num % 2 == 0).count();
 	System.out.println("evenCount  "+evenCount);
 	
 	
 	//write a program to find the average of a list of floating point number
	List<Double> floatNumber = Arrays.asList(1.1,1.2,1.3,1.4);
	floatNumber.stream().mapToDouble(Double::doubleValue).average().getAsDouble();
	
	//given a list of string write a program to concatinate all the strings
   String concatinateList = 	fruits.stream().collect(Collectors.joining(","));
   
   System.out.println("concatinateList "+concatinateList);
   
   
   
 //Level 2
	//1)Given a sentence find and print the frequency of each word
	String sentence ="Java is a programming language. java is versatile";
	String[] str = sentence.split(" ");
	List<String> strList = Arrays.asList(str);
	Map<String,Long> wordMap =  strList.stream()
			.collect(Collectors.groupingBy(ele->ele.toLowerCase(),Collectors.counting()));
	
	System.out.println("frequency "+wordMap);
	
	
	
	//2)Given a list of Integer find out all the number starting with 1
	List<Integer> number = Arrays.asList(12,13,18,21,90,11);
  List<Integer> numWithOne = number.stream()
		  .filter(n -> String.valueOf(n).startsWith("1")).collect(Collectors.toList());
  System.out.println("numWithOne "+numWithOne);
  
  //Given a list of names group them by their first letter and then count the number of name in each group
  String[] names = {"Alice","Bob","Charlie","Amy","Bill","Anna"};
  Map<Character,Long> namesMap =  Arrays.stream(names)
		  .collect(Collectors.groupingBy(s -> s.charAt(0),Collectors.counting()));
  System.out.println("namesMap "+namesMap);
  
  
//3)Find and print dupllicate numbers in an array if it contain multiple duplicate
  int[] arr12 = {2,4,2,3,1,78,3,3,1};
  List<Integer> list = Arrays.asList(2,4,2,3,1,78,3,3,1);
  list.stream()
.collect(Collectors.groupingBy(e->e,Collectors.counting()))
  .entrySet().stream()
  .filter(entry -> entry.getValue() > 1)
  .forEach(System.out::println);
  
  
//Given a List of words filter and print the palindromes
  List<String> strings = new ArrayList(); //List.of("level","hello","radar","world","deed");
  strings.add("level");
  strings.add("hello");
  strings.add("radar");
  strings.add("world");
  strings.add("deed");
 List<String> palindrome = strings.stream()
  .filter(str1 -> str1.equals(new StringBuilder(str1).reverse().toString()))
  .collect(Collectors.toList());
 System.out.println("PalindromeList "+palindrome);
 
//Given a list of string sort them according to increasing order of their length
List<String> fruites = new ArrayList<>();
fruites.add("Mango");
fruites.add("Apple");
fruites.add("Banna");
fruites.add("Kiwi");
fruites.stream().sorted(Comparator.comparingInt(e->e.length())).forEach(System.out::println); 


//print the words in reverse direction
String input = "java code";
String output = "";
String[] words = input.split(" ");

for(String word :words) {
	   String revWord ="";
	   
	   for(int i = word.length()-1;i>=0;i--) {
		   revWord = revWord + word.charAt(i);
		   
	   }
	   output = output + revWord+ " ";
}


 
	
	

	}

}
