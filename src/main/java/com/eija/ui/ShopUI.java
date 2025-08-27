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
    /**
     * <p>
     *     This displays the UI for the user's product type menu.
     *     The user is prompted to select 0-2.
     *     Options include: To view over the counter products, to view prescripted products,
     *     and to return to dashboard.
     * </p>
     */
    static void selectType() throws SQLException {
        while(true){
            System.out.println("\n+------------------------------------+");
            System.out.println("|      💊 MediBuddy Pharmacy 💊      |");
            System.out.println("+------------------------------------+");
            System.out.println("| 1 | Over the Counter               |");
            System.out.println("| 2 | Prescription (View Only)       |");
            System.out.println("| 0 | Return                         |");
            System.out.println("+------------------------------------+");
            int input = InputHelper.getRangedInt("➡️ Enter product type to view [0 - 2]: ", 0, 2);
            if(input == 0){
                System.out.println("--------------------------------------");
                System.out.println("🔄 Returning to dashboard...");
                return;
            }
            selectCategory(ProductType.getTypeByPrompt(input));
        }
    }

    /**
     * <p>
     *     This displays the UI of product category selection
     *     The user is prompted to select 0-9
     *     Options include: categories of the products, to show all products,
     *     and to return to the product type selection page.
     * </p>
     * @param type contains the type of the product
     * @throws SQLException if there is an error with the database, loading products, or displaying categories
     */

    private static void selectCategory(ProductType type) throws SQLException {
        while(true){
            ProductDAO.loadProducts();
            ProductCategory.showCategory();
            System.out.println("| 09 | ➝ Show all");
            System.out.println("| 00 | ➝ Return");
            System.out.println("-------------------------------------------");
            int input = InputHelper.getRangedInt("➡️ Enter product category to view [0 - 9]: ", 0, 9);

            if (input == 0) {
                System.out.println("------------------------------------------");
                System.out.println("🔄 Returning to product type selection...");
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
                System.out.println("------------------------------------------");
                System.out.println("⚠️ No products found, please select another category");
            } else {
                switch (type){
                    case ProductType.OTC -> addProduct(filteredCategoryList);
                    case ProductType.PRESCRIPTION -> viewProduct(filteredCategoryList);
                }
            }
        }
    }

    /**
     * <p>
     *     This displays the UI for adding products to cart.
     *     User is prompted to select 0 and 1 after selecting a product.
     *     Choices include: add to cart and to return to product selection.
     * </p>
     * @param productList list of products for user to select
     * @throws SQLException if there is an error with the database or product transaction
     */
    private static void addProduct(ArrayList<Product> productList) throws SQLException {
        while(true){
            ProductDAO.loadProducts();
            ProductServices.showShortProducts(productList);
            System.out.println("----------------------------------------------------------");
            System.out.println("| 0 | Return                                             |");
            System.out.println("----------------------------------------------------------");

            ArrayList<Integer> idList = new ArrayList<>();
            for(Product product : productList){
                idList.add(product.getId());
            }

            int selectedId = InputHelper.getValidProductId("➡️ Enter product ID: ", idList);
            if(selectedId == 0){
                System.out.println("----------------------------------------------------------");
                System.out.println("🔄 Returning to category selection...");
                return;
            }

            System.out.println("\n+----------------------------------------+");
            System.out.print("         📝 Product Description 📝         ");
            ProductServices.showFullDescription(ProductCatalog.getProductsList().get(selectedId - 1));
            System.out.println("| 1 | Add to cart");
            System.out.println("| 0 | Return");
            System.out.println("------------------------------------------");
            int input = InputHelper.getRangedInt("➡️ Enter desired action [0 - 1]: ", 0, 1);

            if(input == 1){
                if(ProductCatalog.getProductsList().get(selectedId - 1).getStocks() == 0){
                    System.out.println("🔄 Item out of stocks, returning...");
                    continue;
                }
                CartServices.addToCart(ProductCatalog.getProductsList().get(selectedId - 1));
            } else{
                System.out.println("🔄 Returning to product selection...");
            }
        }
    }

    /**
     * <p>
     *     This displays the UI for the product's information
     * </p>
     * @param productList the list of products ready for viewing
     */
    private static void viewProduct(ArrayList<Product> productList) throws SQLException {
        while(true){
            ProductServices.showShortProducts(productList);

            System.out.println("----------------------------------------------------------");
            System.out.println("| 0 | Return");
            System.out.println("----------------------------------------------------------");

            ArrayList<Integer> idList = new ArrayList<>();
            for(Product product : productList){
                idList.add(product.getId());
            }

            int selectedId = InputHelper.getValidProductId("➡️ Enter product ID: ", idList);
            if(selectedId == 0){
                System.out.println("------------------------------------------");
                System.out.println("🔄 Returning to category selection...");
                return;
            }
            System.out.println("\n+----------------------------------------+");
            System.out.println("         📝 Product Description 📝        ");
            ProductServices.showFullDescription(ProductCatalog.getProductsList().get(selectedId - 1));
            System.out.println("| 0 | Return");
            System.out.println("------------------------------------------");
            int input = InputHelper.getZero("➡️ Select 0 to return: ");
            if(input == 0){
                System.out.println("------------------------------------------");
                System.out.println("🔄 Returning to product selection...");
            }
        }
    }
}
