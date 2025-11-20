package com.pack1;

import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionAttributeListener;
import javax.servlet.http.HttpSessionBindingEvent;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

@WebListener
public class SessionListner implements HttpSessionListener,HttpSessionAttributeListener
{
	@Override
	public void sessionCreated(HttpSessionEvent hse)
	{
		System.out.println("Session Object Created");
	}
	
	@Override
	public void sessionDestroyed(HttpSessionEvent hse)
	{
		System.out.println("Session Object Destroyed");
	}
	
	@Override
	public void attributeAdded(HttpSessionBindingEvent hse)
	{
		System.out.println("Attribute added to the session : "+hse.getName());
	}
	
	@Override
	public void attributeRemoved(HttpSessionBindingEvent hse)
	{
		System.out.println("Attribute removed from the session : ");
	}
}
