package com.cgsl.neura.login;

import java.util.HashMap;

import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

//added by ramu and mahes 
public class MySessionManager {

	private HashMap<String, HttpSession> hashMap;
	private static MySessionManager instance;
	Logger log = Logger.getLogger(MySessionManager.class);

	private MySessionManager() {
		hashMap = new HashMap<String, HttpSession>();
	}

	public static MySessionManager getInstance() {
		if (instance == null) {
			instance = new MySessionManager();
		}
		return instance;
	}

	public boolean isExist(String userName) {
		if (hashMap.containsKey(userName)) {
			return true;
		}
		return false;
	}
	
	//added newly
	
	public boolean isExistSession(HttpSession session) {
		if (hashMap.containsValue(session)) {
			return true;
		}
		return false;
	}


	public void addUser(String userName, HttpSession session) {
		hashMap.put(userName, session);
	}

	public HttpSession getSession(String userName) {
		return (HttpSession) hashMap.get(userName);
	}

	public boolean removeSession(String userName) {
		if (!hashMap.containsKey(userName)) {
			return false;
		}
		hashMap.remove(userName);
		
		return true;
	}
	/*
	 * public boolean addSession(HttpSession session) { if
	 * (hashMap.containsKey(session.getAttribute("userName"))) { return false; }
	 * hashMap.put(session.getAttribute("userName").toString(), session); return
	 * true; }
	 */
}
