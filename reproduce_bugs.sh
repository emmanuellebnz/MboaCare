#!/bin/bash

BASE_URL="http://localhost:8080/api/v1/categories"

echo "1. Adding a category..."
curl -X POST "$BASE_URL/add_categories" \
     -H "Content-Type: application/json" \
     -d '{"name": "Electronics", "description": "Gadgets and devices"}'
echo -e "\n"

echo "2. Getting all categories (checking if name/description were saved)..."
ALL_CATS=$(curl -s "$BASE_URL/get_all_categories")
echo "$ALL_CATS"
echo -e "\n"

# Extract ID from the first category if exists
ID=$(echo "$ALL_CATS" | grep -o '"idCategory":"[^"]*"' | head -1 | cut -d'"' -f4)

if [ -z "$ID" ]; then
  echo "No category found, cannot proceed with update/delete tests."
  exit 1
fi

echo "Found Category ID: $ID"

echo "3. Testing getCategoryById (Expected: Single object, Actual: List of all objects reported as bug)..."
curl -s "$BASE_URL/get_all_category/$ID"
echo -e "\n"

echo "4. Testing updateCategory (Expected: Success, Actual: Failure due to arg swap)..."
# Note: The path has a typo in controller: /update_category{idCategry}
# And the code expects param 'category' (name) but it's not a request body, it's a request param?
# Controller: updateCategory(@PathVariable String idCategory, String category)
# 'String category' without annotation implies RequestParam.
curl -X PUT "$BASE_URL/update_category/$ID?category=UpdatedElectronics"
echo -e "\n"

echo "5. Checking if update worked..."
curl -s "$BASE_URL/get_all_category/$ID"
echo -e "\n"

echo "6. Testing deleteCategory..."
curl -X DELETE "$BASE_URL/delete_category/$ID"
echo -e "\n"

echo "7. Verify deletion..."
curl -s "$BASE_URL/get_all_categories"
echo -e "\n"

PRODUCT_URL="http://localhost:8080/api/v1/products"

echo "7b. Creating a category for product..."
curl -X POST "$BASE_URL/add_categories" \
     -H "Content-Type: application/json" \
     -d '{"name": "Computers", "description": "Laptops and Desktops"}'
echo -e "\n"

echo "8. Adding a product..."
curl -X POST "$PRODUCT_URL/add" \
     -H "Content-Type: application/json" \
     -d '{"name": "Laptop", "description": "High-performance laptop", "price": 1200.00}'
echo -e "\n"

echo "9. Getting all products..."
ALL_PRODS=$(curl -s "$PRODUCT_URL/get_all_products")
echo "$ALL_PRODS"
echo -e "\n"

PID=$(echo "$ALL_PRODS" | grep -o '"productId":"[^"]*"' | head -1 | cut -d'"' -f4)

if [ -z "$PID" ]; then
    echo "Product ID not found. Cannot proceed with Product update/delete."
    exit 1
fi

echo "Found Product ID: $PID"

echo "10. Testing getProductById..."
curl -s "$PRODUCT_URL/get_product/$PID"
echo -e "\n"

echo "11. Testing updateProduct..."
# Update data using JSON body as expected by controller
curl -X PATCH "$PRODUCT_URL/update_product/$PID" \
     -H "Content-Type: application/json" \
     -d '{"name": "Gaming Laptop", "description": "Ultra fast", "price": 1500.00}'
echo -e "\n"

echo "12. Checking if update worked..."
curl -s "$PRODUCT_URL/get_product/$PID"
echo -e "\n"

echo "13. Testing deleteProduct..."
curl -X DELETE "$PRODUCT_URL/delete_by_id/$PID"
echo -e "\n"

echo "14. Verify deletion..."
curl -s "$PRODUCT_URL/get_all_products"
echo -e "\n"

