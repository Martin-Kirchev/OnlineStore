package util.validator;

import util.entity.BaseEntity;

public abstract class BaseValidator<T extends BaseEntity> implements Validator<T> {

    public abstract boolean validate(T instance);

    public boolean isNotNull(T instance) {
        return instance != null;
    }

    public boolean isNotNull(String field) {
        return field != null;
    }

    public boolean validateField(String fieldValue, String regex) {
        return isNotNull(fieldValue) && fieldValue.matches(regex);
    }

    public boolean validateField(int fieldValue) {
        return fieldValue > 0;
    }

    public boolean validateField(double fieldValue) {
        return fieldValue > 0;
    }

    public boolean validateInteger(String fieldValue) {

        if (! isNotNull(fieldValue))
            return false;

        try {

            Integer.parseInt(fieldValue);
            return true;

        } catch (NumberFormatException exception) {

            return false;
        }
    }

    public boolean validateDouble(String fieldValue) {

        if (! isNotNull(fieldValue))
            return false;

        try {

            Double.parseDouble(fieldValue);
            return true;

        } catch (NumberFormatException exception) {

            return false;
        }
    }

}
