<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add book page</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body>
<#include "sign_up_login_logout.ftl">

<div class="container mt-4">
    <#if isUpdate?? && isUpdate>
    <form method="post" action="add_book?action=update&bookId=${book.id}" enctype='multipart/form-data'>
        <div class="row">
            <div class="col-md-4 mb-4">
                <div class="card h-100">
                    <div class="card-body">
                        <div class="mb-3">
                            <label class="form-label">Название книги</label>
                            <textarea class="form-control" rows="2" placeholder="Введите название книги" name="book_name">${book.name}</textarea>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Автор</label>
                            <textarea class="form-control" rows="1" placeholder="Введите автора" name="book_author">${book.author}</textarea>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Количество книг</label>
                            <input type="number" class="form-control" placeholder="Введите количество" name="book_count" min="1" value=${book.bookCount}>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Фото книги</label>
                            <img src = "/${book.photoPath}" width="200" height="300">
                            <input type="file" class="form-control" name="book_photo" >
                        </div>
                    </div>
                </div>
            </div>
            <div class="col-md-8 mb-4">
                <div class="card h-100">
                    <div class="card-body">
                        <h5 class="card-title">Описание</h5>
                        <textarea class="form-control" rows="15" placeholder="Введите описание книги" name="book_description">${book.description}</textarea>
                    </div>
                </div>
            </div>
        </div>
        <div class="row mt-3">
            <div class="col-12">
                <button class="btn btn-primary float-end w-40" type="submit">
                    <#if isUpdate?? && isUpdate>Обновить книгу<#else>Добавить книгу</#if>
                </button>
            </div>
        </div>
    </form>
        <#else>
        <form method="post" action="add_book?action=create" enctype='multipart/form-data'>
            <div class="row">
                <div class="col-md-4 mb-4">
                    <div class="card h-100">
                        <div class="card-body">
                            <div class="mb-3">
                                <label class="form-label">Название книги</label>
                                <textarea class="form-control" rows="2" placeholder="Введите название книги" name="book_name"></textarea>
                            </div>
                            <div class="mb-3">
                                <label class="form-label">Автор</label>
                                <textarea class="form-control" rows="1" placeholder="Введите автора" name="book_author"></textarea>
                            </div>
                            <div class="mb-3">
                                <label class="form-label">Количество книг</label>
                                <input type="number" class="form-control" placeholder="Введите количество" name="book_count" min="1">
                            </div>
                            <div class="mb-3">
                                <label class="form-label">Фото книги</label>
                                <input type="file" class="form-control" name="book_photo" required>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="col-md-8 mb-4">
                    <div class="card h-100">
                        <div class="card-body">
                            <h5 class="card-title">Описание</h5>
                            <textarea class="form-control" rows="15" placeholder="Введите описание книги" name="book_description"></textarea>
                        </div>
                    </div>
                </div>
            </div>
            <div class="row mt-3">
                <div class="col-12">
                    <button class="btn btn-primary float-end w-40" type="submit">
                        Добавить книгу
                    </button>
                </div>
            </div>
        </form>
    </#if>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>