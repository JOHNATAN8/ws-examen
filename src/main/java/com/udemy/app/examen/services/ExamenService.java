package com.udemy.app.examen.services;

import com.udemy.app.commons.services.CommonService;
import com.udemy.app.examen.models.entity.Examen;

public interface ExamenService extends CommonService<Examen> {
	
	public Examen findCursoByAlumnoId(Long id);
	
}
