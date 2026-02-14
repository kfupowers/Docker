<html lang="en">

<head>
    <meta charset="UTF-8">
    <title>Main page</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</head>


<body>

<#include "sign_up_login_logout.ftl">

<br>

<div class="d-flex container ">

    <#if role?? && (role = 2 || role = 3)>
            <form method="get" action="add_book">
                <button type="submit" class="btn btn-primary w-40 me-3">Добавить книгу</button>
            </form>
    </#if>
        <form  method="post" action="main_page">
                <input type="search" class="form-control" name="search" style="width: 300px;" placeholder="Искать по автору и названию" aria-label="Search">
        </form>
</div>
<br>


<#if books?has_content>
    <div class="container">
        <div class="row">
            <#list books as b>
                <div class="col-md-4 col-sm-6 col-12 mb-4">
                    <a href="main_page/${b.id}" class="text-decoration-none">
                        <div class="card h-100">
                            <img src="/${b.photoPath}" class="card-img-top" alt="${b.name}">
                            <div class="card-body">
                                <p class="card-text"><b>${b.name}</b></p>
                                <p class="card-text"> ${b.author}</p>
                            </div>
                        </div>
                    </a>
                </div>
            </#list>
        </div>
    </div>
</#if>

</body>

</html>