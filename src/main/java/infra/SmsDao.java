package infra;

import br.com.valueprojects.mock_spring.model.Sms;
import java.util.ArrayList;
import java.util.List;

// DAO para armazenar SMS enviados
public class SmsDao {

    private List<Sms> historico = new ArrayList<>();

    public void salvar(Sms sms) {
        historico.add(sms);
        System.out.println("💾 SMS salvo no histórico: " + sms.toString());
    }

    public List<Sms> getHistorico() {
        return historico;
    }
}
