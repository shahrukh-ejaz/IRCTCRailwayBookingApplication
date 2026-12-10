<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Ticket Booked</title>
</head>
<body>

<h2>Ticket Booked Successfully!</h2>

<p>PNR Number: <strong>${booking.pnrNumber}</strong></p>
<p>Passenger: ${booking.passenger.passengerName}</p>
<p>Train: ${booking.train.trainName}</p>
<p>Train Number: ${booking.train.trainNumber}</p>
<p>Journey Date: ${booking.journeyDate}</p>
<p>Seat Number: ${booking.seatNumber}</p>
<p>Status: ${booking.bookingStatus}</p>

<a href="${pageContext.request.contextPath}/booking/track">
    Track Booking
</a>

</body>
</html>