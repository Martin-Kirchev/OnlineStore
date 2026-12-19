package util.service;

import util.input.create.CreateInput;
import util.input.update.UpdateInput;
import util.result.Result;

public interface Service<C, U> {

    Result create(CreateInput<C> input);
    Result delete(int id);
    Result update(UpdateInput<U> input);

}
