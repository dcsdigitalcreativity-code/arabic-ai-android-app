document.addEventListener('DOMContentLoaded', () => {
  const STORAGE_KEY = 'shopping_list_v1';

  // DOM Elements
  const itemForm = document.getElementById('itemForm');
  const itemNameInput = document.getElementById('itemName');
  const itemPriceInput = document.getElementById('itemPrice');
  const itemQtyInput = document.getElementById('itemQty');
  const itemsList = document.getElementById('itemsList');
  const emptyState = document.getElementById('emptyState');
  const summaryText = document.getElementById('summaryText');
  const formError = document.getElementById('formError');
  const clearCompletedBtn = document.getElementById('clearCompletedBtn');

  // State
  let items = JSON.parse(localStorage.getItem(STORAGE_KEY)) || [];

  // Init
  render();

  // --- Core Functions ---

  function save() {
    try {
      localStorage.setItem(STORAGE_KEY, JSON.stringify(items));
    } catch (e) {
      console.error('فشل الحفظ في التخزين المحلي:', e);
    }
  }

  function addItem(e) {
    e.preventDefault();

    const name = itemNameInput.value.trim();
    const price = parseFloat(itemPriceInput.value);
    const qty = parseInt(itemQtyInput.value, 10);

    // Validation
    formError.classList.add('hidden');
    formError.textContent = '';

    if (!name) {
      showError('الرجاء إدخال اسم المنتج');
      itemNameInput.focus();
      return;
    }

    if (!isFinite(price) || price < 0) {
      showError('الرجاء إدخال سعر صحيح');
      itemPriceInput.focus();
      return;
    }

    if (!isFinite(qty) || qty < 1) {
      showError('الرجاء إدخال كمية صحيحة (1 أو أكثر)');
      itemQtyInput.focus();
      return;
    }

    const newItem = {
      id: Date.now().toString(),
      name,
      price,
      qty,
      completed: false,
      createdAt: new Date().toISOString()
    };

    items.unshift(newItem);
    save();
    render();

    // Reset form
    itemNameInput.value = '';
    itemPriceInput.value = '';
    itemQtyInput.value = '1';
    itemNameInput.focus();
  }

  function showError(msg) {
    formError.textContent = msg;
    formError.classList.remove('hidden');
    setTimeout(() => {
      formError.classList.add('hidden');
    }, 4000);
  }

  function toggleItem(id) {
    const item = items.find(i => i.id === id);
    if (item) {
      item.completed = !item.completed;
      save();
      render();
    }
  }

  function deleteItem(id) {
    items = items.filter(i => i.id !== id);
    save();
    render();
  }

  function clearCompleted() {
    const before = items.length;
    items = items.filter(i => !i.completed);
    if (items.length === before) {
      // Nothing to clear, optional feedback
      return;
    }
    save();
    render();
  }

  function formatPrice(val) {
    return new Intl.NumberFormat('ar-SA', {
      style: 'currency',
      currency: 'SAR',
      minimumFractionDigits: 2
    }).format(val);
  }

  function getSummary() {
    const totalItems = items.reduce((sum, i) => sum + i.qty, 0);
    const totalPrice = items.reduce((sum, i) => sum + i.price * i.qty, 0);
    return { totalItems, totalPrice };
  }

  // --- Rendering ---

  function render() {
    const { totalItems, totalPrice } = getSummary();
    summaryText.textContent = `${totalItems} عنصر${totalItems !== 1 ? 'ات' : ''} • المجموع: ${formatPrice(totalPrice)}`;

    itemsList.innerHTML = '';

    if (items.length === 0) {
      emptyState.classList.remove('hidden');
      return;
    } else {
      emptyState.classList.add('hidden');
    }

    items.forEach(item => {
      const li = document.createElement('li');
      li.className = `bg-white p-3 rounded-xl border border-gray-200 shadow-sm flex items-center justify-between ${item.completed ? 'bg-gray-50/50 opacity-80' : ''}`;

      const itemLeft = document.createElement('div');
      itemLeft.className = 'flex items-center gap-3 flex-1 min-w-0';

      const checkbox = document.createElement('input');
      checkbox.type = 'checkbox';
      checkbox.checked = item.completed;
      checkbox.className = 'shrink-0 text-green-500 rounded focus:ring-2 focus:ring-green-500/50';
      checkbox.addEventListener('change', () => toggleItem(item.id));

      const itemInfo = document.createElement('div');
      itemInfo.className = 'min-w-0 flex-1';

      const nameRow = document.createElement('div');
      nameRow.className = 'flex items-baseline gap-2';

      const nameSpan = document.createElement('span');
      nameSpan.className = `text-sm font-medium ${item.completed ? 'line-through text-gray-500' : 'text-gray-900'}`;
      nameSpan.textContent = item.name;

      const qtySpan = document.createElement('span');
      qtySpan.className = 'text-xs text-gray-500';
      qtySpan.textContent = `×${item.qty}`;

      nameRow.appendChild(nameSpan);
      nameRow.appendChild(qtySpan);

      const priceRow = document.createElement('div');
      priceRow.className = `text-sm ${item.completed ? 'text-gray-500' : 'text-indigo-600 font-medium'}`;
      priceRow.textContent = formatPrice(item.price * item.qty);

      itemInfo.appendChild(nameRow);
      itemInfo.appendChild(priceRow);

      itemLeft.appendChild(checkbox);
      itemLeft.appendChild(itemInfo);

      const itemRight = document.createElement('div');
      itemRight.className = 'flex items-center gap-2 shrink-0';

      const deleteBtn = document.createElement('button');
      deleteBtn.className = 'p-2 text-gray-400 hover:text-red-600 hover:bg-red-50 rounded-lg transition';
      deleteBtn.setAttribute('aria-label', 'حذف العنصر');
      deleteBtn.innerHTML = `
        <svg xmlns="http://www.w3.org/2000/svg" class="h-5 w-5" fill="none" viewBox="0 0 24 24" stroke="currentColor">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16" />
        </svg>
      `;
      deleteBtn.addEventListener('click', () => deleteItem(item.id));

      itemRight.appendChild(deleteBtn);

      li.appendChild(itemLeft);
      li.appendChild(itemRight);

      itemsList.appendChild(li);
    });
  }

  // --- Event Listeners ---

  itemForm.addEventListener('submit', addItem);
  clearCompletedBtn.addEventListener('click', clearCompleted);
});