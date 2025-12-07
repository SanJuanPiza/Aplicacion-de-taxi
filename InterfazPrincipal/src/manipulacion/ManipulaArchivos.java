package manipulacion;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class ManipulaArchivos
{

    public static void guarda(Object obj, String cad) //HACER LOS TRY-CATCH
    {
        try
        {
            FileOutputStream fos = new FileOutputStream("datos/" + cad); //.. = es regresarse a una carpeta anterior (explicacion captura whsp); /datos/ es para ir a la carpeta generada del archivo de Neatbeans
            try
            {
                ObjectOutputStream arch = new ObjectOutputStream(fos);
                arch.writeObject(obj);
                arch.close();
            } catch (IOException ex)
            {
                System.out.println("NO SE PUEDE ESCRIBIR EL ARCHIVO...");
            }
        } catch (FileNotFoundException ex)
        {
            System.out.println("NO ENCONTRE EL ARCHIVO...");
        }
    }

    public static void guarda(Object[] obj, String cad)
    {
        try
        {
            FileOutputStream fos = new FileOutputStream("datos/" + cad); //.. = es regresarse a una carpeta anterior (explicacion captura whsp); /datos/ es para ir a la carpeta generada del archivo de Neatbeans
            try
            {
                ObjectOutputStream arch = new ObjectOutputStream(fos);
                arch.writeObject(obj);
                arch.close();
            } catch (IOException ex)
            {
                System.out.println("NO SE PUEDE ESCRIBIR EL ARCHIVO...");
            }
        } catch (FileNotFoundException ex)
        {
            System.out.println("NO ENCONTRE EL ARCHIVO...");
        }
    }

    public static void guarda(Object[][] obj, String cad)
    {
        try
        {
            FileOutputStream fos = new FileOutputStream("datos/" + cad);
            try
            {
                ObjectOutputStream arch = new ObjectOutputStream(fos);
                arch.writeObject(obj);
                arch.close();
            } catch (IOException ex)
            {
                System.out.println("NO SE PUEDE ESCRIBIR EL ARCHIVO...");
            }
        } catch (FileNotFoundException ex)
        {
            System.out.println("NO ENCONTRE EL ARCHIVO...");
        }
    }

    public static Object carga(String cad)
    {
        Object obj = null;
        try
        {
            FileInputStream fis = new FileInputStream("datos/" + cad);
            try
            {
                ObjectInputStream arch = new ObjectInputStream(fis);
                try
                {
                    obj = arch.readObject();
                } catch (ClassNotFoundException ex)
                {
                    System.out.println("NO CORRESPONDEN LAS CLASES...");
                }
                arch.close();
            } catch (IOException ex)
            {
                System.out.println("NO SE PUEDE ESCRIBIR EL ARCHIVO...");
            }
        } catch (FileNotFoundException ex)
        {
            System.out.println("ARCHIVO NO ENCONTRADO...");
        }
        return obj;
    }

    public static Object[] carga(String cad, boolean b)
    {
        Object obj[] = null;
        try
        {
            FileInputStream fis = new FileInputStream("datos/" + cad);
            try
            {
                ObjectInputStream arch = new ObjectInputStream(fis);
                try
                {
                    obj = (Object[]) arch.readObject();
                } catch (ClassNotFoundException ex)
                {
                    System.out.println("NO CORRESPONDEN LAS CLASES...");
                }
                arch.close();
            } catch (IOException ex)
            {
                System.out.println("NO SE PUEDE ESCRIBIR EL ARCHIVO...");
            }
        } catch (FileNotFoundException ex)
        {
            System.out.println("ARCHIVO NO ENCONTRADO...");
        }
        return obj;
    }
    public static Object[][] carga(String cad, boolean b, boolean c)
    {
        Object obj[][] = null;
        try
        {
            FileInputStream fis = new FileInputStream("datos/" + cad);
            try
            {
                ObjectInputStream arch = new ObjectInputStream(fis);
                try
                {
                    obj = (Object[][]) arch.readObject();
                } catch (ClassNotFoundException ex)
                {
                    System.out.println("NO CORRESPONDEN LAS CLASES...");
                }
                arch.close();
            } catch (IOException ex)
            {
                System.out.println("NO SE PUEDE ESCRIBIR EL ARCHIVO...");
            }
        } catch (FileNotFoundException ex)
        {
            System.out.println("ARCHIVO NO ENCONTRADO...");
        }
        return obj;
    }

    

}
