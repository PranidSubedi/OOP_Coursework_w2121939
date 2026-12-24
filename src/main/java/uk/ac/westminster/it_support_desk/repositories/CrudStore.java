package uk.ac.westminster.it_support_desk.repositories;
import java.util.List;
import java.util.Optional;

public interface CrudStore <T, ID> {
    List<T> findAll();
    Optional<T> findById(ID id);
    T save(T t);
    void delete(ID id);
}
