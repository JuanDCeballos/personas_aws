package co.juan.personas.model.utils;

public enum MensajesEnum {
    USUARIO_NO_ENCONTRADO_POR_ID("Usuario no encontrado con el id: ");

    private String mensaje;

    private MensajesEnum(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getMensaje() {
        return this.mensaje;
    }
}
