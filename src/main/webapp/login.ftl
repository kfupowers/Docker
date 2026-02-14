<html lang="en">

<head>
    <meta charset="UTF-8">
    <title>Login page</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</head>



<#include "sign_up_login_logout.ftl">

<form method="post" action="login">
    <div class="container">
        Login:
        <input type="text" name="login" placeholder="type your login here">
        Password:
        <input type="password" name="password" placeholder="type your password here">
        <br><br>
        <input type="submit" value="Отправить">
    </div>
</form>

</body>

</html>