package com.udemy.app.examen.services.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.udemy.app.commons.services.impl.CommonServiceImpl;
import com.udemy.app.examen.models.entity.Examen;
import com.udemy.app.examen.models.repository.ExamenRepository;
import com.udemy.app.examen.services.ExamenService;

@Service
public class ExamenServiceImpl extends CommonServiceImpl<Examen, ExamenRepository> implements ExamenService {

	@Transactional(readOnly = true)
	public Examen findCursoByAlumnoId(Long id) {
		return repository.findCursoByAlumnoId(id);
	}

}
