package br.com.valueprojects.mock_spring;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Calendar;

import org.junit.jupiter.api.Test;
import org.mockito.InOrder;

import br.com.valueprojects.mock_spring.builder.CriadorDeJogo;
import br.com.valueprojects.mock_spring.model.*;
import br.com.valueprojects.mock_spring.service.SmsService;
import infra.SmsDao;
import infra.JogoDao;

public class FinalizaJogoComSmsTest {

    @Test
    public void deveFinalizarESalvarAntesDeEnviarSms() {
        // --- Cenário ---
        Calendar antiga = Calendar.getInstance();
        antiga.add(Calendar.DAY_OF_MONTH, -8); // jogo da semana anterior

        Jogo jogo = new CriadorDeJogo()
                .para("Corrida Maluca")
                .naData(antiga)
                .resultado(new Participante("João"), 120)
                .resultado(new Participante("Maria"), 150)
                .constroi();

        // Mocks
        JogoDao jogoDao = mock(JogoDao.class);
        SmsService smsService = mock(SmsService.class);
        SmsDao smsDao = mock(SmsDao.class);

        when(jogoDao.emAndamento()).thenReturn(Arrays.asList(jogo));

        FinalizaJogoComSms finalizador = new FinalizaJogoComSms(jogoDao, smsService, smsDao);

        // --- Ação ---
        finalizador.finaliza();

        // --- Verificações ---
        assertTrue(jogo.isFinalizado());
        assertEquals(1, finalizador.getTotalFinalizados());

        // Verifica que a busca de jogos foi chamada
        verify(jogoDao, times(1)).emAndamento();

        // Cria o verificador de ordem
        InOrder inOrder = inOrder(jogoDao, smsDao, smsService);

        // Verifica ordem correta
        inOrder.verify(jogoDao).atualiza(jogo);
        inOrder.verify(smsDao).salvar(any(Sms.class));
        inOrder.verify(smsService).enviarSms(any(Sms.class));

        // Não deve haver mais interações
        verifyNoMoreInteractions(jogoDao, smsDao, smsService);
    }

    @Test
    public void naoDeveEnviarSmsSeNaoHouverJogos() {
        JogoDao jogoDao = mock(JogoDao.class);
        SmsService smsService = mock(SmsService.class);
        SmsDao smsDao = mock(SmsDao.class);

        when(jogoDao.emAndamento()).thenReturn(Arrays.asList());

        FinalizaJogoComSms finalizador = new FinalizaJogoComSms(jogoDao, smsService, smsDao);
        finalizador.finaliza();

        // Não deve chamar sms nem salvar
        verifyNoInteractions(smsService, smsDao);
    }
}
