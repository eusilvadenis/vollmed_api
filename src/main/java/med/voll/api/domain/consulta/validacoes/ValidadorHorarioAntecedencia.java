package med.voll.api.domain.consulta.validacoes;

import med.voll.api.domain.consulta.DadosAgendamentoConsulta;
import med.voll.api.domain.consulta.ValidacaoException;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Component
public class ValidadorHorarioAntecedencia implements ValidadorAgendamentoDeConsulta {

    public void validar(DadosAgendamentoConsulta dados){
        var agora = LocalDateTime.now();
        var consulta = dados.data();
        var diferencaEmMinutos = Duration.between(agora, consulta).toMinutes();
        if (diferencaEmMinutos < 30 ){
            throw new ValidacaoException("Consulta deve ser marcada com no minimo 30 minutos de antecedencia.");
        }
    }
}
