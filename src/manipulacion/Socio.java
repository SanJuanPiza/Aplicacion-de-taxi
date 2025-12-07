/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package manipulacion;

import java.io.Serializable;

/**
 *
 * @author Cristo
 */
public class Socio implements Serializable
{

    private static long serialVersionUID = 1L;
    private String numSocio;
    private String nom;
    private String placas;
    private String modelo;
    private String fecha;
    private String correo;
    private String contrasenia;
    private long numeroT;
    private static int cons = 0;

    public Socio()
    {
    }

    public Socio(String numSocio, String nom, String placas, String modelo, String fecha, String correo, String contrasenia, long numeroT)
    {
        this.numSocio = numSocio;
        this.nom = nom;
        this.placas = placas;
        this.modelo = modelo;
        this.fecha = fecha;
        this.correo = correo;
        this.contrasenia = contrasenia;
        this.numeroT = numeroT;
        Socio.setCons(Socio.getCons() + 1);
    }

    /**
     * @return the serialVersionUID
     */
    public static long getSerialVersionUID()
    {
        return serialVersionUID;
    }

    /**
     * @param aSerialVersionUID the serialVersionUID to set
     */
    public static void setSerialVersionUID(long aSerialVersionUID)
    {
        serialVersionUID = aSerialVersionUID;
    }

    /**
     * @return the numSocio
     */
    public String getNumSocio()
    {
        return numSocio;
    }

    /**
     * @param numSocio the numSocio to set
     */
    public void setNumSocio(String numSocio)
    {
        this.numSocio = numSocio;
    }

    /**
     * @return the nom
     */
    public String getNom()
    {
        return nom;
    }

    /**
     * @param nom the nom to set
     */
    public void setNom(String nom)
    {
        this.nom = nom;
    }

    /**
     * @return the placas
     */
    public String getPlacas()
    {
        return placas;
    }

    /**
     * @param placas the placas to set
     */
    public void setPlacas(String placas)
    {
        this.placas = placas;
    }

    /**
     * @return the modelo
     */
    public String getModelo()
    {
        return modelo;
    }

    /**
     * @param modelo the modelo to set
     */
    public void setModelo(String modelo)
    {
        this.modelo = modelo;
    }

    /**
     * @return the fecha
     */
    public String getFecha()
    {
        return fecha;
    }

    /**
     * @param fecha the fecha to set
     */
    public void setFecha(String fecha)
    {
        this.fecha = fecha;
    }

    /**
     * @return the correo
     */
    public String getCorreo()
    {
        return correo;
    }

    /**
     * @param correo the correo to set
     */
    public void setCorreo(String correo)
    {
        this.correo = correo;
    }

    /**
     * @return the contrasenia
     */
    public String getContrasenia()
    {
        return contrasenia;
    }

    /**
     * @param contrasenia the contrasenia to set
     */
    public void setContrasenia(String contrasenia)
    {
        this.contrasenia = contrasenia;
    }

    /**
     * @return the numeroT
     */
    public long getNumeroT()
    {
        return numeroT;
    }

    /**
     * @param numeroT the numeroT to set
     */
    public void setNumeroT(long numeroT)
    {
        this.numeroT = numeroT;
    }

    /**
     * @return the cons
     */
    public static int getCons()
    {
        return cons;
    }

    /**
     * @param aCons the cons to set
     */
    public static void setCons(int aCons)
    {
        cons = aCons;
    }

    /**
     * @return the serialVersionUID
     */
    @Override
    public String toString()
    {
        return "numSocio=" + getNumSocio() + ", nombre=" + getNom() + ", placas=" + getPlacas() + ", modelo=" + getModelo() + ", fecha=" + getFecha();
    }
    
    private static String folio(int numeroSocio)
    {
        String folio = Integer.toString(numeroSocio);
        while (folio.length() < 5)
        {
            folio = "0" + folio;
        }
        return folio;
    }

}
