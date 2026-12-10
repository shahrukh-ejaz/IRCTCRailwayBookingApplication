<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Booking Details</title>
</head>
<body>

<h2>Railway Booking Details</h2>

<p>PNR: ${booking.pnrNumber}</p>
<p>Passenger: ${booking.passenger.passengerName}</p>
<p>Mobile: ${booking.passenger.mobileNumber}</p>
<p>Train: ${booking.train.trainName}</p>
<p>Train Number: ${booking.train.trainNumber}</p>
<p>Source: ${booking.train.source}</p>
<p>Destination: ${booking.train.destination}</p>
<p>Journey Date: ${booking.journeyDate}</p>
<p>Seat Number: ${booking.seatNumber}</p>
<p>Status: <strong>${booking.bookingStatus}</strong></p>

<c:if test="${booking.bookingStatus == 'CONFIRMED'}">
    <form action="${pageContext.request.contextPath}/booking/cancel"
          method="post">

        <input type="hidden" name="pnr"
               value="${booking.pnrNumber}"/>

        <button type="submit">Cancel Ticket</button>

    </form>
</c:if>

<a href="${pageContext.request.contextPath}/booking/track">
    Track Another PNR
</a>

</body>
</html>