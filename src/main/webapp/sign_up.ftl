<html lang="en">

<head>
    <meta charset="UTF-8">
    <title>SignUp page</title>
    <script src="http://code.jquery.com/jquery-latest.min.js"></script>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</head>

<body>

<#include "sign_up_login_logout.ftl">

<form action="sign_up" method="post" enctype="multipart/form-data">
    Login:
    <input type="text" name="login" id="login-text" placeholder="type your login here">
    <div class="flex-box" id="ajax-response">
    </div>

    Password:
    <input type="password" name="password" id="password-text" placeholder="type your password here">
    <div class="flex-box" id="ajax-password-response">
    </div>
    Name:
    <input type="text" name="name" placeholder="type your name here">
    <br>
    Lastname:
    <input type="text" name="lastname" placeholder="type your lastname here">
    <br>
    Avatar:
    <input type="file" name="file">
    <br>
    <input type="submit" id="mySubmit" value="signUp" disabled>
</form>

<script>
    let loginValid = false;
    let passwordValid = false;

    function updateSubmitButton() {
        if (loginValid && passwordValid) {
            $("#mySubmit").prop('disabled', false);
        } else {
            $("#mySubmit").prop('disabled', true);
        }
    }

    $("#login-text").on("input", function () {
        const login = $(this).val();

        if (login.length === 0) {
            $("#ajax-response").text("");
            loginValid = false;
            updateSubmitButton();
            return;
        }

        $.post("ajax/sign_up_check", {login: login}, function (response) {
            $("#ajax-response").text(response);

            if (response.toString() !== "User with this login already exists!" &&
                response.toString() !== "Login too short") {
                loginValid = true;
            } else {
                loginValid = false;
            }
            updateSubmitButton();
        });
    });

    $("#password-text").on("input", function () {
        const password = $(this).val();

        if (password.length === 0) {
            $("#ajax-password-response").text("");
            passwordValid = false;
            updateSubmitButton();
            return;
        }

        $.post("ajax/sign_up_check_password", {password: password}, function (response) {
            $("#ajax-password-response").text(response);

            if (response.toString() !== "Password too short") {
                passwordValid = true;
            } else {
                passwordValid = false;
            }
            updateSubmitButton();
        });
    });
</script>

</body>

</html>