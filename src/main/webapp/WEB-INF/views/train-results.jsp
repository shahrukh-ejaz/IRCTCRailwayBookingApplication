<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Available Trains</title>
</head>
<body>

<h2>Available Trains</h2>

<c:if test="${empty trains}">
    <p>No trains found for this route.</p>
</c:if>

<c:forEach var="train" items="${trains}">

    <hr>

    <h3>${train.trainName}</h3>

    <p>Train Number: ${train.trainNumber}</p>
    <p>Source: ${train.source}</p>
    <p>Destination: ${train.destination}</p>
    <p>Total Seats: ${train.totalSeats}</p>

    <form action="${pageContext.request.contextPath}/booking/book"
          method="post">

        <input type="hidden" name="trainId"
               value="${train.trainId}"/>

        <label>Passenger ID:</label>
        <input type="number" name="passengerId" required/>
        <br><br>

        <label>Journey Date:</label>
        <input type="date" name="journeyDate" required/>
        <br><br>

        <button type="submit">Book Ticket</button>

    </form>

</c:forEach>

</body>
</html>