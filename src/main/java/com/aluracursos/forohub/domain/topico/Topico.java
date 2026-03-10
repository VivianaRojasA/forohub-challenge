package com.aluracursos.forohub.domain.topico;

import com.aluracursos.forohub.domain.usuarios.Usuario;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Table(name = "topicos")
@Entity(name = "Topico")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Topico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String mensaje;
    private LocalDateTime fechaDeCreacion;
    private Boolean status;
    private String curso;

    @ManyToOne(fetch = FetchType.LAZY) // Relación con Usuario
    @JoinColumn(name = "usuario_id") //Nombre de la columna en la tabla topicos
    private Usuario autor; //vincularlo con el usuario


    //Constructur
    public Topico(DatosRegistrarTopico datos, Usuario autor){
        this.titulo = datos.titulo();
        this.mensaje = datos.mensaje();
        this.fechaDeCreacion = LocalDateTime.now();
        this.status = true;
        this.autor = autor;
        this.curso = datos.curso();
    }

    public void actualizarInformacion(@Valid DatosActualizarTopico datos) {
        if (datos.titulo() != null){
            this.titulo = datos.titulo();
        }

        if (datos.mensaje() != null){
            this.mensaje = datos.mensaje();
        }

        if ((datos.titulo() != null) && (datos.mensaje() != null)){
            this.fechaDeCreacion = LocalDateTime.now();
        }
    }

    public void desactivar() {
        this.status = false;
    }
}
