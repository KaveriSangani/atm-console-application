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

					<li class="nav-item reg m-2"><a href="index.jsp"
						class="btn btn-primary">REGISTRATION</a></li>
					<li class="nav-item reg m-2"><a href="login.jsp"
						class="btn btn-success">LOGIN</a></li>
				</ul>
			</div>
		</nav>
	</header>

	<div class="container-fluid m-2">
		<div class="row">
			<div class="col-md-12"></div>
		</div>
	</div>

	<div class="container-fluid">
		<div class="row">
			<div class="col-md-3"></div>
			<div class="col-md-6 jumbotron">
				<form name="registration" method="post" action="StudentController"
					class="form-group">

					<div class="row m-2">
						<div class="col-md-6">
							<input type="text" class="form-control" name="firstname"
								id="firstname" placeholder="FIRST NAME">
						</div>
						<div class="col-md-6">
							<input type="text" class="form-control" name="lastname"
								id="lastname" placeholder="LAST NAME">
						</div>
					</div>

					<div class="row m-2">
						<div class="col-md-6">
							<input type="text" class="form-control" name="username"
								id="username" placeholder="USER NAME">
						</div>
						<div class="col-md-6"></div>
					</div>

					<div class="row m-2">
						<div class="col-md-6">
							<input type="password" class="form-control" name="password"
								id="password" placeholder="PASSWORD">
						</div>
						<div class="col-md-6">
							<input type="password" class="form-control" name="re-password"
								id="re-password" placeholder="RE-ENTER PASSWORD">
						</div>
					</div>

					<div class="row m-2">
						<div class="col-md-6">
							<button type="submit" class="btn btn-success">SUBMIT</button>
						</div>
						<div class="col-md-6"></div>
					</div>

				</form>
			</div>
			<div class="col-md-3"></div>
		</div>
	</div>
	<script
		src="https://cdn.jsdelivr.net/npm/jquery@3.7.1/dist/jquery.slim.min.js"></script>
	<script
		src="https://cdn.jsdelivr.net/npm/popper.js@1.16.1/dist/umd/popper.min.js"></script>
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/js/bootstrap.bundle.min.js"></script>
	
</body>
</html>