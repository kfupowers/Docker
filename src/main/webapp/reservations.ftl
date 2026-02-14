<html lang="en">

<head>
    <meta charset="UTF-8">
    <title>Reservations</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</head>


<body>

<#include "sign_up_login_logout.ftl">



<#if books?has_content>
    <div class="container">
        <div class="row">
            <#list books as b>
                <div class="col-md-4 col-sm-6 col-12 mb-4">
                    <a href="main_page/${b.id}" class="text-decoration-none">
                        <div class="card h-100">
                            <img src="/${b.photoPath}" class="card-img-top" alt="${b.name}" width="100%" height="500">
                            <div class="card-body">
                                <p class="card-text">${b.name}</p>
                            </div>
                        </div>
                    </a>
                </div>
            </#list>
        </div>
    </div>
</#if>
<#if reservations?has_content>
    <table class="table">
        <thead>
        <tr>
            <th scope="col">Книга</th>
            <th scope="col">Фото профиля</th>
            <th scope="col">Пользователь</th>
            <th scope="col">Дата бронирования</th>
            <th scope="col">Дата получения</th>
            <th scope="col">Планируемая дата возврата</th>
            <th scope="col">Дата возврата</th>
            <#if role?? && (role == 2 || role == 3)>
                <th scope="col">Книга получена</th>
                <th scope="col">Продлить</th>
                <th scope="col">Книга возвращена</th>
            </#if>
        </tr>
        </thead>
        <tbody>
        <#list reservations as r>
            <tr>
                <td>
                    <#if role?? && (role == 2 || role == 3)>
                        <a href="reservations?bookId=${r.book.id}" class="text-decoration-none">
                            <img src="/${r.book.photoPath}" width="100%" height="130">
                        </a>
                    <#else> <#if role?? && role==1>
                        <a href="main_page/${r.book.id}" class="text-decoration-none">
                            <img src="/${r.book.photoPath}" width="100%" height="130">
                        </a>
                    </#if>
                    </#if>
                </td>
                <td>
                    <#if role?? && (role == 2 || role == 3)>
                        <a href="reservations?userId=${r.user.id}" class="text-decoration-none">
                            <img src="/${r.user.photoPath}" width="100%" height="100">
                        </a>
                    <#else> <#if role?? && role==1>
                        <img src="/${r.user.photoPath}" width="100%" height="100">
                    </#if>
                    </#if>
                </td>
                <td>
                    <#if role?? && (role == 2 || role == 3)>
                        <a href="reservations?userId=${r.user.id}" class="text-decoration-none">
                            ${r.user.login}
                        </a>
                    <#else> <#if role?? && role==1>
                            ${r.user.login}
                    </#if>
                    </#if>
                </td>
                <td>${r.reservation.reservationDate}</td>
                <td><div id="receiveU${r.user.id}B${r.book.id}"><#if r.reservation.receiveDate??>${r.reservation.receiveDate}</#if></div></td>
                <td><div id="plannedReturnU${r.user.id}B${r.book.id}"><#if r.reservation.plannedReturnDate??>${r.reservation.plannedReturnDate}</#if></div></td>
                <td><div id="returnU${r.user.id}B${r.book.id}"><#if r.reservation.returnDate??>${r.reservation.returnDate}</#if></div></td>
                <#if role?? && (role == 2 || role == 3)>

                    <td>
                        <button onclick="actionReceive('${r.user.id}', '${r.book.id}')" style=<#if r.reservation.receiveDate??>"display: none"<#else> "display: block" </#if> class="btn btn-outline-primary form-control" id="actionReceiveU${r.user.id}B${r.book.id}">Книгу получили</button>
                    </td>
                    <td>
                        <button onclick="actionExtend('${r.user.id}', '${r.book.id}')" style=<#if r.reservation.receiveDate??>"display: block"<#else> "display: none" </#if> class="btn btn-outline-primary form-control" id="actionExtendU${r.user.id}B${r.book.id}">Продлить</button>
                    </td>
                    <td>
                        <button onclick="actionReturn('${r.user.id}', '${r.book.id}')" style=<#if r.reservation.receiveDate??>"display: block"<#else> "display: none" </#if> class="btn btn-outline-primary form-control" id="actionReturnU${r.user.id}B${r.book.id}">Книгу вернули</button>
                    </td>
                </#if>
            </tr>
        </#list>
        </tbody>
    </table>
    <#else>
    Нет бронирований
</#if>
<script>
    function actionReceive(userId, bookId ) {
    {
        $.ajax({
            url: 'ajax/action?actionType=receive&userId=' + userId + '&bookId=' + bookId,
            type: 'POST',
            success: function(response) {
                $("#receiveU" + userId + "B" + bookId).text(response.substring(0, response.indexOf("&")));
                $("#plannedReturnU" + userId + "B" + bookId).text(response.substring(response.indexOf("&")+1));
                document.getElementById('actionReceiveU' + userId + 'B' + bookId).style.display = 'none';
                document.getElementById('actionExtendU' + userId + 'B' + bookId).style.display = 'block';
                document.getElementById('actionReturnU' + userId + 'B' + bookId).style.display = 'block';
            },
            error: function(xhr, status, error) {
                alert('Произошла ошибка: ' + error);
                console.error('Ошибка AJAX:', error);
            }
        });
    }}

</script>
<script>
    function actionExtend(userId, bookId ) {
        {
            $.ajax({
                url: 'ajax/action?actionType=extend&userId=' + userId + '&bookId=' + bookId,
                type: 'POST',
                success: function(response) {
                    $("#plannedReturnU" + userId + "B" + bookId).text(response);
                },
                error: function(xhr, status, error) {
                    alert('Произошла ошибка: ' + error);
                    console.error('Ошибка AJAX:', error);
                }
            });
        }}

</script>
<script>
    function actionReturn(userId, bookId ) {
        {
            $.ajax({
                url: 'ajax/action?actionType=return&userId=' + userId + '&bookId=' + bookId,
                type: 'POST',
                success: function(response) {
                    $("#returnU" + userId + "B" + bookId).text(response);
                    document.getElementById('actionExtendU' + userId + 'B' + bookId).style.display = 'none';
                    document.getElementById('actionReturnU' + userId + 'B' + bookId).style.display = 'none';
                },
                error: function(xhr, status, error) {
                    alert('Произошла ошибка: ' + error);
                    console.error('Ошибка AJAX:', error);
                }
            });
        }}

</script>
</body>


</html>