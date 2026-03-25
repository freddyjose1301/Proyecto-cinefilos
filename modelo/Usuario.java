package modelo;

public class Usuario {
    private String usuario;
    private String contrasena;

    public Usuario() {
        this.usuario = "admin";
        this.contrasena = "1234";
    }

    public boolean validar(String usuario, String contrasena) {
        return this.usuario.equals(usuario) && this.contrasena.equals(contrasena);
    }
}