// Matheus Lima de Santana - RA: 00357187


// Declaracao dos atributos
public class criterioAvaliacao {
    private float A1;
    private float A2;
    private float A3;
    private float A4;

    public criterioAvaliacao(float nota1, float nota2, float nota3, float nota4) {
        this.A1 = nota1;
        this.A2 = nota2;
        this.A3 = nota3;
        this.A4 = nota4;
    }

    //Codigo para inicializar todas as notas com 0.0
    public criterioAvaliacao() {
        this(0.0F, 0.0F, 0.0F, 0.0F);
    }

    // Metodo para acessar os valores das notas
    public float getA1() { return A1; }
    public float getA2() { return A2; }
    public float getA3() { return A3; }
    public float getA4() { return A4; }

    // Metodo que retorna a menor nota
    public float menorNota() {
        return Math.min(Math.min(A1, A2), Math.min(A3, A4));
    }

    // Metodo que calcula a média das três maiores notas
    public float calcularMedia() {
        float menor = menorNota();
        return (A1 + A2 + A3 + A4 - menor) / 3;
    }

    // Metodo que determina a situação do Aluno com base na Média
    public String situacaoAluno() {
        return calcularMedia() >= 7.0 ? "Aprovado" : "Reprovado";
    }

    // Metodo para exibir os resultados na saída padrão
    public void exibirResultado() {
    System.out.printf("Notas obtidas: %.1f - %.1f - %.1f - %.1f%n", A1, A2, A3, A4);
    System.out.printf("Nota Descartada: %.1f%n", menorNota());
    System.out.printf("M�dia do Aluno: %.1f%n", calcularMedia());
    System.out.printf("Situa��o: %s%n", situacaoAluno());
}

    }