package br.com.cinemasupport;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {

        System.out.println("Olá Mundo!");
        System.out.println("Cinema Suporte iniciado");

        //Objeto Cinema
        Cinema grupoCineGuaruja = new Cinema(1, "Guaruja");

        //Objeto Sala
        Sala sala4 = new Sala(1, 4, "Barco SP2K", "CP750", grupoCineGuaruja);

        //Objeto Contato
        Contato contato = new Contato(1, "Peter Parker", "Gerente");

        //Objeto Tecnico
        Tecnico tecnicoMiles = new Tecnico(1, "Miles Morales");

        //Objeto Hora
        LocalDateTime dataAbertura = LocalDateTime.of(2026,9,28,17,20);

        //Objeto Chamado, junta todos os outros
        Chamado chamadoTeste = new Chamado(1, "asdf ", "Som parou", false, false, "Media", grupoCineGuaruja, sala4, contato);

        System.out.println("\n");



        try {
            chamadoTeste.setTecnicoResponsavel(tecnicoMiles);
            chamadoTeste.setStatus("EM_ATENDIMENTO");

            chamadoTeste.setTipoProblema("");

            System.out.println("ID: " + chamadoTeste.getId() + "\n" + "Tipo do problema: " + chamadoTeste.getTipoProblema() + "\n" +
                    "Descrição: " + chamadoTeste.getDescricao() + "\n" + "Hora da ocorrência: " + chamadoTeste.getDataAbertura() + "\n" +
                    "Ocorreu durante a sessão: " + chamadoTeste.isDuranteSessao() + "\n" + "Sessão continua normalmente: " + chamadoTeste.isSessaoContinua() + "\n" +
                    "Prioridade: " + chamadoTeste.getPrioridade() + "\n" + "Status: " + chamadoTeste.getStatus());
            System.out.println("Cinema: " + chamadoTeste.getCinema().getCidade());
            System.out.println("Sala: " + chamadoTeste.getSala().getNumero());
            System.out.println("Contato: " + chamadoTeste.getContato().getNome());

        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }
}
