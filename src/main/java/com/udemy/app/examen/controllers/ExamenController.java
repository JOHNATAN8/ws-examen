package com.udemy.app.examen.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.udemy.app.commons.alumnos.models.entity.Alumno;
import com.udemy.app.commons.controllers.CommonController;
import com.udemy.app.examen.models.entity.Examen;
import com.udemy.app.examen.services.ExamenService;

@RestController
public class ExamenController extends CommonController<Examen, ExamenService>{
		
	@PutMapping("/{id}")
	public  ResponseEntity<?> editar(@RequestBody Examen curso, @PathVariable Long id) {
		Optional<Examen> o = this.service.findById(id);
		
		if(o.isEmpty()) {
			return ResponseEntity.notFound().build();
		}
		
		Examen cursoDb = o.get();
		cursoDb.setNombre(curso.getNombre());
		return ResponseEntity.status(HttpStatus.CREATED).body(this.service.save(cursoDb));
	}
	
	@PutMapping("/{id}/asignar-alumnos")
	public  ResponseEntity<?> asignarAlumnos(@RequestBody List<Alumno> alumnos, @PathVariable Long id) {
		Optional<Examen> o = this.service.findById(id);
		
		if(o.isEmpty()) {
			return ResponseEntity.notFound().build();
		}
		
		Examen cursoDb = o.get();
		alumnos.forEach(a -> {
			cursoDb.addAlumno(a);
		});
		return ResponseEntity.status(HttpStatus.CREATED).body(this.service.save(cursoDb));
	}
	
	@PutMapping("/{id}/eliminar-alumno")
	public  ResponseEntity<?> eliminarAlumno(@RequestBody Alumno alumno, @PathVariable Long id) {
		Optional<Examen> o = this.service.findById(id);
		
		if(o.isEmpty()) {
			return ResponseEntity.notFound().build();
		}
		
		Examen cursoDb = o.get();
		cursoDb.removeAlumno(alumno);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(this.service.save(cursoDb));
	}
	
	@GetMapping("/alumno/{id}")
	public  ResponseEntity<?> buscarPorAlumnoId(@RequestBody Alumno alumno, @PathVariable Long id) {
		Examen curso = this.service.findCursoByAlumnoId(id);
		return ResponseEntity.ok(curso);
	}

}
