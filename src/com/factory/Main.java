package com.factory;

public class Main
{
	public static void main(String[] args)
	{
		Cake cake1 = CakeFactory.getCake("chocolate");
		cake1.prepare();
		
		Cake cake2 = CakeFactory.getCake("vanilla");
		cake2.prepare();
	}

}
