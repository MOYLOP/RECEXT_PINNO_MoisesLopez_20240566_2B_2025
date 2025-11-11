package Recuperacion_extraordinaria.RECEXT_PINNO_MoisesLopez_20240566_2B.EXCEPTION;

public class ExceptionColumnDuplicate extends RuntimeException {
    public ExceptionColumnDuplicate(String message) {
        super(message);
    }

    public String getColumnDuplicate() {
        return "Dupliado";
    }
}
