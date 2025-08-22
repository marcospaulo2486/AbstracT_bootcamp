package domain;


import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;

public class Dev {
    private String name;
    private Set<conteudo> conteudoInscritos = new LinkedHashSet<>();
    private Set<conteudo> conteudoConcluidos = new LinkedHashSet<>();

    public String getName() {
        return name;}

    public void setName(String name) {
        this.name = name;
    }

    public Set<conteudo> getConteudoInscritos() {
        return conteudoInscritos;
    }

    public void setConteudoInscritos(Set<conteudo> conteudoInscritos) {
        this.conteudoInscritos = conteudoInscritos;
    }

    public Set<conteudo> getConteudoConcluidos() {
        return conteudoConcluidos;
    }

    public void setConteudoConcluidos(Set<conteudo> conteudoConcluidos) {
        this.conteudoConcluidos = conteudoConcluidos;
    }

    //metodos
    public void inscreverBootcamp (Bootcamp bootcamp){
        this.conteudoInscritos.addAll(bootcamp.getConteudos());
        bootcamp.getDevsInscritos().add(this);
    }
    public void progredir(){
        Optional<conteudo> conteudo = this.conteudoInscritos.stream().findFirst();
        if(conteudo.isPresent()){
            this.conteudoConcluidos.add(conteudo.get());
            this.conteudoInscritos.remove(conteudo.get());
        }else {
            System.err.println("Você não está inscrito em nenhum contéudo");
        }


    }
    public double calcularTotalXP(){
        return this.conteudoConcluidos.stream()
                .mapToDouble(conteudo::calcularXP)
                .sum();
    }


}
