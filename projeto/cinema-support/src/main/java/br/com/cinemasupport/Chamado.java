package br.com.cinemasupport;

import java.time.LocalDateTime;

public class Chamado {
    private int id;
    private String tipoProblema;
    private String descricao;
    private LocalDateTime dataAbertura;
    private boolean duranteSessao;
    private boolean sessaoContinua;
    private String prioridade;
    private String status;

    //Variaveis de referencia para apontar objetos
    private Cinema cinema;
    private Sala sala;
    private Tecnico tecnicoResponsavel;
    private Contato contato;




    //Getters atributos
    public int getId() {
        return id;
    }

    public String getTipoProblema() {
        return tipoProblema;
    }

    public String getDescricao() {
        return descricao;
    }

    public LocalDateTime getDataAbertura() {
        return dataAbertura;
    }

    public boolean isDuranteSessao() {
        return duranteSessao;
    }

    public boolean isSessaoContinua() {
        return sessaoContinua;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public String getStatus() {
        return status;
    }

    //Getters variaveis de referencia
    public Cinema getCinema() {
        return cinema;
    }

    public Sala getSala() {
        return sala;
    }

    public Tecnico getTecnicoResponsavel() {
        return tecnicoResponsavel;
    }

    public Contato getContato() {
        return contato;
    }




    //Construtor chamado
    public Chamado(int id, String tipoProblema, String descricao,
                   boolean duranteSessao, boolean sessaoContinua, String prioridade,
                   Cinema cinema, Sala sala, Contato contato) {
        this.id = id;
        setTipoProblema(tipoProblema);
        setDescricao(descricao);
        this.dataAbertura = LocalDateTime.now();
        this.duranteSessao = duranteSessao;
        this.sessaoContinua = sessaoContinua;
        this.prioridade = prioridade;
        this.status = "AGUARDANDO";
        setCinema(cinema);
        setSala(sala);
        setContato(contato);
    }




    //Setter atributos
    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }

    public void setTecnicoResponsavel(Tecnico tecnicoResponsavel) {
        this.tecnicoResponsavel = tecnicoResponsavel;
    }

    public void setStatus(String status) {
        switch (status) {
            case "EM_ATENDIMENTO", "AGUARDANDO", "RESOLVIDO", "AGUARDANDO_VISITA" ->{
                if ((status.equals("EM_ATENDIMENTO")  || status.equals("RESOLVIDO")) && tecnicoResponsavel == null){
                    throw new IllegalStateException("A ação não pode ser executada sem um técnico responsável");
                } else if (this.status .equals("RESOLVIDO")) {
                    throw new IllegalStateException("A ação não pode ser executada pois o chamado já foi resolvido");
                }
                this.status = status;
            }
            default -> throw new IllegalArgumentException("Status inválido");
        }
    }

    public void setTipoProblema(String tipoProblema) {
            if (tipoProblema == null || tipoProblema.isBlank()) {
                throw new IllegalArgumentException("Necessário informar o problema");
            }
            this.tipoProblema = tipoProblema;
    }

    public void setDescricao(String descricao) {
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("Necessário informar a descrição");
        }
        this.descricao = descricao;
    }

    //Setters variaveis referencia
    public void setCinema(Cinema cinema) {
        if (cinema == null) {
            throw new IllegalArgumentException("Necessário informar um cinema");
        }
        this.cinema = cinema;
    }

    public void setSala(Sala sala) {
        if (sala == null) {
            throw new IllegalArgumentException("Necessário informar uma sala");
        }
        this.sala = sala;
    }

    public void setContato(Contato contato) {
        if (contato == null) {
            throw new IllegalArgumentException("Necessário se identificar");
        }
        this.contato = contato;
    }
}
