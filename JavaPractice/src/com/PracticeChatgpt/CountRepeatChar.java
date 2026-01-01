package com.PracticeChatgpt;
import java.util.Scanner;
import java.util.HashMap;
public class CountRepeatChar {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String: ");
		String input=sc.nextLine().toLowerCase();
		HashMap<Character, Integer> map=new HashMap<>();
		for(char ch: input.toCharArray()) {
			if(ch!=' ') {
				if(map.containsKey(ch)) {
					map.put(ch, map.get(ch)+1);
				}
				else {
					map.put(ch, 1);
				}
			}
		}
		for(char key:map.keySet()) {
			System.out.print(key+" : "+map.get(key)+", ");
		}
		sc.close();
	}

}
