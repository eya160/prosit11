import java.util.*;

public class Main {
    public static void main(String[] args) {
        ProductManagement pm = new ProductManagement();

        List<Product> products = new ArrayList<>();
        products.add(new Product(3, "Laptop", 1200));
        products.add(new Product(1, "Phone", 800));
        products.add(new Product(2, "Tablet", 500));


        pm.displayProducts(products, System.out::println);


        pm.displayProductsByFilter(products, p -> p.getPrix() > 700, System.out::println);


        String noms = pm.returnProductsNames(products, Product::getNom);
        System.out.println("Noms des produits: " + noms);


        Product newProduct = pm.createProduct(() -> new Product(4, "Monitor", 300));
        System.out.println("Nouveau produit: " + newProduct);


        List<Product> sorted = pm.sortProductsById(products, Comparator.comparingInt(Product::getId));
        System.out.println("Produits triés par id: " + sorted);


        pm.convertToStream(products).forEach(System.out::println);
    }
}
