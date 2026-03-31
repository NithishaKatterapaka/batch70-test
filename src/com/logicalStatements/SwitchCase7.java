package com.logicalStatements;

import java.util.Scanner;

public class SwitchCase7 {

	public static void main(String[] args) {
		System.out.println("Welcome to V cube Market");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Category  :");
		String cate = sc.next();
		switch (cate) {
		case "veg": {

			System.out.println("Enter a item for Vegitable  :");
			String item = sc.next();
			switch (item) {
			case "tmt" -> System.out.println("Tomato & the price is 30 per kg");
			case "ptt" -> System.out.println("Potato & the price is 40 per kg");
			case "dms" -> System.out.println("Dramstics  & the price is 80 per kg");
			case "car" -> System.out.println("Carrot - 50 per kg");
			case "oni" -> System.out.println("Onion - 35 per kg");
			case "brn" -> System.out.println("Brinjal - 45 per kg");
			case "cab" -> System.out.println("Cabbage - 25 per kg");
			case "pea" -> System.out.println("Peas - 60 per kg");
			case "bee" -> System.out.println("Beetroot - 40 per kg");
			case "gar" -> System.out.println("Garlic - 120 per kg");
			}

		}

		case "fru": {

			System.out.println("Enter a item for Fruit  :");
			String item = sc.next();
			switch (item) {
			case "mng" -> System.out.println("Mango & the price is 300 per kg");
			case "orng" -> System.out.println("Orange & the price is 100 per kg");
			case "bna" -> System.out.println("Banana & the price is 50 per kg");
			case "apl" -> System.out.println("Apple - 120 per kg");
			case "grp" -> System.out.println("Grapes - 90 per kg");
			case "pap" -> System.out.println("Papaya - 60 per kg");
			case "pin" -> System.out.println("Pineapple - 70 each");
			case "wtm" -> System.out.println("Watermelon - 40 per kg");
			case "str" -> System.out.println("Strawberry - 150 per box");
			default->
				System.out.println("item is not availabe");
			}
		}
		
		}

	}
}
