package br.com.valueprojects.mock_spring.model;

import java.util.Calendar;
import java.util.List;

import infra.JogoDao;
import br.com.valueprojects.mock_spring.service.SmsService;
import infra.SmsDao;

public class FinalizaJogoComSms {

    private int total = 0;
    private final JogoDao jogoDao;
    private final SmsService smsService;
    private final SmsDao smsDao;

    public FinalizaJogoComSms(JogoDao jogoDao, SmsService smsService, SmsDao smsDao) {
        this.jogoDao = jogoDao;
        this.smsService = smsService;
        this.smsDao = smsDao;
    }

    public void finaliza() {
        List<Jogo> jogos = jogoDao.emAndamento();

        for (Jogo jogo : jogos) {
            if (iniciouSemanaAnterior(jogo)) {
                jogo.finaliza();                // 1. Finaliza jogo
                jogoDao.atualiza(jogo);         // 2. Salva no BD
                total++;

                Participante vencedor = getVencedor(jogo);
                if (vencedor != null) {
                    // 3. Cria SMS e envia
                    Sms sms = new Sms(vencedor.getNome(),
                            "Parabéns " + vencedor.getNome() + "! Você venceu o jogo " + jogo.getDescricao());
                    
                    smsDao.salvar(sms);        // salva histórico do SMS
                    smsService.enviarSms(sms); // envia SMS
                }
            }
        }
    }

    private boolean iniciouSemanaAnterior(Jogo jogo) {
        return diasEntre(jogo.getData(), Calendar.getInstance()) >= 7;
    }

    private int diasEntre(Calendar inicio, Calendar fim) {
        Calendar data = (Calendar) inicio.clone();
        int dias = 0;
        while (data.before(fim)) {
            data.add(Calendar.DAY_OF_MONTH, 1);
            dias++;
        }
        return dias;
    }

    private Participante getVencedor(Jogo jogo) {
        Participante vencedor = null;
        double maior = Double.MIN_VALUE;
        for (Resultado r : jogo.getResultados()) {
            if (r.getMetrica() > maior) {
                maior = r.getMetrica();
                vencedor = r.getParticipante();
            }
        }
        return vencedor;
    }

    public int getTotalFinalizados() {
        return total;
    }
}
