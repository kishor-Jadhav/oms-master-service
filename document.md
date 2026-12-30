# Master Service Domain Document

This module manages stable master data for the hotel Order Management System. Transactional operations such as order creation, kitchen processing, payment execution, and stock movement should remain in their respective services.

## Common Columns

The following columns should be included in most master entities:

| Column | Suggested type | Description |
|---|---|---|
| `id` | `BIGINT` | Primary key |
| `status` | `VARCHAR(30)` or enum | Active/inactive or domain-specific status |
| `created_at` | `TIMESTAMP` | Creation timestamp |
| `updated_at` | `TIMESTAMP` | Last update timestamp |
| `created_by` | `BIGINT` | User who created the record |
| `updated_by` | `BIGINT` | User who last updated the record |

Use unique constraints on business codes such as `item_code`, `category_code`, and `table_number` where appropriate.

## Core Entities

### 1. InventoryItem

Stores raw materials, beverages, packaging, and other stock items.

| Column | Suggested type | Description |
|---|---|---|
| `id` | `BIGINT` | Primary key |
| `item_code` | `VARCHAR(50)` | Unique inventory code |
| `item_name` | `VARCHAR(150)` | Item name |
| `description` | `VARCHAR(500)` | Item description |
| `category_id` | `BIGINT` | FK to `inventory_category.id` |
| `unit_id` | `BIGINT` | FK to `unit_of_measure.id` |
| `supplier_id` | `BIGINT` | FK to `supplier.id` |
| `current_quantity` | `DECIMAL(12,3)` | Current quantity |
| `minimum_stock_level` | `DECIMAL(12,3)` | Minimum stock level |
| `maximum_stock_level` | `DECIMAL(12,3)` | Maximum stock level |
| `reorder_level` | `DECIMAL(12,3)` | Quantity at which reordering starts |
| `cost_price` | `DECIMAL(12,2)` | Purchase cost per unit |
| `is_perishable` | `BOOLEAN` | Whether the item can expire |
| `expiry_tracking_required` | `BOOLEAN` | Whether expiry dates must be tracked |
| `status` | `VARCHAR(30)` | Active/inactive status |
| `created_at` | `TIMESTAMP` | Creation timestamp |
| `updated_at` | `TIMESTAMP` | Last update timestamp |

### 2. InventoryCategory

Classifies inventory items.

| Column | Suggested type | Description |
|---|---|---|
| `id` | `BIGINT` | Primary key |
| `category_code` | `VARCHAR(50)` | Unique category code |
| `category_name` | `VARCHAR(100)` | Category name |
| `description` | `VARCHAR(500)` | Category description |
| `parent_category_id` | `BIGINT` | Optional self-reference for subcategories |
| `status` | `VARCHAR(30)` | Active/inactive status |
| `created_at` | `TIMESTAMP` | Creation timestamp |
| `updated_at` | `TIMESTAMP` | Last update timestamp |

Examples: Food, Beverage, Cleaning Material, and Packaging.

### 3. UnitOfMeasure

Defines units used for inventory and recipes.

| Column | Suggested type | Description |
|---|---|---|
| `id` | `BIGINT` | Primary key |
| `unit_code` | `VARCHAR(30)` | Unique unit code |
| `unit_name` | `VARCHAR(50)` | Unit name |
| `symbol` | `VARCHAR(10)` | Display symbol such as kg or L |
| `unit_type` | `VARCHAR(30)` | Weight, volume, or count |
| `conversion_factor` | `DECIMAL(12,6)` | Conversion to the base unit |
| `status` | `VARCHAR(30)` | Active/inactive status |
| `created_at` | `TIMESTAMP` | Creation timestamp |
| `updated_at` | `TIMESTAMP` | Last update timestamp |

Examples: kilogram, gram, liter, milliliter, bottle, and piece.

### 4. RestaurantTable

Stores tables available for dine-in orders.

| Column | Suggested type | Description |
|---|---|---|
| `id` | `BIGINT` | Primary key |
| `table_number` | `VARCHAR(30)` | Unique table number |
| `table_name` | `VARCHAR(100)` | Optional display name |
| `section_id` | `BIGINT` | FK to `restaurant_section.id` |
| `floor_number` | `INT` | Floor or level |
| `capacity` | `INT` | Maximum seating capacity |
| `shape` | `VARCHAR(30)` | Round, square, rectangular, etc. |
| `position_x` | `DECIMAL(10,2)` | Optional layout position |
| `position_y` | `DECIMAL(10,2)` | Optional layout position |
| `status` | `VARCHAR(30)` | Available, occupied, reserved, or out of service |
| `created_at` | `TIMESTAMP` | Creation timestamp |
| `updated_at` | `TIMESTAMP` | Last update timestamp |

### 5. RestaurantSection

Groups tables by restaurant area.

