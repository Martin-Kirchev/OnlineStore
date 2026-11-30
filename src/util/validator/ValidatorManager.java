package util.validator;

import util.entity.BaseEntity;

public class ValidatorManager<T extends BaseEntity> {

    private BaseValidator<T> validator;


    public void setValidator(BaseValidator<T> validator) {
        this.validator = validator;
    }

    public void validate(T instance) {
        validator.validate(instance);
    }

    public boolean isNull() {
        return this.validator == null;
    }

}
