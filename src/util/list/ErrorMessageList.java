package util.list;

public class ErrorMessageList {

    /* General */

    public static String repositoryAddFailed(String className, int entityID) {
        return String.format("%s repository couldn't add %s (ID: %d) !", className, className, entityID);
    }

    public static String repositoryRemoveFailed(String className, int entityID) {
        return String.format("%s repository couldn't remove %s (ID: %d) !", className, className, entityID);
    }

    public static String fieldNotUnique(String className, String fieldName, String value) {
        return String.format("%s with %s: %s already exists! This field must be unique!", className, fieldName, value);
    }

    public static String fieldNotFound(String className, String fieldName) {
        return String.format("%s information couldn't be update, because field: %s was not found!", className, fieldName);
    }



    /* User */

    public static String addNotPossible(String addedClassName, String className, int ID) {
        return String.format("%s failed to be added to %s (ID: %d)!", addedClassName, className, ID);
    }

    public static String removeNotPossible(String addedClassName, String className, int ID) {
        return String.format("%s failed to be removed from %s (ID: %d)!", addedClassName, className, ID);
    }


    /* Role */

    /* Product */

    public static String productVariantHasAttribute(int variantID, int productID, int attributeID) {
        return String.format("Product variant (ID: %d) for Product (ID: %d) already has this attribute (ID: %d)!", productID, productID, attributeID);
    }

    public static String productVariantNotUnique(int productID) {
        return String.format("A product variant, for Product (ID: %d) with this data already exists!", productID);
    }

    /* Payment */

    /* Order */

    /* Category */

}
