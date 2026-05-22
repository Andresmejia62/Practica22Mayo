package ni.edu.uam.untitled.modelo;

import java.math.*;
import java.time.*;

import javax.persistence.*;

import org.openxava.annotations.*;
import org.openxava.model.*;

import lombok.*;



@Entity @Getter @Setter
public class Estudiante extends Identifiable {
	
	@Column(length=50) @Required
	private String nombre;
	
	private String apellido;
	
	private LocalDate fechaNacimiento;

	@Override
	public String toString(){
		return super.toString();
	}
	
}
