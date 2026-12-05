const API = "http://localhost:3006/api/grocery-products";
const form = document.getElementById("productForm");
const tableBody = document.getElementById("tableBody");
const statusMessage = document.getElementById("statusMessage");
const saveButton = document.getElementById("saveButton");
const cancelEditButton = document.getElementById("cancelEditButton");
const filterForm = document.getElementById("filterForm");
const filterType = document.getElementById("filterType");
const filterValue = document.getElementById("filterValue");
const filterValueLabel = document.getElementById("filterValueLabel");

function showMessage(message, isError = false) {
    statusMessage.textContent = message;
    statusMessage.classList.toggle("is-error", isError);
    statusMessage.classList.add("is-visible");
}

function clearMessage() {
    statusMessage.textContent = "";
    statusMessage.classList.remove("is-visible", "is-error");
}

async function request(url, options) {
    const response = await fetch(url, options);
    if (!response.ok) {
        const detail = await response.text();
        throw new Error(detail || `Request failed (${response.status})`);
    }
    return response;
}

function getFormData() {
    const expiryDate = document.getElementById("expiryDate").value;
    return {
        productName: document.getElementById("productName").value.trim(),
        brand: document.getElementById("brand").value.trim(),
        category: document.getElementById("category").value.trim(),
        unit: document.getElementById("unit").value.trim(),
        price: Number(document.getElementById("price").value),
        stockQuantity: Number(document.getElementById("stockQuantity").value),
        expiryDate: expiryDate || null,
        availabilityStatus: document.getElementById("availabilityStatus").value === "true"
    };
}

function appendCell(row, value, className = "") {
    const cell = document.createElement("td");
    cell.textContent = value === null || value === undefined || value === "" ? "Not set" : String(value);
    if (className) {
        cell.className = className;
    }
    row.appendChild(cell);
    return cell;
}

function displayProducts(products) {
    tableBody.replaceChildren();

    if (!products.length) {
        const row = document.createElement("tr");
        row.className = "empty-row";
        const cell = document.createElement("td");
        cell.className = "table-message";
        cell.colSpan = 10;
        cell.textContent = "No products found. Add a product or change your filter.";
        row.appendChild(cell);
        tableBody.appendChild(row);
        return;
    }

    const priceFormat = new Intl.NumberFormat(undefined, {
        minimumFractionDigits: 2,
        maximumFractionDigits: 2
    });

    products.forEach((product) => {
        const row = document.createElement("tr");
        appendCell(row, product.groceryId);
        appendCell(row, product.productName, "product-name");
        appendCell(row, product.brand);
        appendCell(row, product.category);
        appendCell(row, product.unit);
        appendCell(row, product.price == null ? null : priceFormat.format(product.price));
        appendCell(row, product.stockQuantity);
        appendCell(row, product.expiryDate);

        const statusCell = document.createElement("td");
        const badge = document.createElement("span");
        const available = product.availabilityStatus === true;
        badge.className = `badge ${available ? "badge-available" : "badge-unavailable"}`;
        badge.textContent = available ? "Available" : "Unavailable";
        statusCell.appendChild(badge);
        row.appendChild(statusCell);

        const actionsCell = document.createElement("td");
        const actions = document.createElement("div");
        actions.className = "row-actions";

        const editButton = document.createElement("button");
        editButton.className = "action-button";
        editButton.type = "button";
        editButton.textContent = "Edit";
        editButton.addEventListener("click", () => editProduct(product));

        const deleteButton = document.createElement("button");
        deleteButton.className = "action-button delete";
        deleteButton.type = "button";
        deleteButton.textContent = "Delete";
        deleteButton.addEventListener("click", () => deleteProduct(product));

        actions.append(editButton, deleteButton);
        actionsCell.appendChild(actions);
        row.appendChild(actionsCell);
        tableBody.appendChild(row);
    });
}

async function loadProducts(path = "") {
    clearMessage();
    tableBody.innerHTML = '<tr><td class="table-message" colspan="10">Loading products...</td></tr>';
    try {
        const response = await request(`${API}${path}`);
        const products = await response.json();
        if (!Array.isArray(products)) {
            throw new Error("The server returned an unexpected product list.");
        }
        displayProducts(products);
        return true;
    } catch (error) {
        displayProducts([]);
        showMessage(`Could not load products. ${error.message}`, true);
        return false;
    }
}

