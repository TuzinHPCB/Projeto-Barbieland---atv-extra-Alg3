import java.util.ArrayList;
import java.util.List;

public class Look {
    private Item itemSuperior;
    private Item itemInferior;
    private Item sapato;
    private List<Item> acessorios;

    public Look() {
        this.acessorios = new ArrayList<>();
    }
        public void adicionarAcessorio(Item acessorio) {
        if (acessorio.getTipo() == TipoItem.ACESSORIO) {
            this.acessorios.add(acessorio);
        } else {
            System.out.println("Erro: O item '" + acessorio.getNome() + "' não é um acessório.");
        }
    }
    public Item getItemSuperior() {
        return itemSuperior;
    }

    public void setItemSuperior(Item itemSuperior) {
    switch (itemSuperior.getTipo()) {
        case PECA_UNICA -> {
            this.itemSuperior = itemSuperior;
            this.itemInferior = null;
            System.out.println("Aviso: " + itemSuperior.getNome() + " é uma peça única e ocupa a parte superior e inferior.");
        }
        case PARTE_CIMA -> this.itemSuperior = itemSuperior;
        
        default -> System.out.println("Erro: O item " + itemSuperior.getNome() + " não pode ser usado como parte de cima.");
        }
    }

    public Item getItemInferior() {
        return itemInferior;
    }

    public void setItemInferior(Item itemInferior) {
         if (this.itemSuperior != null && this.itemSuperior.getTipo() == TipoItem.PECA_UNICA) {
             System.out.println("Erro: Não é possível adicionar item inferior, pois já está usando uma peça única.");
         } else if (itemInferior.getTipo() == TipoItem.PARTE_BAIXO) {
            this.itemInferior = itemInferior;
        } else {
            System.out.println("Erro: O item '" + itemInferior.getNome() + "' não pode ser usado como parte de baixo.");
        }
    }

    public Item getSapato() {
        return sapato;
    }

    public void setSapato(Item sapato) {
        if (sapato.getTipo() == TipoItem.SAPATO) {
            this.sapato = sapato;
        } else {
            System.out.println("Erro: O item '" + sapato.getNome() + "' não é um sapato.");
        }
    }

    public List<Item> getAcessorios() {
        return acessorios;
    }

    public void setAcessorios(List<Item> acessorios) {
        this.acessorios = acessorios;
    }
}