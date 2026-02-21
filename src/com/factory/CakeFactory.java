package com.factory;

public class CakeFactory {
	public static Cake getCake(String type)
	{
		if(type==null)
		{
			return null;
		}
		if(type.equalsIgnoreCase("chocolate"))
		{
			return new ChocolateCake();
		}
		else if(type.equalsIgnoreCase("vanilla")) {
			return new VanillaCake();
		}
		return null;
	}

}
