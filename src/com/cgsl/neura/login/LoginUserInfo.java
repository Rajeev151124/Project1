package com.cgsl.neura.login;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

public class LoginUserInfo {

	/**
	 * @param args
	 */
	/**
	 * @param request
	 * @return
	 */
	public static String getUserInfo(HttpServletRequest request) throws ServletException {
		String userName 				= 	"";
		HttpSession session				=	request.getSession(false);  
		if(session != null && session.getAttribute("LoginUser") != null) {
			userName					=	(String)session.getAttribute("LoginUser");
		}
		return userName;
	}

}
