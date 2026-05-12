public class Adolescente {
    public String solicitarAjudaViolencia(String descricao){
        return CoordenadorCrise.getInstancia().receberSolicitacaoViolencia(descricao);
    }

    public String solicitarAjudaSaude(String descricao){
        return CoordenadorCrise.getInstancia().receberSolicitacaoSaude(descricao);
    }

    public String solicitarAjudaPsicologia(String descricao){
        return CoordenadorCrise.getInstancia().receberSolicitacaoPsicologia(descricao);
    }
}
