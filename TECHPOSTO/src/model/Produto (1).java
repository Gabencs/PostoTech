package TECHPOSTO.src.model;

public class Produto {

    private int id;
    private String descricao;
    private double precoUnitario;
    private int estoqueQtd;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    public int getEstoqueQtd() {
        return estoqueQtd;
    }

    public void setEstoqueQtd(int estoqueQtd) {
        this.estoqueQtd = estoqueQtd;
    }
}
