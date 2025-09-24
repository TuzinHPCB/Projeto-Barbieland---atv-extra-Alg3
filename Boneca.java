public class Boneca {
    private String nome;
    private String profissao;


    public Boneca(String nome, String profissao) {
        this.nome = nome;
        this.profissao = profissao;
    }


    public void avaliarLook(Look look, String local) {
        System.out.println("\n--- Avaliando look para " + this.nome + " (" + this.profissao + ") no local: " + local + " ---");
        boolean resultadoFinal = true;

        if (look.getItemSuperior() != null) {
            if (!look.getItemSuperior().eCompativel(this.profissao, local)) {
                System.out.println("-> Item superior '" + look.getItemSuperior().getNome() + "' é INCOMPATÍVEL.");
                resultadoFinal = false;
            } else {
                 System.out.println("-> Item superior '" + look.getItemSuperior().getNome() + "' é compatível.");
            }
        }

        if (look.getItemInferior() != null) {
            if (!look.getItemInferior().eCompativel(this.profissao, local)) {
                System.out.println("-> Item inferior '" + look.getItemInferior().getNome() + "' é INCOMPATÍVEL.");
                resultadoFinal = false;
            } else {
                System.out.println("-> Item inferior '" + look.getItemInferior().getNome() + "' é compatível.");
            }
        }
        
        if (look.getSapato() != null) {
            if (!look.getSapato().eCompativel(this.profissao, local)) {
                System.out.println("-> Sapato '" + look.getSapato().getNome() + "' é INCOMPATÍVEL.");
                resultadoFinal = false;
            } else {
                System.out.println("-> Sapato '" + look.getSapato().getNome() + "' é compatível.");
            }
        }

        for (Item acessorio : look.getAcessorios()) {
            if (!acessorio.eCompativel(this.profissao, local)) {
                System.out.println("-> Acessório '" + acessorio.getNome() + "' é INCOMPATÍVEL.");
                resultadoFinal = false;
            } else {
                System.out.println("-> Acessório '" + acessorio.getNome() + "' é compatível.");
            }
        }

        System.out.println("----------------------------------------------------");
        if (resultadoFinal) {
            System.out.println("Resultado: O look é PERFEITO para a ocasião! ✨");
        } else {
            System.out.println("Resultado: O look NÃO é adequado. Por favor, troque as peças incompatíveis.");
        }
        System.out.println("----------------------------------------------------");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getProfissao() {
        return profissao;
    }

    public void setProfissao(String profissao) {
        this.profissao = profissao;
    }
}