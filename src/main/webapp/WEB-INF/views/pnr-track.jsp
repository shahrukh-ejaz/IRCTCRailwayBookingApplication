<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>PNR Status</title>
</head>
<body>

<h2>Check PNR Status</h2>

<form action="${pageContext.request.contextPath}/booking/track"
      method="post">

    Enter PNR Number:
    <input type="text" name="pnr" required/>

    <button type="submit">Check Status</button>

</form>

</body>
</html>