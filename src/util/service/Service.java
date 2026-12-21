package util.service;

import util.input.update.UpdateFieldData;
import util.result.Result;

public interface Service<C> {

    Result create(C input);
    Result delete(int id);
    Result update(UpdateFieldData input);

}
