package com.aluracursos.forohub.domain.topico;

import java.time.LocalDateTime;
import java.time.ZoneId;

public record DatosDetalleTopico(
        Long id,
        String titulo,
        String mensaje,
        String curso,
        LocalDateTime fechaDeCreacion
) {
    public DatosDetalleTopico (Topico topico){
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getCurso(),
                topico.getFechaDeCreacion()
                        .atZone(ZoneId.of("America/Santiago")).toLocalDateTime()
        );
    }
}
