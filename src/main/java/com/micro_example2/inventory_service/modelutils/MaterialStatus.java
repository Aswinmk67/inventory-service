package com.micro_example2.inventory_service.modelutils;

public enum MaterialStatus {
	OK,		//0
	NOK,	//1
	HOLD;	//2
	
	public static MaterialStatus fromString(String value) {
        if (value == null) {
            return null;
        }
        try {
            return MaterialStatus.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