| Column | Suggested type | Description |
|---|---|---|
| `id` | `BIGINT` | Primary key |
| `section_code` | `VARCHAR(50)` | Unique section code |
| `section_name` | `VARCHAR(100)` | Section name |
| `description` | `VARCHAR(500)` | Section description |
| `floor_number` | `INT` | Floor or level |
| `capacity` | `INT` | Total seating capacity |
| `status` | `VARCHAR(30)` | Active/inactive status |
| `created_at` | `TIMESTAMP` | Creation timestamp |
| `updated_at` | `TIMESTAMP` | Last update timestamp |

Examples: Indoor, Outdoor, Rooftop, and Bar.

### 6. MenuCategory

Groups menu items for display and ordering.

| Column | Suggested type | Description |
|---|---|---|
| `id` | `BIGINT` | Primary key |
| `category_code` | `VARCHAR(50)` | Unique menu category code |
| `category_name` | `VARCHAR(100)` | Category name |
| `description` | `VARCHAR(500)` | Category description |
| `display_order` | `INT` | Ordering in the menu |
| `image_url` | `VARCHAR(500)` | Optional category image |
| `status` | `VARCHAR(30)` | Active/inactive status |
| `created_at` | `TIMESTAMP` | Creation timestamp |
| `updated_at` | `TIMESTAMP` | Last update timestamp |

### 7. MenuItem

Stores food and beverage items that customers can order.

| Column | Suggested type | Description |
|---|---|---|
| `id` | `BIGINT` | Primary key |
| `item_code` | `VARCHAR(50)` | Unique menu item code |
| `item_name` | `VARCHAR(150)` | Menu item name |
| `description` | `VARCHAR(1000)` | Menu item description |
| `category_id` | `BIGINT` | FK to `menu_category.id` |
| `base_price` | `DECIMAL(12,2)` | Standard selling price |
| `takeaway_price` | `DECIMAL(12,2)` | Takeaway price |
| `delivery_price` | `DECIMAL(12,2)` | Delivery price |
| `room_service_price` | `DECIMAL(12,2)` | Room-service price |
| `tax_id` | `BIGINT` | FK to `tax.id` |
| `preparation_time_minutes` | `INT` | Expected preparation duration |
| `image_url` | `VARCHAR(500)` | Optional item image |
| `is_vegetarian` | `BOOLEAN` | Vegetarian flag |
| `is_vegan` | `BOOLEAN` | Vegan flag |
| `is_available` | `BOOLEAN` | Currently available for ordering |
| `status` | `VARCHAR(30)` | Active/inactive status |
| `created_at` | `TIMESTAMP` | Creation timestamp |
| `updated_at` | `TIMESTAMP` | Last update timestamp |

### 8. MenuItemIngredient

Maps menu items to the inventory consumed by their recipes.

| Column | Suggested type | Description |
|---|---|---|
| `id` | `BIGINT` | Primary key |
| `menu_item_id` | `BIGINT` | FK to `menu_item.id` |
| `inventory_item_id` | `BIGINT` | FK to `inventory_item.id` |
| `quantity_required` | `DECIMAL(12,3)` | Quantity required for one menu item |
| `unit_id` | `BIGINT` | FK to `unit_of_measure.id` |
| `is_optional` | `BOOLEAN` | Whether the ingredient is optional |
| `status` | `VARCHAR(30)` | Active/inactive status |
| `created_at` | `TIMESTAMP` | Creation timestamp |
| `updated_at` | `TIMESTAMP` | Last update timestamp |

Add a unique constraint on `menu_item_id` and `inventory_item_id`.

### 9. Tax

Defines taxes applied to menu items or orders.

| Column | Suggested type | Description |
|---|---|---|
| `id` | `BIGINT` | Primary key |
| `tax_code` | `VARCHAR(50)` | Unique tax code |
| `tax_name` | `VARCHAR(100)` | Tax name |
| `tax_percentage` | `DECIMAL(5,2)` | Tax percentage |
| `tax_type` | `VARCHAR(30)` | GST, VAT, service charge, etc. |
| `is_inclusive` | `BOOLEAN` | Whether tax is included in the price |
| `effective_from` | `DATE` | Start date |
| `effective_to` | `DATE` | Optional end date |
| `status` | `VARCHAR(30)` | Active/inactive status |
| `created_at` | `TIMESTAMP` | Creation timestamp |
| `updated_at` | `TIMESTAMP` | Last update timestamp |

## Supporting Entities

### 10. Supplier

| Column | Suggested type | Description |
|---|---|---|
| `id` | `BIGINT` | Primary key |
| `supplier_code` | `VARCHAR(50)` | Unique supplier code |
| `supplier_name` | `VARCHAR(150)` | Supplier name |
| `contact_person` | `VARCHAR(100)` | Contact person |
| `phone_number` | `VARCHAR(30)` | Phone number |
| `email` | `VARCHAR(150)` | Email address |
| `address_line1` | `VARCHAR(200)` | Address |
| `address_line2` | `VARCHAR(200)` | Optional address line |
| `city` | `VARCHAR(100)` | City |
| `state` | `VARCHAR(100)` | State |
| `country` | `VARCHAR(100)` | Country |
| `postal_code` | `VARCHAR(20)` | Postal code |
| `tax_number` | `VARCHAR(50)` | Tax registration number |
| `payment_terms` | `VARCHAR(100)` | Supplier payment terms |
| `status` | `VARCHAR(30)` | Active/inactive status |
| `created_at` | `TIMESTAMP` | Creation timestamp |
| `updated_at` | `TIMESTAMP` | Last update timestamp |

