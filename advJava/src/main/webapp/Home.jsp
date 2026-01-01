<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>Insert title here</title>
	<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
</head>
<body>
	<header class="header">
		<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
			<a class="navbar-brand" href="#">SCA 1.7</a>

			<button class="navbar-toggler" type="button" data-toggle="collapse"
				data-target="#navbarMenu">
				<span class="navbar-toggler-icon"></span>
			</button>

			<div class="collapse navbar-collapse" id="navbarMenu">
				<ul class="navbar-nav ml-auto">

					<li class="nav-item reg m-2"><a href="Home.jsp"
						class="btn btn-primary">HOME</a></li>
					<li class="nav-item reg m-2"><a href="Contact.jsp"
						class="btn btn-success">CONTACT</a></li>
					<li class="nav-item reg m-2"><a href="login.jsp"
						class="btn btn-success">Logout</a></li>
				</ul>
			</div>
		</nav>
	</header>
	<h3>Welcome to : <%=session.getAttribute("username") %></h3>
	
</body>
</html>