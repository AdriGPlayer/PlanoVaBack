package planova.models;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Plantilla de empleado
 */

@Entity
@Table(name = "empleados")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmpleadoModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Atributos de login
    @Column(name = "username")
    private String username;
    @Column(name = "email")
    private String email;
    @Column(name = "password")
    private String password;

    // Atributos personales
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "apellido_materno")
    private String apellidoMaterno;
    @Column(name = "apellido_paterno")
    private String apellidoPaterno;
    @Column(name = "telefono")
    private String telefono;
    @Column(name = "direccion")
    private String direccion;
    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;
    @Column(name = "curp")
    private String curp;
    @Column(name = "rfc")
    private String rfc;

    // Atributos laborales
    @Column(name = "no_empleado")
    private Long noEmpleado;
    @Column(name = "puesto")
    private String puesto;
    @Column(name = "tipo_usuario")
    @Enumerated(EnumType.STRING)
    private UserType tipoUsuario;
    @Column(name = "salario")
    private Double salario;
    @Column(name = "activo")
    private boolean activo;
}