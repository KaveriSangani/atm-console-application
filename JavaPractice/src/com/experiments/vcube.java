<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>

<head>

<title>Register</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">

<script>
	function validate() {

		let m = document.f.mobile.value;

		if (m.length != 10) {
			alert("Invalid Mobile");
			return false;
		}

		return true;

	}
</script>

</head>

<body class="container mt-5">

	<h3>Student Registration</h3>

	<form name="f" action="RegisterServlet" method="post"
		onsubmit="return validate()">

		<input class="form-control mb-2" name="username"

			placeholder="Username" required> <input type="password"
			class="form-control mb-2" name="password" required> <input
			class="form-control mb-2" name="firstname"> <input
			class="form-control mb-2" name="lastname"> <input
			class="form-control mb-2" name="mobile"> <input type="email"
			class="form-control mb-2" name="email">

		<button class="btn btn-primary">Register</button>

	</form>

</body>

</html>