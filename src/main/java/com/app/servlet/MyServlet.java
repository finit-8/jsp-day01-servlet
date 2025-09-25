package com.app.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
														// contextpath(최상위경로): survlet		(java의 최상위경로는 src/main/java)
//@WebServlet("/home")									// 상대경로 /home경로가 일어났을 때 서블릿 실행해주는 어노테이션인데, 모든 파일마다 만들고, 수정하기 빡세니까 web.xml을 불러다 쓰고 web.xml만 수정하면 됨.
public class MyServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8"); 			 	   // 한글 안깨지게 하는 코드
		response.setContentType("text/html; charset=utf-8;");  // 한글 안깨지게 하는 코드
		
		// 로그인
		PrintWriter out = response.getWriter();
//		String name = request.getParameter("memberName");	   // intro.jsp에서 사용자가 입력, 요청한 쿼리스트링(파람, 매개변수, 인자인수)을 가져옴
//		out.print("Hello," + name + " World");
//		out.close();
		
		
		
		
		// 만나이 계산
//		String age = request.getParameter(Integer.parseInt("memberAge"));		parseInt메서드는 int반환하는데 그걸 String에 반환하는 getParameter에 담아서 타입 오류
		
		
		String memberName = null, age = null;
		int memberAge = 0, realMemberAge = 0;
		
		memberName = request.getParameter("memberName");
		age = request.getParameter("memberAge");
		memberAge = Integer.parseInt(age);
		realMemberAge = memberAge - 1;
		
		out.print(memberName + "님 의 만나이는 " + realMemberAge + "입니다.");
		out.close();
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);							// doPost가 들어와도 doGet이 실행되게 만듬.
	}

}
