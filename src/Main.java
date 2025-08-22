import domain.*;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        curso curso1 = new curso();
        curso1.setTitulo("Básico em Python");
        curso1.setDescricao("Curso para introduzir phyton");
        curso1.setC_hora(10);

        mentoria mentoria1 = new mentoria();
        mentoria1.setTitulo("mentoria de MVC");
        mentoria1.setDescricao("Mentoria do MVC do JAVA para boas práticas");
        mentoria1.setDataMentoria(LocalDate.of(2024,03,15));


//        System.out.println(curso1);
//        System.out.println(mentoria1);

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setName("DIO#14");
        bootcamp.setDescricao("Bootcamp de java");
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(mentoria1);

        Dev AlineDev = new Dev();
        AlineDev.setName("Aline Vitória");
        System.out.println("Conteúdos inscritos: "+" por " + AlineDev.getName() +":"+ AlineDev.getConteudoInscritos() );
        System.out.println("Conteúdos finalizados: " +" por " + AlineDev.getName()+":"+ AlineDev.getConteudoConcluidos());


        System.out.println("----------------------------------------");
        Dev PedroDev = new Dev();
        PedroDev.setName("Pedro Lucas");
        System.out.println("Conteúdos inscritos"+" por " + PedroDev.getName() +":"+ PedroDev.getConteudoInscritos());
        PedroDev.inscreverBootcamp(bootcamp);
        PedroDev.progredir();
        System.out.println("--Após incrição:");
        System.out.println("Conteúdos inscritos por " + PedroDev.getName() + "\n " + PedroDev.getConteudoInscritos());
        System.out.println("Conteúdos finalizados por "+ PedroDev.getName() +":" + PedroDev.getConteudoConcluidos());

        System.out.println("placar : ");
        System.out.println(PedroDev.getName() + ":" + PedroDev.calcularTotalXP());
        System.out.println(AlineDev.getName() + ":" + AlineDev.calcularTotalXP());

        PedroDev.progredir();
        PedroDev.progredir();
        AlineDev.inscreverBootcamp(bootcamp);
        AlineDev.progredir();
        System.out.println("\n--Após progressão:");
        System.out.println("Conteúdos finalizados por "+ PedroDev.getName() +":" + PedroDev.getConteudoConcluidos());
        System.out.println("placar final: ");
        System.out.println(PedroDev.getName() + ":" + PedroDev.calcularTotalXP());
        System.out.println(AlineDev.getName() + ":" + AlineDev.calcularTotalXP());

    }
}