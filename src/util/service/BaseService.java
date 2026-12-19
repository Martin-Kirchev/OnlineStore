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

        T entity = createEntity(input.getData());
        if (entity == null)
            return Result.failed("Could not create entity from input.");

        Result result;

        result = validateAndCheckUnique(entity);
        if (result.getState() == ResultState.FAILED)
            return result;

        result = validateRelatedReferences(entity, input.getData());
        if (result.getState() == ResultState.FAILED)
            return result;

        repository.add(entity);

        result = addRelatedInformation(entity, input.getData());
        if (result.getState() == ResultState.FAILED) {

            repository.remove(entity);
            return result;
        }

        return Result.successful("Entity created successfully.");
    }

    @Override
    public Result delete(int id) {

        T entity = repository.findByID(id);
        if (entity == null)
            return Result.failed("Entity was not found.");

        Result result;

        result = deleteRelatedInformation(entity);
        if (result.getState() == ResultState.FAILED)
            return result;

        repository.remove(entity);

        return Result.successful("Entity deleted successfully.");
    }

    @Override
    public Result update(UpdateInput<U> input) {

        if (input == null || input.getChanges() == null)
            return Result.failed("Update input is required.");

        T entity = repository.findByID(input.getID());
        if (entity == null)
            return Result.failed("Entity was not found.");

        return updateEntity(entity, input.getChanges());
    }

    protected Result validateAndCheckUnique(T entity) {

        if (!validator.validate(entity))
            return Result.failed("Invalid data.");

        if (!repository.isUnique(entity))
            return Result.failed("Entity already exists.");

        return Result.successful("Entity is valid and unique");
    }

    protected abstract T createEntity(C data);

    protected abstract Result validateRelatedReferences(T entity, C data);

    protected abstract Result addRelatedInformation(T entity, C data);

    protected abstract Result deleteRelatedInformation(T entity);

    protected abstract Result updateEntity(T entity, U changes);

    protected T findByID(int id) {
        return repository.findByID(id);
    }

}
