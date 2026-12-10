<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Registration Successful</title>
</head>
<body>

<h2>Passenger Registered Successfully!</h2>

<p>Passenger ID: ${passenger.passengerId}</p>
<p>Name: ${passenger.passengerName}</p>
<p>Mobile: ${passenger.mobileNumber}</p>

<a href="${pageContext.request.contextPath}/train/search?passengerId=${passenger.passengerId}">
    Search Trains
</a>

</body>
</html>