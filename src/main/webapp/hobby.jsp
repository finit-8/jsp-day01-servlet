<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="/servlet/my-hobby" method="get">		<!-- hobby 말고는 안됨. web.xml에  servlet파일 실행하는 변수이름을 hobby로 해서 그럼. -->
	<input type="text" name='HobbyText' placeholder="취미를 입력하세요">
	
 	<input type="checkbox" name='HobbyCheckBox' value="비보잉"> 비보잉
 	<input type="checkbox" name='HobbyCheckBox' value="잠자기"> 잠자기
 	<input type="checkbox" name='HobbyCheckBox' value="강아지랑 놀기"> 강아지랑 놀기
 	<input type="checkbox" name='HobbyCheckBox' value="와이프랑 놀기"> 와이프랑 놀기
 	<button>제출</button>
</form>


</body>
</html>