### 11. OrderType

| Column | Suggested type | Description |
|---|---|---|
| `id` | `BIGINT` | Primary key |
| `order_type_code` | `VARCHAR(50)` | Unique order type code |
| `order_type_name` | `VARCHAR(100)` | Order type name |
| `description` | `VARCHAR(500)` | Description |
| `service_charge_percentage` | `DECIMAL(5,2)` | Applicable service charge |
| `display_order` | `INT` | Display order |
| `status` | `VARCHAR(30)` | Active/inactive status |
| `created_at` | `TIMESTAMP` | Creation timestamp |
| `updated_at` | `TIMESTAMP` | Last update timestamp |

Examples: Dine-in, takeaway, delivery, and room service.

### 12. PaymentMethod

| Column | Suggested type | Description |
|---|---|---|
| `id` | `BIGINT` | Primary key |
| `payment_code` | `VARCHAR(50)` | Unique payment code |
| `payment_name` | `VARCHAR(100)` | Payment method name |
| `description` | `VARCHAR(500)` | Description |
| `requires_transaction_reference` | `BOOLEAN` | Whether a reference is required |
| `display_order` | `INT` | Display order |
| `status` | `VARCHAR(30)` | Active/inactive status |
| `created_at` | `TIMESTAMP` | Creation timestamp |
| `updated_at` | `TIMESTAMP` | Last update timestamp |

Examples: Cash, card, UPI, wallet, and bank transfer.

### 13. InventoryLocation

| Column | Suggested type | Description |
|---|---|---|
| `id` | `BIGINT` | Primary key |
| `location_code` | `VARCHAR(50)` | Unique location code |
| `location_name` | `VARCHAR(100)` | Location name |
| `description` | `VARCHAR(500)` | Description |
| `location_type` | `VARCHAR(30)` | Store, kitchen, bar, or cold storage |
| `parent_location_id` | `BIGINT` | Optional self-reference |
| `status` | `VARCHAR(30)` | Active/inactive status |
| `created_at` | `TIMESTAMP` | Creation timestamp |
| `updated_at` | `TIMESTAMP` | Last update timestamp |

### 14. Discount

| Column | Suggested type | Description |
|---|---|---|
| `id` | `BIGINT` | Primary key |
| `discount_code` | `VARCHAR(50)` | Unique discount code |
| `discount_name` | `VARCHAR(100)` | Discount name |
| `description` | `VARCHAR(500)` | Description |
| `discount_type` | `VARCHAR(30)` | Percentage or fixed amount |
| `discount_value` | `DECIMAL(12,2)` | Discount value |
| `minimum_order_amount` | `DECIMAL(12,2)` | Minimum order value |
| `maximum_discount_amount` | `DECIMAL(12,2)` | Maximum discount limit |
| `valid_from` | `TIMESTAMP` | Start date and time |
| `valid_to` | `TIMESTAMP` | End date and time |
| `usage_limit` | `INT` | Maximum number of uses |
| `applicable_order_type` | `VARCHAR(50)` | Optional order type restriction |
| `status` | `VARCHAR(30)` | Active/inactive status |
| `created_at` | `TIMESTAMP` | Creation timestamp |
| `updated_at` | `TIMESTAMP` | Last update timestamp |

## Entity Relationships

```text
InventoryItem.category_id       -> InventoryCategory.id
InventoryItem.unit_id           -> UnitOfMeasure.id
InventoryItem.supplier_id       -> Supplier.id

RestaurantTable.section_id      -> RestaurantSection.id

MenuItem.category_id            -> MenuCategory.id
MenuItem.tax_id                 -> Tax.id

MenuItemIngredient.menu_item_id      -> MenuItem.id
MenuItemIngredient.inventory_item_id -> InventoryItem.id
MenuItemIngredient.unit_id            -> UnitOfMeasure.id
```

## Recommended MVP Implementation Order

1. `InventoryCategory`
2. `UnitOfMeasure`
3. `Supplier`
4. `InventoryItem`
5. `RestaurantSection`
6. `RestaurantTable`
7. `MenuCategory`
8. `Tax`
9. `MenuItem`
10. `MenuItemIngredient`
11. `OrderType`
12. `PaymentMethod`

## Implementation Notes

- Prefer `@Enumerated(EnumType.STRING)` for controlled status and type values.
- Use `BigDecimal` for prices, tax rates, and quantities that require precision.
- Use `LocalDate` for tax effective dates and `LocalDateTime` for audit timestamps.
- Do not hard-delete master records referenced by orders; mark them inactive instead.
- Add validation for required names, positive prices, non-negative quantities, and valid date ranges.
- Keep entity relationships lazy by default and expose DTOs from controllers rather than returning JPA entities directly.
