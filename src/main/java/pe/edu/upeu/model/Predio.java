package pe.edu.upeu.model;

public class Predio {
    private String clave;
    private String ubicacion;
    private double superficie;
    private String usoSuelo;
    private String propietario;

    public Predio() {}

    public String getClave() { return clave; }
    public void setClave(String clave) { this.clave = clave; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    public double getSuperficie() { return superficie; }
    public void setSuperficie(double superficie) { this.superficie = superficie; }

    public String getUsoSuelo() { return usoSuelo; }
    public void setUsoSuelo(String usoSuelo) { this.usoSuelo = usoSuelo; }

    public String getPropietario() { return propietario; }
    public void setPropietario(String propietario) { this.propietario = propietario; }
}