CREATE TABLE shop.basket (

    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    product_id UUID REFERENCES shop.products(id),

    user_id UUID REFERENCES shop.users(id),

    quantity INTEGER NOT NULL
);