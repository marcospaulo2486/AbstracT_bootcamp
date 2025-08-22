package domain;

public class curso extends conteudo{
    private int c_hora;

    public int getC_hora() {
        return c_hora;
    }
    public void setC_hora(int c_hora) {
        this.c_hora = c_hora;
    }

    @Override
 double calcularXP(){
        return XP + getC_hora();
 }

    @Override
    public String toString() {
        return "\nMentoria {" +
                "\ntitulo: " +getTitulo() + "\n"+
                "descricao: " +getDescricao()+ "\n"+
                "Data Mentoria= " + getC_hora() +
                '}';

}
}
