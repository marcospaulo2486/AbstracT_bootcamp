package domain;

import java.time.LocalDate;

public class mentoria extends conteudo{

    private LocalDate dataMentoria;




    public LocalDate getDataMentoria() {
        return dataMentoria;
    }

    public void setDataMentoria(LocalDate dataMentoria) {
        this.dataMentoria = dataMentoria;
    }
   @Override
    double calcularXP(){
        return XP + 5;
    }

    @Override
    public String toString() {
        return "\nmentoria {\n" +
                "titulo: " +getTitulo() + "\n"+
                "descricao " +getDescricao()+ "\n"+
                "dataMentoria =" + dataMentoria +
                ";"+'}';
    }
}
