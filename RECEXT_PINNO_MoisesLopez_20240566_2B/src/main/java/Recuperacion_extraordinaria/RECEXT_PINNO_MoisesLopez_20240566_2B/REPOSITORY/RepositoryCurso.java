package Recuperacion_extraordinaria.RECEXT_PINNO_MoisesLopez_20240566_2B.REPOSITORY;

import Recuperacion_extraordinaria.RECEXT_PINNO_MoisesLopez_20240566_2B.ENTITY.EntityCurso;

import java.util.List;
import java.util.Optional;

public interface RepositoryCurso {
    List<EntityCurso> findAll();

    EntityCurso save(EntityCurso entit);

    Optional<Object> findById(Long id);

    void deletById(Long id);
}
