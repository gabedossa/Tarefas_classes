public class Animal {
    public String Tipo;
    public Integer Iade;
    public String Nome;

    public Animal(String tipo, Integer iade, String nome) {
        Tipo = tipo;
        Iade = iade;
        Nome = nome;
    }

    public String getTipo() {
        return Tipo;
    }

    public void setTipo(String tipo) {
        Tipo = tipo;
    }

    public Integer getIade() {
        return Iade;
    }

    public void setIade(Integer iade) {
        Iade = iade;
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String nome) {
        Nome = nome;
    }
}
