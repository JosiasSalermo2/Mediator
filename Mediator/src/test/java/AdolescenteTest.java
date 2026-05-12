import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AdolescenteTest {


    @Test
    void deveSolicitarAjudaViolencia(){
        // 1. ARRANGE (Preparar)
        Adolescente adolescente = new Adolescente(); // 1.Cria os objetos necessários

        String descricaoEsperada = "Comportamento agressivo"; // 2.Define os dados de entrada

        String resultadoEsperado = "O Coordenador de Crise recebeu a solicitação.\n" +
                "Os setores responderam conforme mensagem a seguir.\n" +
                ">>Segurança contém a situação: Comportamento agressivo\n" +
                "Saúde avalia o adolescente: Comportamento agressivo\n" +
                "Psicologia oferece suporte: Comportamento agressivo"; // 3.Define o resultado esperado

        // 2.ACT (Rodar)
        String resultadoObtido = adolescente.solicitarAjudaViolencia(descricaoEsperada); // 1. Executa o método sendo testado

        // 3.ASSERT (Comparar)
        assertNotNull(resultadoObtido, "O resultado não deve ser nulo");
        assertEquals(resultadoEsperado, resultadoObtido, "A resposta deve conter todos os setores para violência");
        assertTrue(resultadoObtido.contains("Segurança contém a situação"), "Deve conter resposta da Segurança");
        assertTrue(resultadoObtido.contains("Saúde avalia o adolescente"), "Deve conter resposta da Saúde");
        assertTrue(resultadoObtido.contains("Psicologia oferece suporte"), "Deve conter resposta da Psicologia");


    }

    @Test
    @DisplayName("Teste 2: Solicitar ajuda para saúde")
    void deveSolicitarAjudaSaude(){
        /*ARRANGE (Preparar)*/
        // 1.Cria os objetos necessários
        Adolescente adolescente = new Adolescente();

        // 2.Define os dados de entrada
        String descricaoEsperada = "Adolescente ferido";

        // 3.Define o resultado esperado
        String resultadoEsperado = "O Coordenador de Crise recebeu a solicitação.\n" +
                "Os setores responderam conforme mensagem a seguir.\n" +
                ">>Saúde atende a emergência: Adolescente ferido\n" +
                "Segurança garante a segurança: Adolescente ferido";

        /*ACT(Rodar)*/
        // 1. Executa o método sendo testado
        String resultadoObtido = adolescente.solicitarAjudaSaude(descricaoEsperada);

        /*ASSERT(Comparar)*/
        // 1.Valida se o resultado está correto
        // 2. Usa assertEquals(), assertTrue(), assertFalse().
        assertNotNull(resultadoObtido, "O resultado não deve ser nulo");
        assertEquals(resultadoEsperado, resultadoObtido, "A resposta deve conter Saúde e Segurança");
        assertTrue(resultadoObtido.contains("Saúde atende a emergência"), "Deve conter resposta da Saúde");
        assertTrue(resultadoObtido.contains("Segurança garante a segurança"), "Deve conter resposta da Segurança");
        assertFalse(resultadoObtido.contains("Psicologia"), "Não deve conter resposta da Psicologia para crise de saúde");



    }

    @Test
    @DisplayName("Teste 3: Solicitar Ajuda para Psicologia")
    void deveSolicitarAjudaPsicologia(){
        /*ARRANGE (Preparar)*/
        // 1.Cria os objetos necessários
        Adolescente adolescente = new Adolescente();

        // 2.Define os dados de entrada
        String descricaoEsperada = "Ideação suicida";

        // 3.Define o resultado esperado
        String resultadoEsperado = "O Coordenador de Crise recebeu a solicitação.\n" +
                "Os setores responderam conforme mensagem a seguir.\n" +
                ">>Psicologia oferece acompanhamento: Ideação suicida\n" +
                "Saúde monitora a saúde mental: Ideação suicida\n" +
                "Educacao planeja reintegração: Ideação suicida";

        /*ACT(Rodar)*/
        // 1. Executa o método sendo testado
        String resultadoObtido = adolescente.solicitarAjudaPsicologia(descricaoEsperada);

        /*ASSERT(Comparar)*/
        // 1.Valida se o resultado está correto
        // 2. Usa assertEquals(), assertTrue(), assertFalse().
        assertNotNull(resultadoObtido, "O resultado não deve ser nulo");
        assertEquals(resultadoEsperado, resultadoObtido, "A resposta deve conter Psicologia, Saúde e Educação");
        assertTrue(resultadoObtido.contains("Psicologia oferece acompanhamento"), "Deve conter resposta da Psicologia");
        assertTrue(resultadoObtido.contains("Saúde monitora a saúde mental"),"Deve conter resposta da Saúde");
        assertTrue(resultadoObtido.contains("Educacao planeja reintegração"), "Deve conter resposta da Educação");


    }

    @Test
    @DisplayName()






}
