package com.eija.enums;

public enum ProductCategory {
    ANTIBIOTIC(1),
    ANTIHYPERTENSIVE(2),
    ANTIDIABETIC(3),
    GASTROINTESTINAL(4),
    CARDIOVASCULAR(5),
    PAINKILLER(6),
    ANTIHISTAMINE(7),
    SUPPLEMENT(8);

    final int productCategory;
    private static ProductCategory currentCategory;

    ProductCategory(int productCategory){
        this.productCategory = productCategory;
    }

    int getCategoryNumber(){
        return productCategory;
    }
    public static void setCurrentCategory(ProductCategory category) {
        currentCategory = category;
    }

    public static ProductCategory getCurrentCategory() {
        return currentCategory;
    }


    /**
     * <p>
     *     Returns the ProductCategory constant based on its index.
     * </p>
     * @param index Index of category.
     * @return Returns a ProductCategory based on index.
     * */
    public static ProductCategory getCategory(int index){
        for(ProductCategory category : ProductCategory.values()){
            if(category.getCategoryNumber() == index) return category;
        }

        return null;
    }

    /**
     * <p>
     *     This function returns product category in string format.
     * </p>
     * @param category Category to input.
     * @return A string representation of product category.
     * */
    public static String getCategoryString(ProductCategory category){
        return category.toString().charAt(0) + category.toString().substring(1).toLowerCase();
    }

    /**
     * <p>
     *     Display UI for product categories.
     *     Shows ID and product name
     * </p>
     */
    public static void showCategory() {
        System.out.println("\n+----------------------------------------+");
        System.out.println("|       🩹 MediBuddy - Categories        |");
        System.out.println("+----------------------------------------+");
        System.out.println("| ID | Product Name                      |");
        System.out.println("+----------------------------------------+");

        for(ProductCategory category : ProductCategory.values()){
            System.out.printf("| %02d | ➝ %s\n", category.getCategoryNumber(), (ProductCategory.getCategoryString(category)));
        }
    }
}
