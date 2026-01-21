package com.udemy.app.examen.models.repository;


import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.udemy.app.examen.models.entity.Examen;

public interface ExamenRepository extends CrudRepository<Examen, Long> {

	@Query("select c from Curso c join fetch c.alumnos a where a.id=?1")
	public Examen findCursoByAlumnoId(Long id);

}
