package med.voll.api.domain.consulta;

import java.time.LocalDateTime;

public record DadosCancelamentoConsulta(
        Long id,
        MotivoCancelamento motivoCancelamento,
        LocalDateTime data
) {
}
