package dao;

import java.util.List;

// 👇 ici on ajoute <T> après le nom de l’interface
public interface IDao<T> {
    boolean create(T o);
    boolean delete(T o);
    boolean update(T o);
    T findById(int id);
    List<T> findAll();
}
