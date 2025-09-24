import java.util.List;

public class Item {
    private String nome;
    private TipoItem tipo;
    private List<String> profissoesIndicadas;
    private List<String> locaisIndicados;

    public Item(String nome, TipoItem tipo, List<String> profissoesIndicadas, List<String> locaisIndicados) {
        this.nome = nome;
        this.tipo = tipo;
        this.profissoesIndicadas = profissoesIndicadas;
        this.locaisIndicados = locaisIndicados;
    }

    public boolean eCompativel(String profissao, String local) {
        boolean profissaoOk = profissoesIndicadas.contains(profissao);
        boolean localOk = locaisIndicados.contains(local);
        return profissaoOk && localOk;
    }
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public TipoItem getTipo() {
        return tipo;
    }

    public void setTipo(TipoItem tipo) {
        this.tipo = tipo;
    }

    public List<String> getProfissoesIndicadas() {
        return profissoesIndicadas;
    }

    public void setProfissoesIndicadas(List<String> profissoesIndicadas) {
        this.profissoesIndicadas = profissoesIndicadas;
    }

    public List<String> getLocaisIndicados() {
        return locaisIndicados;
    }

    public void setLocaisIndicados(List<String> locaisIndicados) {
        this.locaisIndicados = locaisIndicados;
    }
}