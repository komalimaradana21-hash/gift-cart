// ==================================
// GIFTCART - SMART SHOPPING WEBSITE
// ==================================

// PRODUCT DETAILS
const products = [
    { id: 1, name: "Wireless Headphones", category: "Electronics", price: 1499, emoji: "🎧" },
    { id: 2, name: "Smart Watch", category: "Electronics", price: 2499, emoji: "⌚" },
    { id: 3, name: "Premium Sneakers", category: "Fashion", price: 1999, emoji: "👟" },
    { id: 4, name: "Classic Hoodie", category: "Fashion", price: 1299, emoji: "👕" },
    { id: 5, name: "Stylish Backpack", category: "Accessories", price: 899, emoji: "🎒" },
    { id: 6, name: "Smart Sunglasses", category: "Accessories", price: 699, emoji: "🕶️" },
    { id: 7, name: "Table Lamp", category: "Lifestyle", price: 799, emoji: "💡" },
    { id: 8, name: "Coffee Mug", category: "Lifestyle", price: 399, emoji: "☕" },
    { id: 9, name: "Wireless Speaker", category: "Electronics", price: 1799, emoji: "🔊" }
];

// COUPON DETAILS
const coupons = {
    GIFT10: { discount: 10, minimum: 500 },
    SAVE20: { discount: 20, minimum: 1000 },
    FEST30: { discount: 30, minimum: 2000 }
};

// CART DATA
let cart = [];
let appliedCoupon = null;
let currentCategory = "All";

// LOAD SAVED DATA
try {
    cart = JSON.parse(localStorage.getItem("giftCart")) || [];
    if (!Array.isArray(cart)) cart = [];
} catch {
    cart = [];
}

let orders = [];

try {
    orders = JSON.parse(localStorage.getItem("giftOrders")) || [];
    if (!Array.isArray(orders)) orders = [];
} catch {
    orders = [];
}

// SAVE CART
function saveCart() {
    localStorage.setItem("giftCart", JSON.stringify(cart));
}

// SAVE ORDERS
function saveOrders() {
    localStorage.setItem("giftOrders", JSON.stringify(orders));
}

// SHOW MESSAGE
function showToast(message) {
    const toast = document.getElementById("toast");

    toast.textContent = message;
    toast.classList.add("show");

    clearTimeout(showToast.timer);

    showToast.timer = setTimeout(() => {
        toast.classList.remove("show");
    }, 2500);
}

// DISPLAY PRODUCTS
function displayProducts(list = products) {
    const grid = document.getElementById("productGrid");

    if (list.length === 0) {
        grid.innerHTML = "<p>No products found.</p>";
        return;
    }

    grid.innerHTML = list.map(product => `
        <div class="product-card">
            <div class="product-image">${product.emoji}</div>

            <div class="product-info">
                <span class="product-category">
                    ${product.category}
                </span>

                <h3>${product.name}</h3>

                <div class="product-price">
                    ₹${product.price.toLocaleString("en-IN")}
                </div>

                <button class="add-button"
                    onclick="addToCart(${product.id})">
                    + Add to Cart
                </button>
            </div>
        </div>
    `).join("");
}

// ADD PRODUCT TO CART
function addToCart(id) {
    const product = products.find(item => item.id === id);

    if (!product) return;

    const existing = cart.find(item => item.id === id);

    if (existing) {
        existing.quantity++;
    } else {
        cart.push({ ...product, quantity: 1 });
    }

    saveCart();
    updateCart();

    showToast(product.name + " added to cart!");
}

// UPDATE CART DISPLAY
function updateCart() {
    const cartItems = document.getElementById("cartItems");

    if (cart.length === 0) {
        cartItems.innerHTML = `
            <p class="empty-cart">
                Your cart is waiting for something special ✨
            </p>
        `;
    } else {
        cartItems.innerHTML = cart.map(item => `
            <div class="cart-item">

                <div class="cart-item-emoji">
                    ${item.emoji}
                </div>

                <div class="cart-item-details">
                    <h4>${item.name}</h4>
                    <p>₹${item.price.toLocaleString("en-IN")}</p>
                </div>

                <div class="quantity-controls">
                    <button onclick="changeQuantity(${item.id}, -1)">−</button>

                    <span>${item.quantity}</span>

                    <button onclick="changeQuantity(${item.id}, 1)">+</button>
                </div>

                <button class="remove-button"
                    onclick="removeItem(${item.id})">
                    ✕
                </button>

            </div>
        `).join("");
    }

    const count = cart.reduce(
        (sum, item) => sum + item.quantity, 0
    );

    document.getElementById("cartCount").textContent = count;

    updateSummary();
}

// CHANGE PRODUCT QUANTITY
function changeQuantity(id, amount) {
    const item = cart.find(product => product.id === id);

    if (!item) return;

    item.quantity += amount;

    if (item.quantity <= 0) {
        cart = cart.filter(product => product.id !== id);
    }

    saveCart();
    updateCart();
}

// REMOVE PRODUCT
function removeItem(id) {
    cart = cart.filter(item => item.id !== id);

    saveCart();
    updateCart();

    showToast("Product removed from cart.");
}

// CLEAR CART
function clearCart() {
    if (cart.length === 0) {
        showToast("Your cart is already empty.");
        return;
    }

    cart = [];
    appliedCoupon = null;

    document.getElementById("couponInput").value = "";
    document.getElementById("couponMessage").textContent = "";

    saveCart();
    updateCart();

    showToast("Cart cleared successfully.");
}

