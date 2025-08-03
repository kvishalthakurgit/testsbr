package com.example.restdemo;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.WeakHashMap;
import java.util.random.RandomGenerator;

sealed class Vehicle permits Car, Bike{}

final class Car extends Vehicle{
	public int i=0;
}

final class Bike extends Vehicle{}

//final class Cycle extends Vehicle{}

////////////////////////////////////////////////////////////////////////////////////

enum DayOfWeek{
	MONDAY,TUESDAY,WEDNESDAY,THURSDAY,FRIDAY,SATURDAY,SUNDAY
}

public class JDK17Test {
	public static void main(String[] args) {
		instanseOfTest();
		switchTest();
		randomNumberTest();
		double floatingPointSemantics = floatingPointSemantics(3388888.4766565655, 55455.46546546456);
		System.out.println("old floatingPointSemantics: "+floatingPointSemantics);
		
		java11Test();
		
		weakHashMapTest();
	}

	private static void weakHashMapTest() {
		Map<Object, Integer> wmp = new WeakHashMap<>();
		Object key1 = new Object();
        Object key2 = new Object();
		wmp.put(key1, 100);
		wmp.put(key2, 200);
		key1 = null;
		System.out.println("wmp size "+wmp.size());
		 System.gc();
		 try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
		 System.out.println("wmp size "+wmp.size());
		 
		 Map<Object, Integer> mp = new HashMap<>();
			Object key3 = new Object();
	        Object key4 = new Object();
			mp.put(key3, 100);
			mp.put(key4, 200);
			key3 = null;
			System.out.println("mp size "+mp.size());
			 System.gc();
			 try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
			 System.out.println("mp size "+mp.size());
		
	}

	//java JDK17Test.java
	private static void java11Test() {
		System.out.println("".isEmpty());
		System.out.println("".isBlank());          
		System.out.println("   ".isBlank()); 
		System.out.println("   ".isEmpty());
		System.out.println("  abc  ".isBlank());
		
		String text = "Java\nPython\nC++";
		text.lines().forEach(x->System.out.print(" "+x));
		
		System.out.println("  Hello  ".stripLeading()+"test");
		System.out.println("  Hello  ".stripTrailing()+"test");
		System.out.println("ha".repeat(3));
	}

	//Always strict
	private static double floatingPointSemantics(double a, double b) {
		return a * b + 1.5;
	}

	private static void randomNumberTest() {
		
		//old
		Random ran = new Random();
		int nextInt = ran.nextInt(10);
		System.out.println("Random no: "+nextInt);
		
		//new thread-safe, stream support, most prefer num by given algo type
		RandomGenerator rng = RandomGenerator.of("L64X128MixRandom");
		int nextInt2 = rng.nextInt(10);
		System.out.println("17 Random no: "+nextInt2);
		
		rng.ints(5,0,100).forEach(x-> System.out.print(x+" "));
	}

	private static void switchTest() {
		
		DayOfWeek day = DayOfWeek.FRIDAY;
		//Scanner scn = new Scanner(System.in);
		//String day = scn.nextLine();
		String result;
		
		//Old
		switch(day) {
		case MONDAY:
		case FRIDAY:
			result = "working";
			break;
		case SATURDAY:
		case SUNDAY:
			result = "Holiday";
			break;
		default:
			result = "Unknown";
		}
		System.out.println("Today is :"+result);
		
		//New, support expression not just statement
		String res = switch(day) {
		case MONDAY, TUESDAY -> "working";
		case FRIDAY-> {
			System.out.println("getting Friday data");
			yield "working day";
		}
		case SATURDAY, SUNDAY -> "holiday";
		default -> throw new IllegalArgumentException("Unexpected value: " + day);
		};
		System.out.println("17 Today is :"+res);
	}

	private static void instanseOfTest() {
		Object obj = "vishalthakur";
		//Old
		if(obj instanceof String) {
			String s2 = (String) obj;
		}
		
		//New
		if(obj instanceof String s1) {
			String s2 = s1;
		}
	}
}
