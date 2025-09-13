<%@ page isELIgnored="false" import="java.util.*"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<h1 style="color: blue;text-align: center;">Result Page</h1>

<b>Result is:: ${resultMsg}</b><br>
<a href="./">Home <img alt="" src="images/1000003343.jpg" width="100" height="100"></a>

<hr>
<b>Model Attributes::${name},${age}</b>
<hr>
<b>Model Attributes::${nicknames},<%=Arrays.toString((String[])request.getAttribute("nicknames"))%>
	<br>${friends} <br>
	<br>${phones} <br> 
	<br>${iddetails} <br>
</b>
<br>
<b>Model Attribute::</b><br>
<b>Nicknames:</b><br>
<c:if test="${!empty nicknames}">
	  <c:forEach var="nn" items="${nicknames}">
		 ${nn}<br>
	  </c:forEach>
</c:if>
	<br>
	<c:if test="${!empty friends}">
	  <c:forEach var="frn" items="${friends}">
		 ${frn}<br>
	  </c:forEach>
	</c:if>
	<br>
	<c:if test="${!empty phones}">
	  <c:forEach var="ph" items="${phones}">
		 ${ph}<br>
	  </c:forEach>
	</c:if>
	<br>
	<c:if test="${!empty iddetails}">
	  <c:forEach var="id" items="${iddetails}">
		<br> ${id.key}= ${id.value}
	  </c:forEach>
	</c:if>
<br><br>
<c:if test="${!empty student}">
	Student Object data:${student }<br>
	Student Object data:${student.sno},${student.sname},${student.sadd},${student.avg}<br>
</c:if>
<hr>
<c:choose>
	<c:when test="${!empty studlist }">
		<table border="1" bgcolor="cyan">
			<tr> <th>sno</th> <th>sname</th> <th>sadd</th> <th>avg</th> </tr>
			<c:forEach var="stud" items="${studlist }">
				<tr>
					<td>${stud.sno }</td>
					<td>${stud.sname }</td>
					<td>${stud.sadd}</td>
					<td>${stud.avg }</td>
				</tr>
			</c:forEach>
		</table>
	</c:when>
	<c:otherwise>
		<b>No Records Found</b>
	</c:otherwise>
</c:choose>











	
	