// CALCULATE SUBTOTAL
function calculateSubtotal() {
    return cart.reduce(
        (sum, item) => sum + item.price * item.quantity, 0
    );
}

// APPLY COUPON
function applyCoupon() {
    const code = document.getElementById("couponInput")
        .value.trim().toUpperCase();

    const message = document.getElementById("couponMessage");

    if (cart.length === 0) {
        message.textContent = "Add products before applying a coupon.";
        message.style.color = "#ff8298";
        return;
    }

    if (!coupons[code]) {
        appliedCoupon = null;
        message.textContent = "Invalid coupon code!";
        message.style.color = "#ff8298";
        updateSummary();
        return;
    }

    const subtotal = calculateSubtotal();
    const coupon = coupons[code];

    if (subtotal < coupon.minimum) {
        appliedCoupon = null;

        message.textContent =
            "Minimum order amount is ₹" + coupon.minimum + ".";

        message.style.color = "#ff8298";

        updateSummary();
        return;
    }

    appliedCoupon = code;

    message.textContent =
        code + " applied successfully! You saved " +
        coupon.discount + "%.";

    message.style.color = "#59e4b2";

    updateSummary();

    showToast("Coupon applied successfully!");
}

// UPDATE PRICE SUMMARY
function updateSummary() {
    const subtotal = calculateSubtotal();

    let discount = 0;

    if (appliedCoupon && coupons[appliedCoupon]) {
        discount = Math.round(
            subtotal * coupons[appliedCoupon].discount / 100
        );
    }

    const total = subtotal - discount;

    document.getElementById("subtotal").textContent =
        "₹" + subtotal.toLocaleString("en-IN");

    document.getElementById("discount").textContent =
        "₹" + discount.toLocaleString("en-IN");

    document.getElementById("total").textContent =
        "₹" + total.toLocaleString("en-IN");
}

// COPY COUPON CODE
function copyCoupon(code) {
    if (navigator.clipboard && window.isSecureContext) {
        navigator.clipboard.writeText(code)
            .then(() => {
                document.getElementById("couponInput").value = code;
                showToast(code + " copied! Apply it in your cart.");
            })
            .catch(() => {
                document.getElementById("couponInput").value = code;
                showToast("Coupon selected: " + code);
            });
    } else {
        document.getElementById("couponInput").value = code;
        showToast("Coupon selected: " + code);
    }
}

// SEARCH PRODUCTS
document.getElementById("searchInput")
    .addEventListener("input", function () {

        const searchText = this.value.toLowerCase();

        const filtered = products.filter(product => {
            const matchesSearch =
                product.name.toLowerCase().includes(searchText) ||
                product.category.toLowerCase().includes(searchText);

            const matchesCategory =
                currentCategory === "All" ||
                product.category === currentCategory;

            return matchesSearch && matchesCategory;
        });

        displayProducts(filtered);
    });

// FILTER PRODUCTS BY CATEGORY
function filterProducts(category, button) {
    currentCategory = category;

    document.querySelectorAll(".categories button")
        .forEach(btn => btn.classList.remove("active"));

    button.classList.add("active");

    const searchText =
        document.getElementById("searchInput").value.toLowerCase();

    const filtered = products.filter(product => {
        const matchesCategory =
            category === "All" || product.category === category;

        const matchesSearch =
            product.name.toLowerCase().includes(searchText) ||
            product.category.toLowerCase().includes(searchText);

        return matchesCategory && matchesSearch;
    });

    displayProducts(filtered);
}

// SCROLL TO CART
function scrollToCart() {
    document.getElementById("cart").scrollIntoView({
        behavior: "smooth"
    });
}

// CHECKOUT DEMO
function checkout() {
    if (cart.length === 0) {
        showToast("Please add products to your cart first.");
        return;
    }

    const subtotal = calculateSubtotal();

    let discount = 0;

    if (appliedCoupon) {
        discount = Math.round(
            subtotal * coupons[appliedCoupon].discount / 100
        );
    }

    const total = subtotal - discount;

    const confirmed = confirm(
        "Confirm your demo order?\n\n" +
        "Subtotal: ₹" + subtotal + "\n" +
        "Discount: ₹" + discount + "\n" +
        "Total: ₹" + total
    );

    if (!confirmed) return;

    const order = {
        id: "GC" + Date.now(),
        date: new Date().toLocaleString("en-IN"),
        items: cart.map(item => ({
            name: item.name,
            quantity: item.quantity
        })),
        total: total
    };

    orders.unshift(order);

    saveOrders();

    cart = [];
    appliedCoupon = null;

    saveCart();

    document.getElementById("couponInput").value = "";
    document.getElementById("couponMessage").textContent = "";

    updateCart();
    displayOrders();

    showToast("Order placed successfully! 🎉");

    document.getElementById("orders").scrollIntoView({
        behavior: "smooth"
    });
}

// DISPLAY ORDER HISTORY
function displayOrders() {
    const history = document.getElementById("orderHistory");

    if (orders.length === 0) {
        history.innerHTML = "<p>No orders placed yet.</p>";
        return;
    }

    history.innerHTML = orders.map(order => `
        <div class="order-card">

            <h3>Order #${order.id}</h3>

            <p>Date: ${order.date}</p>

            <p>Items:
                ${order.items.map(item =>
                    item.name + " × " + item.quantity
                ).join(", ")}
            </p>

            <p>Total:
                <strong>
                    ₹${order.total.toLocaleString("en-IN")}
                </strong>
            </p>

            <p>Order Status: <strong>Confirmed</strong></p>

        </div>
    `).join("");
}

// INITIALIZE WEBSITE
displayProducts();
updateCart();
displayOrders();