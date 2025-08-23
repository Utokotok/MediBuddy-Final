package com.eija.ui;

import com.eija.dao.ProductDAO;
import com.eija.enums.ProductCategory;
import com.eija.enums.ProductType;
import com.eija.models.cart.CartServices;
import com.eija.models.product.Product;
import com.eija.models.product.ProductCatalog;
import com.eija.models.product.ProductServices;
import com.eija.utilities.InputHelper;

import java.sql.SQLException;
import java.util.ArrayList;

public class ShopUI {
    static void selectType() throws SQLException {
        while(true){
            System.out.println("==========================================");
            System.out.println("         \uD83C\uDFE5 MediBuddy - Products Type");
            System.out.println("==========================================");
            System.out.println("[1] Over the counter [1]");
            System.out.println("[2] Prescription - View only [2]");
            System.out.println("[0] Return [0]");
            int input = InputHelper.getRangedInt("➤ Enter product type to view [1 - 3]: ", 0, 2);
            if(input == 0){
                System.out.println("==========================================");
                System.out.println("Returning to dashboard...");
                return;
            }
            selectCategory(ProductType.getTypeByPrompt(input));
        }
    }

    private static void selectCategory(ProductType type) throws SQLException {
        while(true){
            ProductDAO.loadProducts();
            System.out.println("==========================================");
            System.out.println("         \uD83C\uDFE5 MediBuddy - Products Category");
            System.out.println("==========================================");
            ProductCategory.showCategory();
            System.out.println("[9] Show all [9]");
            System.out.println("[0] Return [0]");

            int input = InputHelper.getRangedInt("➤ Enter product category to view [0 - 9]: ", 0, 9);

            if (input == 0) {
                System.out.println("Returning to product type selection...");
                return;
            }

            ArrayList<Product> filteredCategoryList;
            ArrayList<Product> filteredTypeList = ProductServices.filterType(type);

            if(input == 9){
                filteredCategoryList = filteredTypeList;
            } else{
                filteredCategoryList = ProductServices.filterCategory(filteredTypeList, ProductCategory.getCategory(input));
            }

            if(filteredCategoryList == null) {
                System.out.println("No products found, please select another category");
            } else {
                switch (type){
                    case ProductType.OTC -> addProduct(filteredCategoryList);
                    case ProductType.PRESCRIPTION -> viewProduct(filteredCategoryList);
                }
            }
        }
    }

    private static void addProduct(ArrayList<Product> productList) throws SQLException {
        while(true){
            ProductServices.showShortProducts(productList);
            System.out.println("[0] Return [0]");
            System.out.println("==========================================");

            ArrayList<Integer> idList = new ArrayList<>();
            for(Product product : productList){
                idList.add(product.getId());
            }

            int selectedId = InputHelper.getValidProductId("➤ Enter product ID: ", idList);
            if(selectedId == 0){
                System.out.println("Returning to category selection...");
                return;
            }

            System.out.println("==========================================");
            System.out.printf("         \uD83C\uDFE5 MediBuddy - %s Description\n", ProductCatalog.getProductsList().get(selectedId - 1).getName());
            System.out.println("==========================================");
            ProductServices.showFullDescription(ProductCatalog.getProductsList().get(selectedId - 1));
            System.out.println("[1] Add to cart [1]");
            System.out.println("[0] Return [0]");
            int input = InputHelper.getRangedInt("➤ Enter desired action [1 - 2]: ", 0, 1);

            if(input == 1){
                if(ProductCatalog.getProductsList().get(selectedId - 1).getStocks() == 0){
                    System.out.println("Item out of stocks, returning...");
                    continue;
                }
                CartServices.addToCart(ProductCatalog.getProductsList().get(selectedId - 1));
            } else{
                System.out.println("Returning to product selection...");
            }
        }
    }

    private static void viewProduct(ArrayList<Product> productList){
        while(true){
            ProductServices.showShortProducts(productList);
            System.out.println("[0] Return [0]");

            ArrayList<Integer> idList = new ArrayList<>();
            for(Product product : productList){
                idList.add(product.getId());
            }

            int selectedId = InputHelper.getValidProductId("➤ Enter product ID: ", idList);
            if(selectedId == 0){
                System.out.println("Returning to category selection...");
                return;
            }
            System.out.println("==========================================");
            System.out.printf("         \uD83C\uDFE5 MediBuddy - %s Description\n", ProductCatalog.getProductsList().get(selectedId - 1));
            System.out.println("==========================================");
            ProductServices.showFullDescription(ProductCatalog.getProductsList().get(selectedId - 1));
            System.out.println("[0] Return [0]");
            int input = InputHelper.getRangedInt("➤ Select 0 to return: ", 0);
            if(input == 0){
                System.out.println("Returning to product selection...");
            }
        }
    }
}
