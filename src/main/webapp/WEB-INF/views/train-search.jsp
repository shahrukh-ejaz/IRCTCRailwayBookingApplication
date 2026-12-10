<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Search Trains</title>
</head>
<body>

<h2>IRCTC - Search Trains</h2>

<form action="${pageContext.request.contextPath}/train/search"
      method="post">

    Passenger ID:
    <input type="number" name="passengerId" required>
    <br><br>

    Source:
    <input type="text" name="source" required>
    <br><br>

    Destination:
    <input type="text" name="destination" required>
    <br><br>

    <button type="submit">Search Trains</button>

</form>

</body>
</html>