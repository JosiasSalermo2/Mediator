import java.util.HashMap;
import java.util.Map;

public class CoordenadorCrise {

    private static CoordenadorCrise instancia = new CoordenadorCrise();

    private CoordenadorCrise(){

    }

    public static CoordenadorCrise getInstancia(){
        return instancia;
    }

    public String receberSolicitacaoViolencia(String descricao){
        return "O Coordenador de Crise recebeu a solicitação.\n" +
                "Os setores responderam conforme mensagem a seguir.\n" +
                ">>" + Equipe.getInstancia().atenderViolencia(descricao);
    }

    public String receberSolicitacaoSaude(String descricao){
        return "O Coordenador de Crise recebeu a solicitação.\n" +
                "Os setores responderam conforme mensagem a seguir.\n" +
                ">>" + Equipe.getInstancia().atenderSaude(descricao);
    }

    public String receberSolicitacaoPsicologia(String descricao){
        return "O Coordenador de Crise recebeu a solicitação.\n" +
                "Os setores responderam conforme mensagem a seguir.\n" +
                ">>" + Equipe.getInstancia().atenderPsicologia(descricao);
    }
}
