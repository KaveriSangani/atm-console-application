package com.collectionframework2;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;


public class MapDemo3 {

	public static void main(String[] args) {
		Map<String,String> states=new HashMap<>();

		    states.put("AP", "Andhra Pradesh");
	        states.put("TS", "Telangana");
	        states.put("TN", "Tamil Nadu");
	        states.put("KA", "Karnataka");
	        states.put("KL", "Kerala");
	        states.put("DL", "Delhi");
	        states.put("UP", "Uttar Pradesh");
	        states.put("PB", "Punjab");
	        states.put("HR", "Haryana");
	        states.put("JK", "Jammu and Kashmir");
	        
	        System.out.println(states);
	        
	        System.out.println(states.containsKey("DL"));
	        System.out.println(states.containsValue("Kerala"));
	        System.out.println(states.get("TN"));
	        System.out.println(states.keySet());
	        System.out.println(states.values());
	        
	        
	        Set<Entry<String,String>> entries=states.entrySet();
//	        Set<Map.Entry<String, String>> ent=states.entrySet();
	        System.out.println(entries);
	        
	        for(Entry<String,String> entry:entries) {
	        	System.out.println(entry.getKey()+" --> "+entry.getValue());
	        }
	        
	      
	        

	}

}
