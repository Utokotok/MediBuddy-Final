package com.eija.models.product;

import com.eija.dao.ProductDAO;
import com.eija.enums.ProductCategory;
import com.eija.enums.ProductType;
import com.eija.ui.ShopUI;

import java.sql.SQLException;
import java.util.ArrayList;

public class ProductServices {

    public static void showFullDescription(Product product){
        System.out.println("\n+----------------------------------------+");
        System.out.println(" ➤ Name        : " + product.getName());
        System.out.println(" ➤ ID          : " + product.getId());
        System.out.printf(" ➤ Description : %s\n", product.getDescription());
        System.out.printf(" ➤ Type        : %s\n", product.getType());
        System.out.printf(" ➤ Category    : %s\n", product.getCategory());
        System.out.printf(" ➤ Price       : %.2f\n", product.getPrice());
        System.out.printf(" ➤ Stock       : %d\n", product.getStocks());
        System.out.println("------------------------------------------");
    }

    public static void showShortDescription(Product product){
        System.out.printf("| %02d | ➝ %s\n", product.getId(), product.getName());
    }

    public static void showFullProducts(ArrayList<Product> productList){
        for(Product product : productList){
            showFullDescription(product);
        }
    }

    public static void showShortProducts(ArrayList<Product> productList) throws SQLException {
        ProductCategory category = productList.getFirst().getCategory();
        System.out.println("\n+--------------------------------------------------------+");
        System.out.printf("         💉 Category of %s Products 💉              \n", category);
        System.out.println("+--------------------------------------------------------+");
        System.out.println("| ID | Product Name             | Price  | Stock         |");
        System.out.println("+--------------------------------------------------------+");

        for(Product product : productList){
            System.out.printf("| %02d | %-24s | ₱%-5s | %04d stock(s) |%n",
                    product.getId(),
                    product.getName(),
                    String.format("%05.2f", product.getPrice()),
                    product.getStocks());
        }
    }

    public static ArrayList<Product> filterType(ProductType type){
        ArrayList<Product> filteredProducts = new ArrayList<>();
        for(Product product : ProductCatalog.getProductsList()){
            if(product.getType() == type) filteredProducts.add(product);
        }
        return filteredProducts;
    }

    public static ArrayList<Product> filterCategory(ArrayList<Product> productList, ProductCategory category){
        ArrayList<Product> filteredProducts = new ArrayList<>();
        for(Product product : productList){
            if(product.getCategory() == category) filteredProducts.add(product);
        }
        if(filteredProducts.isEmpty()) return null;
        return filteredProducts;
    }
}
