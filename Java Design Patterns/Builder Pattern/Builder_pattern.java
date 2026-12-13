class Product {

    private final String name;
    private final double price;
    private final String color;
    private final String material;
    private final String brand;

    private Product(Builder builder) {

        this.name = builder.name;
        this.price = builder.price;
        this.color = builder.color;
        this.material = builder.material;
        this.brand = builder.brand;
    }

    public void displayDetails() {

        System.out.println("Name: " + this.name);
        System.out.println("Price: " + this.price);
        System.out.println("Color: " + this.color);
        System.out.println("Material: " + this.material);
        System.out.println("Brand: " + this.brand);
    }

    public static class Builder {

        private final String name;
        private final double price;
        private String color;
        private String material;
        private String brand;

        public Builder(String name, double price) {

            this.name = name;
            this.price = price;
        }

        public Builder color(String color) {

            this.color = color;
            return this;
        }

        public Builder material(String material) {

            this.material = material;
            return this;
        }

        public Builder brand(String brand){

            this.brand = brand;
            return this;
        }

        public Product build() {

            // Validate product name
            if (this.name == null || this.name.isBlank()) {
                throw new IllegalArgumentException("Invalid Product Name");
            }
        
            // Validate product price
            if (this.price <= 0 || !Double.isFinite(this.price)) {
                throw new IllegalArgumentException("Invalid Product Price");
            }
        
            // Create Product only after successful validation
            return new Product(this);
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Product p1 = new Product.Builder("Sofa", 2500)
            .color("Grey")
            .material("Fabric")
            .brand("Ultra")
            .build();

        p1.displayDetails();
    }
}