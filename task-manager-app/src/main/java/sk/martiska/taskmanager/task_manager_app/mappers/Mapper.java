package sk.martiska.taskmanager.task_manager_app.mappers;

public interface Mapper<A, B, C>{
    A mapFrom(B dtoInput);
    C mapTo(A entity);
    A update(A newData, A entity);

}
