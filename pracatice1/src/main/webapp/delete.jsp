<%@page import="pracatice1.studentduo"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<jsp:useBean id="u" class="pracatice1.pojo"></jsp:useBean>
<jsp:setProperty property="*" name="u"></jsp:setProperty>

<%
int d=studentduo.deletedata(u);
%>