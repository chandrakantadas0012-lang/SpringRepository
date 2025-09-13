<%@page isELIgnored="false"  %>


<h1 style="color:red;text-align: center;">Report Page(show_report.jsp)</h1>

<br>
<b>Model Attributes are::<%=request.getAttribute("sysDate") %>,<%=request.getAttribute("age")%></b><br>
<b>Model Attributes are:: ${requestScope.sysDate}, ${requestScope.age}></b><br>
<b>Model Attributes are:: ${sysDate}, ${age}></b><br>
<b>Additional Request Param Values:: ${param.sno}, ${param.sname}><br>