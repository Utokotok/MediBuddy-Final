package com.eija.enums;

public enum ProductType {
    OTC(0),
    PRESCRIPTION(1);

    final int type;

    ProductType(int type){
        this.type = type;
    }

    /**
     * <p>
     *     Returns a product type based on an integer.
     * </p>
     * @param type Must be an integer 0 or 1.
     * @return Returns a ProductType, type 1 = OTC, type 2 = PRESCRIPTION.
     * */
    public static ProductType getType(int type){
        if(type == 0) return OTC;
        return PRESCRIPTION;
    }

    public static ProductType getTypeByPrompt(int type){
        if(type == 1) return OTC;
        return PRESCRIPTION;
    }

}
