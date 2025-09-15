package mx.examen.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "unidadaprendizaje", schema = "sauap")
public class UnidadAprendizaje {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "Nombre")
    private String nombre;

    @Column(name = "HrsClase")
    private Integer hrsClase;

    @Column(name = "HrsTaller")
    private Integer hrsTaller;

    @Column(name = "HrsLab")
    private Integer hrsLab;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Integer getHrsClase() { return hrsClase; }
    public void setHrsClase(Integer hrsClase) { this.hrsClase = hrsClase; }

    public Integer getHrsTaller() { return hrsTaller; }
    public void setHrsTaller(Integer hrsTaller) { this.hrsTaller = hrsTaller; }

    public Integer getHrsLab() { return hrsLab; }
    public void setHrsLab(Integer hrsLab) { this.hrsLab = hrsLab; }
}
