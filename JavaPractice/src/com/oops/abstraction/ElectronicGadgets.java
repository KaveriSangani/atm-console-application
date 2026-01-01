package com.oops.abstraction;

public interface ElectronicGadgets {
	//abstract methods (must be implemented by classes) 
	void powerOn();
	void poweroff();
	void charge();
	void showSpecifications();
	void connectToNetwork();
	void updateSoftware();
	void reset();
	void batteryStatus();
	
	//default methods (can have body)
	default void warrantyInfo() {
		System.out.println("The standard warrenty : 1 year from the date of purchase...");
	}
	default void deviceHealthCheck() {
		  System.out.println("Running device health diagnostics...");
	      logDeviceActivity(); // calling private method
	      System.out.println("All systems are functioning properly!");
	}
	default void voiceAssistantSupport() {
		System.out.println("This device supports Google Assistant and Alexa integration.");
	}
	
	//static methods (belongs to interface itself)
	static void companyPolicy() {
		System.out.println("Supported brands : Samsung, Apple, sony, LG, Dell, Hp, OnePlus, Realme");
		logSystemAccess(); // calling private static method
	}
	static void showAvailableBrands() {
		 System.out.println("Available brands for purchase: Samsung, OnePlus, Realme, Dell.");
	}
	static void serviceCenterLocations() {
		 System.out.println("Service centers available in: Hyderabad, Bengaluru, Chennai, Mumbai.");
	}
	
	//private methods (used inside default/static methods only)
	private void logDeviceActivity() {
		System.out.println("[LOG] Device health check activity recorded.");
	}
	private static void logSystemAccess() {
		 System.out.println("[LOG] Company policy accessed by system admin.");
	}
	
	
	
}
