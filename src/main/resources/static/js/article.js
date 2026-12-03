
// Delete article
const deleteBtn = document.querySelector('#deleteBtn');

if (deleteBtn) {
    deleteBtn.addEventListener('click', () => {
        if (!confirm('Are you sure?')) return;

        const articleId = document.querySelector('#article-id').value;

        fetch(`/api/articles/${articleId}`, {
            method: 'DELETE'
        })
            .then(response => {
                if (!response.ok) {
                    throw new Error('Delete failed');
                }

                alert('삭제가 완료되었습니다');
                location.replace('/articles');
            })
            .catch(error => {
                console.error(error);
                alert('삭제에 실패했습니다.');
            });
    });
}


// Create article
const createButton = document.querySelector('#create-btn');

if (createButton) {
    createButton.addEventListener('click', () => {
        const title = document.querySelector('#title').value;
        const content = document.querySelector('#content').value;

        fetch('/api/articles', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({ title, content })
        })
            .then(response => {
                if (!response.ok) {
                    throw new Error('Create failed');
                }
                return response.json();
            })
            .then(article => {
                alert('등록이 완료되었습니다');
                location.replace(`/articles/${article.id}`);
            })
            .catch(error => {
                console.error(error);
                alert('등록에 실패했습니다.');
            });
    });
}


// Update article
const modifyButton = document.querySelector('#modify-btn');

if (modifyButton) {
    modifyButton.addEventListener('click', () => {
        const articleId = document.querySelector('#article-id').value;
        const title = document.querySelector('#title').value;
        const content = document.querySelector('#content').value;

        fetch(`/api/articles/${articleId}`, {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({ title, content })
        })
            .then(response => {
                if (!response.ok) {
                    throw new Error('Update failed');
                }
                return response.json();
            })
            .then(() => {
                alert('수정이 완료되었습니다');
                location.replace(`/articles/${articleId}`);
            })
            .catch(error => {
                console.error(error);
                alert('수정에 실패했습니다.');
            });
    });
}
