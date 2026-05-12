public class Equipe implements Setor{

    private static Equipe instancia = new Equipe();

    private Equipe(){

    }

    public static Equipe getInstancia(){
        return instancia;
    }

    public String atenderViolencia(String descricao){
        return "Segurança contém a situação: " + descricao +
                "\nSaúde avalia o adolescente: " + descricao +
                "\nPsicologia oferece suporte: " + descricao;
    }

    public String atenderSaude(String descricao){
        return "Saúde atende a emergência: " + descricao +
                "\nSegurança garante a segurança: " + descricao;
    }

    public String atenderPsicologia(String descricao){
        return "Psicologia oferece acompanhamento: " + descricao +
                "\nSaúde monitora a saúde mental: " + descricao +
                "\nEducacao planeja reintegração: " + descricao;
    }
}
