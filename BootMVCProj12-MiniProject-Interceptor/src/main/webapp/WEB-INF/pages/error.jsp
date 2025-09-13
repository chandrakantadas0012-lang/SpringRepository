<%@ page isELIgnored="false"%>

<h1 style="color:red;align-content: center">error.jsp(Global Error Page)</h1>

<h1 style="color:red;align-content: center">The Error Details are</h1>

<table border="1" align="center">
  <tr>
    <th>Message</th>
    <th>${message}</th>
  </tr>
  
  <tr>
    <th>Status</th>
    <th>${status}</th>
  </tr>
  
  <tr>
    <th>Path</th>
    <th>${path}</th>
  </tr>
  
  <tr>
    <th>TimeStamp</th>
    <th>${timestamp}</th>
  </tr>
  
  <tr>
    <th>Trace</th>
    <th>${trace}</th>
  </tr>
  
</table>