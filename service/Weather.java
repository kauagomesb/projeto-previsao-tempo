package service;

public class Weather {
    private double temperatura;
    private int umidade;
    private String descricao;

    
    public double getTemperatura() {
        return temperatura;
    }
    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }
    public int getUmidade() {
        return umidade;
    }
    public void setUmidade(int umidade) {
        this.umidade = umidade;
    }
    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    
}
