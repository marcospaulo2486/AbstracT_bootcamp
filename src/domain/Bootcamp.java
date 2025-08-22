package domain;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Bootcamp {
   private String name;
   private String descricao;

   private LocalDate DataInicial = LocalDate.now();
   private LocalDate DataFinal = LocalDate.now();

    private Set<Dev> devsInscritos = new HashSet<>();
    private Set<conteudo> conteudos = new LinkedHashSet<>();

    public LocalDate getDataFinal() {
        return DataFinal;
    }
    public void setDataFinal(LocalDate dataFinal) {
        DataFinal = dataFinal;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getDataInicial() {
        return DataInicial;
    }
    public void setDataInicial(LocalDate dataInicial) {
        DataInicial = dataInicial;
    }

    public Set<Dev> getDevsInscritos() {
        return devsInscritos;
    }
    public void setDevsInscritos(Set<Dev> devsInscritos) {
        this.devsInscritos = devsInscritos;
    }

    public Set<conteudo> getConteudos() {
        return conteudos;
    }
    public void setConteudos(Set<conteudo> conteudos) {
        this.conteudos = conteudos;
    }



}