function resetForm() {
    form.reset();
    document.getElementById("groceryId").value = "";
    document.getElementById("availabilityStatus").value = "true";
    document.getElementById("formTitle").textContent = "Add a product";
    saveButton.textContent = "Save product";
    cancelEditButton.hidden = true;
}

function editProduct(product) {
    document.getElementById("groceryId").value = product.groceryId;
    document.getElementById("productName").value = product.productName ?? "";
    document.getElementById("brand").value = product.brand ?? "";
    document.getElementById("category").value = product.category ?? "";
    document.getElementById("unit").value = product.unit ?? "";
    document.getElementById("price").value = product.price ?? "";
    document.getElementById("stockQuantity").value = product.stockQuantity ?? "";
    document.getElementById("expiryDate").value = product.expiryDate ?? "";
    document.getElementById("availabilityStatus").value = String(product.availabilityStatus);
    document.getElementById("formTitle").textContent = `Edit product #${product.groceryId}`;
    saveButton.textContent = "Update product";
    cancelEditButton.hidden = false;
    document.getElementById("productName").focus();
    form.scrollIntoView({ behavior: "smooth", block: "start" });
}

form.addEventListener("submit", async (event) => {
    event.preventDefault();
    clearMessage();
    saveButton.disabled = true;

    const id = document.getElementById("groceryId").value;
    const editing = Boolean(id);
    try {
        await request(editing ? `${API}/${encodeURIComponent(id)}` : API, {
            method: editing ? "PUT" : "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(getFormData())
        });
        resetForm();
        const refreshed = await loadProducts();
        if (refreshed) {
            showMessage(editing ? "Product updated successfully." : "Product saved successfully.");
        } else {
            showMessage("The product was saved, but the list could not be refreshed.", true);
        }
    } catch (error) {
        showMessage(`Could not save product. ${error.message}`, true);
    } finally {
        saveButton.disabled = false;
    }
});

cancelEditButton.addEventListener("click", resetForm);
document.getElementById("refreshButton").addEventListener("click", () => loadProducts());

filterType.addEventListener("change", () => {
    const type = filterType.value;
    const labels = {
        all: { label: "Search value", placeholder: "Choose a filter type", inputType: "search" },
        category: { label: "Category", placeholder: "e.g. Dairy", inputType: "search" },
        brand: { label: "Brand", placeholder: "e.g. Meadow Fresh", inputType: "search" },
        price: { label: "Price", placeholder: "e.g. 5.00", inputType: "number" },
        stock: { label: "Stock quantity", placeholder: "e.g. 10", inputType: "number" }
    };
    const settings = labels[type];
    filterValueLabel.textContent = settings.label;
    filterValue.placeholder = settings.placeholder;
    filterValue.type = settings.inputType;
    filterValue.disabled = type === "all";
    filterValue.min = type === "price" || type === "stock" ? "0" : "";
    filterValue.step = type === "stock" ? "1" : type === "price" ? "0.01" : "";
    filterValue.value = "";
});

filterForm.addEventListener("submit", (event) => {
    event.preventDefault();
    const type = filterType.value;
    if (type === "all") {
        loadProducts();
        return;
    }

    const value = filterValue.value.trim();
    if (!value) {
        showMessage("Enter a value to apply this filter.", true);
        filterValue.focus();
        return;
    }
    if ((type === "price" || type === "stock") && Number(value) < 0) {
        showMessage("Filter values cannot be negative.", true);
        return;
    }

    const routes = {
        category: `/category/${encodeURIComponent(value)}`,
        brand: `/brand/${encodeURIComponent(value)}`,
        price: `/price/above/${encodeURIComponent(value)}`,
        stock: `/stock/above/${encodeURIComponent(value)}`
    };
    loadProducts(routes[type]);
});

async function deleteProduct(product) {
    if (!window.confirm(`Delete "${product.productName}" from inventory?`)) {
        return;
    }
    clearMessage();
    try {
        const response = await request(`${API}/${encodeURIComponent(product.groceryId)}`, {
            method: "DELETE"
        });
        const result = await response.text();
        if (result.toLowerCase().includes("error")) {
            throw new Error(result);
        }
        const refreshed = await loadProducts();
        if (refreshed) {
            showMessage("Product deleted successfully.");
        } else {
            showMessage("The product was deleted, but the list could not be refreshed.", true);
        }
    } catch (error) {
        showMessage(`Could not delete product. ${error.message}`, true);
    }
}

loadProducts();