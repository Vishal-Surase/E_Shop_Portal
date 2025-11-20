package com.pack1;

import javax.servlet.ServletContextAttributeListener;
import javax.servlet.ServletRequestAttributeEvent;
import javax.servlet.ServletRequestEvent;
import javax.servlet.ServletRequestListener;
import javax.servlet.annotation.WebListener;

//@WebListener
public class RequestListner implements ServletRequestListener,ServletContextAttributeListener
{
	@Override
	public void requestInitialized(ServletRequestEvent sre)
	{
		System.out.println("Request Object created");
	}
	
	@Override
	public void requestDestroyed(ServletRequestEvent sre)
	{
		System.out.println("Request Object destroyed");
	}
	public void attributeAdded(ServletRequestAttributeEvent srae)
	{
		System.out.println("attributed added : "+srae.getName());
	}
	

	public void attributeRemoved(ServletRequestAttributeEvent srae)
	{
		System.out.println("Request Object removed");
	}
}
