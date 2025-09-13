<%@page isELIgnored="false"  %>


<h1 style="color:green;text-align: center;">Welcome Spring Boot MVC(home.jsp)</h1>

<br>
<b>Model Attributes are::<%=request.getAttribute("sysDate") %>,<%=request.getAttribute("age")%></b><br>
<b>Model Attributes are:: ${requestScope.sysDate}, ${requestScope.age}></b><br>
<b>Model Attributes are:: ${sysDate}, ${age}></b><br>