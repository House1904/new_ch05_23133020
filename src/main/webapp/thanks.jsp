<%@ page contentType="text/html; charset=UTF-8" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8">
  <title>Murach's Java Servlets and JSP</title>
  <link rel="stylesheet" href="styles/survey.css" type="text/css"/>
</head>
<body>
  	<div class="form-card">
		<h1>Survey Form</h1>
		<p class="lead">Here is the information that you entered:</p>
		
		<div class="form-grid">
			<label>First Name:</label>
			<span>${user.firstName}</span>
			
			<label>Last Name:</label>
			<span>${user.lastName}</span>
			
			<label>Email:</label>
			<span>${user.email}</span>
			
			<label>Gender:</label>
			<span>${user.gender}</span>
			
			<label>Date of Birth:</label>
			<span>${user.dateOfBirth}</span>
			
			<label>Heard From:</label>
			<span>${user.heardFrom}</span>
			
			<label>Wants Updates:</label>
			<span>${user.wantsUpdatesText}</span>  
		<!-- 	Sử dụng helper method đã được định nghĩa ở class Users -->
			
			<label>Email OK:</label>
			<span>${user.emailOKText}</span>
		<!-- 	Sử dụng helper method đã được định nghĩa ở class Users -->
		
			<label>Comments:</label>
			<span>${user.comments}</span>
			
			<label>Preferred Contact Via:</label>
			<span>${user.contactVia}</span>
		</div>
		
		<div class="actions">
			<form action="${pageContext.request.contextPath}/survey" method="get">
		        <input type="hidden" name="action" value="join">
		        <input type="submit" value="Return Initial Survey">
		    </form>
	    </div>
	</div>
</body>
</html>