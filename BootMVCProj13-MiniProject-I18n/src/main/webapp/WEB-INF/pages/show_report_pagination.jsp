<%@ page isELIgnored="false"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<h1 style="color:red;text-align:center">Report Page by Pagination page no::${pageData.getNumber()+1}/${pageData.getTotalPages()}</h1>

<c:choose>
 <c:when test="${!empty pageData }">
  <table border="1" bgcolor="cyan" align="center">
    <tr bgcolor="white">
      <th>aid</th>
      <th>aname</th>
      <th>addrs</th>
      <th>category</th>
      <th>fee</th>
      <th>Operations</th>
    </tr>
    <c:forEach var="vo" items="${pageData.getContent()}">
      <tr>
        <td>${vo.aid}</td>
        <td>${vo.aname}</td>
        <td>${vo.addrs}</td>
        <td>${vo.category}</td>
        <td>${vo.fee}</td>
        <td>
          <a href="edit?no=${vo.aid}"><img src="images/Edit.png" width="30" height="30"></a>&nbsp;&nbsp;&nbsp;&nbsp;
          <a href="remove?no=${vo.aid}" onclick="return confirm('Do u Want to Delete ?')"><img src="images/Delete.png" width="30" height="30"></a>
        </td>
      </tr>
    </c:forEach>
  </table>
  <center>
  
  	<c:if test="${!pageData.isFirst()}">
      <a href="page_report?page=0">First</a>
    </c:if>
    &nbsp;&nbsp;&nbsp;&nbsp;
    <c:if test="${!pageData.isFirst()}">
      <a href="page_report?page=${pageData.getNumber()-1}">Previous</a>
    </c:if>
    &nbsp;&nbsp;&nbsp;&nbsp;
    <c:forEach var="i" begin="0" end="${pageData.getTotalPages()-1}">
      [<a href="page_report?page=${i}">${i+1}</a>]&nbsp;&nbsp;&nbsp;&nbsp;
    </c:forEach>
    
    <c:if test="${!pageData.isLast()}">
      <a href="page_report?page=${pageData.getNumber()+1}">Next</a>
    </c:if>
    &nbsp;&nbsp;&nbsp;&nbsp; 
    <c:if test="${!pageData.isLast()}">
      <a href="page_report?page=${pageData.getTotalPages()-1}">Last</a>
    </c:if>
    
  </center>
 </c:when>
 <c:otherwise>
   <h1 style="color:red;text-align:center">Records Not found</h1>
 </c:otherwise>
</c:choose>
<br><h1 style="color:green;text-align:center;text-decoration:blink">${resultMsg}</h1>


<br><br>
<h1 style="text-align:center"><a href="register"><img src="images/Add.png"></a></h1>

<br><br>

<h1 style="text-align:center"><a href="./"><img src="images/Home.png"></a></h1>
<br>
<center>
  <a href="?lang=es_ES">Spanish</a>&nbsp;&nbsp;&nbsp;
  <a href="?lang=hi_IN">Hindi</a>&nbsp;&nbsp;&nbsp;
  <a href="?lang=ko_KR">Korian</a>&nbsp;&nbsp;&nbsp;
  <a href="?lang=en_US">English</a>&nbsp;&nbsp;&nbsp;
</center>
