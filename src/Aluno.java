public class Aluno {
    private String nome;
    private double nota;

    public Aluno(String nome, double nota) {
        this.nome = nome;
        this.nota = nota;
    }

    public String verificaAprovacao() {
        if (this.nota > 7){
            return "Aprovado";
        } else  {
            return "Reprovado";
        }

    }
    public String getConceito() {
        if (nota >= 9){
            return "Conceito do aluno " + this.nome + ": A";
        } else if  (nota <= 8.9 && nota >= 7){
            return "Conceito do aluno " + this.nome + ": B";
        } else {
            return "Conceito do aluno " + this.nome + ": C";
        }
    }

    static void main() {
        Aluno caua = new Aluno("Cauã", 9);
        System.out.println(caua.verificaAprovacao());
        System.out.println(caua.getConceito());

        Aluno nario = new Aluno("Nario", 8.5);
        System.out.println(nario.verificaAprovacao());
        System.out.println(nario.getConceito());

        Aluno daniel = new Aluno("Daniel", 6.5);
        System.out.println(daniel.verificaAprovacao());
        System.out.println(daniel.getConceito());
    }
}
