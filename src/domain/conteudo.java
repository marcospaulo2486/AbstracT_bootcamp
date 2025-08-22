package domain;

public abstract class conteudo {
    private String titulo;
    private String descricao;

    static final double XP = 10;
//getters e setter
    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    //construtor
    public conteudo(String titulo, String descricao) {
        this.titulo = titulo;
        this.descricao = descricao;
    }

    double calcularXP(){
        return XP;
    }

    public conteudo(){};


}
