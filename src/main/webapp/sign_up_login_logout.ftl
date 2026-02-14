<html lang="en">

<head>
    <meta charset="UTF-8">
    <title>nothing</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script src="http://code.jquery.com/jquery-latest.min.js"></script>
</head>



<body>
<div class="container">
    <header class="d-flex flex-wrap justify-content-center py-3 mb-4 border-bottom">
        <a href="main_page" class="d-flex align-items-center mb-3 mb-md-0 me-md-auto text-dark text-decoration-none">
            <svg class="bi me-2" width="40" height="32"><use xlink:href="#bootstrap"/></svg>
            <span class="fs-4">Библиотека</span>
        </a>

        <div class="col-md-3 text-end">
            <div class="d-flex align-items-center">
                <form action="reservations" method="GET" class="me-2">
                    <button type="submit" class="btn btn-primary">Бронирования</button>
                </form>
                <form action="main_page" method="GET" class="me-2">
                    <button type="submit" class="btn btn-primary">Главная</button>
                </form>


                <#if isAuthenticated?? && isAuthenticated>
                    <form action="logout" method="GET" class="me-2">
                        <button type="submit" class="btn btn-secondary" >Выход</button>
                    </form>
                    <img src="/${avatarPhotoPath}"  class="bg-info rounded-circle me-2" width="100%" height="100">
                <#else>
                    <form action="sign_up" method="GET" class="me-2">
                        <button type="submit" class="btn btn-primary">Регистрация</button>
                    </form>
                    <form action="login" method="GET" class="me-2">
                        <button type="submit" class="btn btn-secondary">Вход</button>
                    </form>
                </#if>
            </div>
        </div>
    </header>
</div>

</body>

</html>