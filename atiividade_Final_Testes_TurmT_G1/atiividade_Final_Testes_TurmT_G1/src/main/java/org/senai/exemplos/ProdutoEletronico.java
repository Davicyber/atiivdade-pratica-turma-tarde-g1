package org.senai.exemplos;

public class ProdutoEletronico extends Produto  {
    private int garantiaMeses;


    public ProdutoEletronico(String xbox, String number, String nome, double preco) {
        super(nome, String.valueOf(preco));
    }

    public ProdutoEletronico(String xbox, String number) {
    }


    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public double calcularDesconto(double percentual) {
        return calcularDesconto(percentual) - 10;
    }

    public void exibirGarantia() {
        System.out.println("Garantia: " + garantiaMeses + " meses");
    }
}
