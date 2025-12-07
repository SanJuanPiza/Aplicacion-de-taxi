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
public class Cliente implements Serializable
{
    private static long serialVersionUID = 1L; 
    private String folioCliente;
    private String nom;
    private char formaPago;
    private static int cons = 0;
    private String fecha;
    private  String correo;
    private String nomU;
    private String contrasenia;
    private long numT;

    public Cliente()
    {
    }

    public Cliente(String nom, char formaPago, String fecha, String correo, String nomU, String contrasenia, long numT)
    {
        this.folioCliente = folio(Cliente.getCons());
        this.nom = nom;
        this.formaPago = formaPago;
        this.fecha = fecha;
        this.correo = correo;
        this.nomU = nomU;
        this.contrasenia = contrasenia;
        this.numT = numT;
        Cliente.setCons(Cliente.getCons() + 1);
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
     * @return the nomU
     */
    public String getNomU()
    {
        return nomU;
    }

    /**
     * @param nomU the nomU to set
     */
    public void setNomU(String nomU)
    {
        this.nomU = nomU;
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
     * @return the numT
     */
    public long getNumT()
    {
        return numT;
    }

    /**
     * @param numT the numT to set
     */
    public void setNumT(long numT)
    {
        this.numT = numT;
    }

    /**
     * @return the folioCliente
     */
    public String getFolioCliente()
    {
        return folioCliente;
    }

    /**
     * @param folioCliente the folioCliente to set
     */
    public void setFolioCliente(String folioCliente)
    {
        this.folioCliente = folioCliente;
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
     * @return the formaPago
     */
    public char getFormaPago()
    {
        return formaPago;
    }

    /**
     * @param formaPago the formaPago to set
     */
    public void setFormaPago(char formaPago)
    {
        this.formaPago = formaPago;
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
    @Override
    public String toString()
    {
        return "folioCliente=" + getFolioCliente() + ", nombre=" + getNom() + ", formaPago=" + getFormaPago() + ", fecha=" + getFecha();
    }
    public static String folio(int numeroCliente)
    {
        String folio = Integer.toString(numeroCliente);
        while (folio.length() < 5)
        {
            folio = "0" + folio;
        }
        return folio;
    }
}
