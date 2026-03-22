📦 Cart Management API Documentation
🔹 Base URL
http://localhost:8080/cart
1️⃣ Add Item to Cart

Endpoint:

POST /add

Full URL:

http://localhost:8080/cart/add

Request Body (JSON):

{
    "name": "Dell Laptop",
    "price": 17998,
    "quantity": 14
}
2️⃣ Get All Items

Endpoint:

GET /items

Full URL:

http://localhost:8080/cart/items

Description:
Fetch all items available in the cart.

3️⃣ Update Item

Endpoint:

PUT /edit/{id}

Full URL Example:

http://localhost:8080/cart/edit/2

Request Body (JSON):

{
    "name": "MACbook",
    "price": 140000.0,
    "quantity": 8
}
4️⃣ Search Item by Name

Endpoint:

GET /search

Full URL Example:

http://localhost:8080/cart/search?name=iphone15

Description:
Search items based on the product name.

5️⃣ Delete Item

Endpoint:

DELETE /delete/{id}

Full URL Example:

http://localhost:8080/cart/delete/3

Description:
Deletes the item with the given ID.
