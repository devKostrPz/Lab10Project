const gallery = document.getElementById('gallery');
const form = document.getElementById('addItemForm');

const API_URL = '/api/items';

// Функція для отримання всіх товарів
async function fetchItems() {
    const response = await fetch(API_URL);
    const items = await response.json();
    renderGallery(items);
}

// Функція для відображення товарів
function renderGallery(items) {
    gallery.innerHTML = '';
    items.forEach(item => {
        const card = document.createElement('div');
        card.className = 'item-card';
        card.innerHTML = `
            <img src="${item.imageUrl}" alt="${item.name}">
            <h3>${item.name}</h3>
            <p>Категорія: ${item.category}</p>
            <p>Ціна: ${item.price} ₴</p>
        `;
        gallery.appendChild(card);
    });
}

// Обробка форми додавання нового товару
form.addEventListener('submit', async (e) => {
    e.preventDefault();

    const newItem = {
        name: document.getElementById('name').value,
        category: document.getElementById('category').value,
        price: parseFloat(document.getElementById('price').value),
        imageUrl: document.getElementById('imageUrl').value
    };

    await fetch(API_URL, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(newItem)
    });

    form.reset();
    fetchItems();
});

// Початкове завантаження
fetchItems();
