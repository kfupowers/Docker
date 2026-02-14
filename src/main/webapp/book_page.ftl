<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Book page</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
</head>

<body>

<#include "sign_up_login_logout.ftl">

<#if book??>
    <div class="container mt-4">
        <div class="row">
            <div class="col-md-4 mb-4">
                <div class="card h-100">
                    <img src="/${book.photoPath}" class="card-img-top" alt="${book.name}" style="height: 500px; object-fit: cover;">
                    <div class="card-body">
                        <h5 class="card-title">${book.name}</h5>
                        <p class="card-text">Автор: ${book.author}</p>
                    </div>
                </div>
            </div>

            <div class="col-md-8 mb-4">
                <div class="card h-100">
                    <div class="card-body">
                        <h5 class="card-title">Описание</h5>
                        <p class="card-text">${book.description}</p>
                    </div>
                </div>
            </div>
        </div>

        <div class="row mt-3">
            <div class="col-12">
                <#if role??>
                    <#if role == 1>
                        <#if isReservationExists?? && isReservationExists>
                            <button class="btn btn-secondary w-70" disabled>Книга забронирована</button>
                        <#else>
                            <form method="POST" action="main_page/${book.id}">
                                <button type="submit" class="btn btn-primary w-70">Забронировать</button>
                            </form>
                        </#if>
                    <#elseif role == 0>
                        <form method="get" action="sign_up">
                            <button type="submit" class="btn btn-primary w-70">Забронировать</button>
                        </form>
                    <#elseif role == 3 || role == 2>
                        <div class="btn-group">
                            <a href="reservations?bookId=${book.id}">
                                <button type="submit" class="btn btn-primary w-70 me-2">Бронирования по книге</button>
                            </a>
                            <#if book.published>
                                <#else>
                                <form method="POST" action="add_book?action=publish&bookId=${book.id}">
                                    <button type="submit" class="btn btn-primary w-70 me-2">Опубликовать книгу</button>
                                </form>
                            </#if>
                            <a href="add_book?action=update&bookId=${book.id}">
                                <button type="submit" class="btn btn-primary w-70 me-2">Изменить книгу</button>
                            </a>
                            <form method="POST" action="add_book?action=delete&bookId=${book.id}">
                                <button type="submit" class="btn btn-primary w-70">Удалить книгу</button>
                            </form>
                        </div>
                    </#if>
                </#if>
            </div>
        </div>
    </div>

    <section class="container mt-5">
        <#if canComment?? && canComment>
        <div class="row">
            <div class="col-12">
                <div class="card mb-4">
                    <div class="card-body">
                        <form method="post" action="reviews?action=post&bookId=${book.id}">
                            <div class="mb-3">
                                <textarea class="form-control" rows="3" placeholder="Добавьте ваш комментарий" name="comment" required></textarea>
                            </div>
                            <button class="btn btn-primary float-end" type="submit">Добавить отзыв</button>
                        </form>
                    </div>
                </div>
        </#if>
                <#if reviews?has_content>
                    <#list reviews as r>
                        <div class="card mb-3" id="reviewU${r.review.accountId}B${book.id}">
                            <div class="card-body">
                                <div class="d-flex align-items-start">
                                    <img class="rounded-circle me-3" src="/${r.userDto.photoPath}" alt="Профиль пользователя" width="50" height="50" style="object-fit: cover;">
                                    <div class="flex-grow-1">
                                        <div class="d-flex justify-content-between align-items-center mb-2">
                                            <h6 class="mb-0">${r.userDto.name}</h6>
                                        </div>
                                        <p class="mb-3 review-text" id="reviewTextU${r.review.accountId}B${book.id}">${r.review.description}</p>
                                        <div class="btn-group">
                                            <#if r.review.accountId == userId>
                                                <div>
                                                <button type="button" class="btn btn-sm btn-outline-secondary me-2"
                                                        onclick="showEditModal('${r.review.accountId}', '${r.review.description?js_string}')">Изменить</button>
                                                </div>
                                            </#if>
                                            <#if role == 2 || role == 3 || r.review.accountId == userId>
                                                <form method="post" action="reviews?action=delete&userId=${r.userDto.id}&bookId=${book.id}">
                                                    <button type="submit" class="btn btn-sm btn-outline-danger">Удалить</button>
                                                </form>
                                            </#if>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </#list>
                <#else>
                    <div class="alert alert-info text-center">Нет отзывов</div>
                </#if>
            </div>
        </div>
    </section>

    <div class="modal fade" id="editReviewModal" tabindex="-1" aria-labelledby="editReviewModalLabel" aria-hidden="true">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title" id="editReviewModalLabel">Редактировать отзыв</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    <input type="hidden" id="editUserId">
                    <div class="mb-3">
                        <label for="editReviewText" class="form-label">Текст отзыва:</label>
                        <textarea class="form-control" id="editReviewText" rows="5" required></textarea>
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Отмена</button>
                    <button type="button" class="btn btn-primary" onclick="updateReview()">Сохранить изменения</button>
                </div>
            </div>
        </div>
    </div>

<#else>
    <div class="container mt-4">
        <div class="alert alert-warning text-center">Книга не найдена</div>
    </div>
</#if>

<script>
    let currentEditingUserId = null;

    function showEditModal(userId, reviewText) {
        currentEditingUserId = userId;
        $('#editUserId').val(userId);
        $('#editReviewText').val(reviewText);
        $('#editReviewModal').modal('show');
    }

    function updateReview() {
        const userId = currentEditingUserId;
        const newText = $('#editReviewText').val();

        if (!newText.trim()) {
            alert('Текст отзыва не может быть пустым');
            return;
        }

        $.ajax({
            url: 'reviews?action=update&userId=' + userId + '&bookId=${book.id}&comment=' + encodeURIComponent(newText),
            type: 'POST',
            success: function(response) {
                $('#reviewTextU' + userId + 'B${book.id}').text(newText);
                $('#editReviewModal').modal('hide');
                alert('Отзыв успешно обновлен!');
            },
            error: function(xhr, status, error) {
                alert('Произошла ошибка при обновлении отзыва: ' + error);
                console.error('Ошибка AJAX:', error);
            }
        });
    }

    function updateReviewAlternative() {
        const userId = currentEditingUserId;
        const newText = $('#editReviewText').val();

        if (!newText.trim()) {
            alert('Текст отзыва не может быть пустым');
            return;
        }

        $.ajax({
            url: 'reviews?action=update&userId=' + userId + '&bookId=${book.id}',
            type: 'POST',
            data: {
                comment: newText
            },
            success: function() {
                $('#reviewTextU' + userId + 'B${book.id}').text(newText);
                $('#editReviewModal').modal('hide');
                alert('Отзыв успешно обновлен!');
            },
            error: function(xhr, status, error) {
                alert('Произошла ошибка при обновлении отзыва: ' + error);
                console.error('Ошибка AJAX:', error);
            }
        });
    }
</script>

</body>
</html>