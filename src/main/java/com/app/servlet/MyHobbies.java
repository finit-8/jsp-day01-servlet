package com.app.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class MyHobbies extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("응답 들어옴");			// 응답 확인용
		
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=utf-8;");
	
		PrintWriter out = response.getWriter();
		String hobby = request.getParameter("HobbyText");
		out.print(hobby);
		
		String[] checkedHobbies = request.getParameterValues("HobbyCheckBox");
		
		for(int i = 0; i < checkedHobbies.length; i++) {
			if(checkedHobbies[i] == null) {
				checkedHobbies[i] = "";
			}
			out.print(checkedHobbies[i]);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
