package category;

import util.validator.BaseValidator;
import util.list.RegexList;

public class CategoryValidator extends BaseValidator<Category> {

    @Override
    public boolean validate(Category category) {

        return isNotNull(category) &&
                validateField(category.getId())  &&
                validateField(category.getName(), RegexList.baseName);
    }
}
