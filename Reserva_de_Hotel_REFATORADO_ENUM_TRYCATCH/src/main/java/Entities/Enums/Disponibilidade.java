package Entities.Enums;

public enum Disponibilidade {
    DISPONIVEL ("Prezado hospede \nO seu quarto está disponivel"),
    NAO_DISPONIVEL("Prezado hospede \nO seu quarto não está disponivel");

    private String msg;

    Disponibilidade (String msg) {
        this.msg = msg;
    }

    public String getMsg() {
        return msg;
    }
}
