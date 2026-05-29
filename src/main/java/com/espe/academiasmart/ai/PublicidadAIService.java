package com.espe.academiasmart.ai;

import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface PublicidadAIService {

    @UserMessage("""
            Redacta una frase publicitaria de maximo 100 caracteres para vender un curso de {{tema}} dirigido a {{audiencia}}.
            """)
    String crearPublicidad(
            @V("tema") String tema,
            @V("audiencia") String audiencia
    );
}
