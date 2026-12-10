<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>IRCTC Error</title>
</head>
<body>

<h2>Something Went Wrong!</h2>

<p style="color:red;">${errorMessage}</p>

<a href="${pageContext.request.contextPath}/passenger/register">
    Go to Home
</a>

</body>
</html>