package util.service;

import util.entity.BaseEntity;
import util.input.create.CreateInput;
import util.input.update.UpdateInput;
import util.repository.BaseRepository;
import util.result.Result;
import util.result.ResultState;
import util.validator.Validator;

public abstract class BaseService<T extends BaseEntity, C, U> implements Service<C, U> {

    private final BaseRepository<T> repository;
    private final Validator<T> validator;

    protected BaseService(BaseRepository<T> repository, Validator<T> validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Override
    public Result create(CreateInput<C> input) {

        if (input == null || input.getData() == null)
            return Result.failed("Create input is required.");

        T instance = createInstance(input.getData());
        if (instance == null)
            return Result.failed("Could not create instance from input.");

        Result result;

        result = validateAndCheckUnique(instance);
        if (result.getState() == ResultState.FAILED)
            return result;

        result = validateRelatedReferences(instance, input.getData());
        if (result.getState() == ResultState.FAILED)
            return result;

        repository.add(instance);

        result = addRelatedInformation(instance, input.getData());
        if (result.getState() == ResultState.FAILED) {

            repository.remove(instance);
            return result;
        }

        return Result.successful("Instance created successfully.");
    }

    @Override
    public Result delete(int id) {

        T instance = repository.findByID(id);
        if (instance == null)
            return Result.failed("Instance was not found.");

        Result result = deleteRelatedInformation(instance);
        if (result.getState() == ResultState.FAILED)
            return result;

        repository.remove(instance);

        return Result.successful("Instance deleted successfully.");
    }

    @Override
    public Result update(UpdateInput<U> input) {

        if (input == null || input.getChanges() == null)
            return Result.failed("Update input is required.");

        T instance = repository.findByID(input.getID());
        if (instance == null)
            return Result.failed("Instance was not found.");

        return updateInstance(instance, input.getChanges());
    }

    protected Result validateAndCheckUnique(T instance) {

        if (!validator.validate(instance))
            return Result.failed("Invalid data.");

        if (!repository.isUnique(instance))
            return Result.failed("Instance already exists.");

        return Result.successful("Instance is valid and unique");
    }

    protected abstract T createInstance(C data);

    protected abstract Result validateRelatedReferences(T instance, C data);

    protected abstract Result addRelatedInformation(T instance, C data);

    protected abstract Result deleteRelatedInformation(T instance);

    protected abstract Result updateInstance(T instance, U changes);

    protected T findByID(int id) {
        return repository.findByID(id);
    }

}
