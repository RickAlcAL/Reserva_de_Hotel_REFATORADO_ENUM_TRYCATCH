package Entities.Enums;

public enum Pagamentos {
    APROVADO ("Pagamento aprovado"),
    RECUSADO ("Pagamento recusado") ;

    private String msg;

    Pagamentos (String msg) {
        this.msg = msg;
    }

    public String getMsg() {
        return msg;
    }
}
