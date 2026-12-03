package mpaz.categoriaE.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mpaz.categoriaE.model.CategoriaE;


@Repository 
public interface CategoriaERepository extends JpaRepository<CategoriaE, Long> {

}
