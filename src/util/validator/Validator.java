package util.validator;

import util.entity.BaseEntity;

public interface Validator<T extends BaseEntity> {

    boolean validate(T instance);

}
