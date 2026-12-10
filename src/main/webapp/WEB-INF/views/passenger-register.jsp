<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<html>
<head>
    <title>IRCTC Passenger Registration</title>
</head>
<body>

<h2>IRCTC - Passenger Registration</h2>

<p style="color:red;">${errorMessage}</p>

<form:form action="${pageContext.request.contextPath}/passenger/register"
           method="post" modelAttribute="passenger">

    Passenger Name:
    <form:input path="passengerName"/>
    <form:errors path="passengerName" cssStyle="color:red"/>
    <br><br>

    Mobile Number:
    <form:input path="mobileNumber"/>
    <form:errors path="mobileNumber" cssStyle="color:red"/>
    <br><br>

    Email:
    <form:input path="email"/>
    <form:errors path="email" cssStyle="color:red"/>
    <br><br>

    <button type="submit">Register</button>

</form:form>

</body>
</html>