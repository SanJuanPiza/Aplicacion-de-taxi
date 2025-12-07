/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package manipulacion;

import clases.Cliente;
import clases.Socio;
import clases.Viaje;

/**
 *
 * @author Cristo
 */
public class MnpScv
{

    public static Cliente arrCl[] = null;
    public static Socio arrSc[] = null;
    public static Viaje mV[][] = null;
    public static int contNumFolio[] =
    {
        0, 0, 0, 0, 1
    };

    public static Cliente crearCliente()
    {
        String folioCliente;
        String nom;
        char formaPago;
        String fecha;

        System.out.println("Tu folio de cliente que te servira para iniciar sesion es: ");
        folioCliente = generarNumFolio();
        System.out.println(folioCliente);
        System.out.println("Ingresa tu nombre");
        nom = Lecturas.leerCadena();
        System.out.println("Ingresa tu forma de pago(E = Efectivo, T= Tarjeta)");
        formaPago = Lecturas.leercaracter();
        while (formaPago != 'T' && formaPago != 'E')
        {
            System.out.println("Ingresa una forma de pago valida(E = Efectivo, T= Tarjeta)");
            formaPago = Lecturas.leercaracter();
        }
        System.out.println("Ingresa la fecha de alta :");
        fecha = Lecturas.leerCadena();

        return new Cliente(nom, formaPago, fecha, nom, nom, fecha, formaPago);
    }

    public static Socio crearSocio()
    {
        String numSocio;
        String nom;
        String placas;
        String modelo;
        String fecha;

        System.out.println("El numero de socio que te servira para iniciar sesion es: ");
        numSocio = generarNumFolio();
        System.out.println(numSocio);
        System.out.println("Ingresa tu nombre: ");
        nom = Lecturas.leerCadena();
        System.out.println("Ingresa las placas del vehiculo: ");
        placas = Lecturas.leerCadena();
        System.out.println("Ingresa el modelo del vehiculo:");
        modelo = Lecturas.leerCadena();
        System.out.println("Ingresa la fecha:");
        fecha = Lecturas.leerCadena();

        return new Socio(nom, placas, modelo, fecha, modelo, numSocio, 0);
    }

    public static Viaje crearViaje(String folio)
    {

        String origen;
        String destino;
        char status;
        String fecha;
        double monto;

        System.out.println("Ingresa tu ubicacion actual: ");
        origen = Lecturas.leerCadena();
        System.out.println("Ingresa tu destino: ");
        destino = Lecturas.leerCadena();
        System.out.println("Ingresa la fecha de hoy: ");
        fecha = Lecturas.leerCadena();
        status = 'S';
        monto = Math.random() * 200;

        return new Viaje(folio, origen, destino, status, fecha, monto);
    }

    public static void registrarCliente()
    {
        Cliente obj = crearCliente();
        System.out.println("Su informacion es: " + obj.toString());
        if (arrCl == null)
        {
            arrCl = new Cliente[1];
            arrCl[0] = obj;
        } else
        {
            Cliente tmp[] = new Cliente[arrCl.length + 1];
            System.arraycopy(arrCl, 0, tmp, 0, arrCl.length);
            tmp[arrCl.length] = obj;
            arrCl = tmp;
        }
    }

    public static void registrarSocio()
    {
        Socio obj = crearSocio();
        System.out.println("Su informacion es: " + obj.toString());
        if (arrSc == null)
        {
            arrSc = new Socio[1];
            arrSc[0] = obj;

            mV = new Viaje[2][];
        } else
        {

            Socio tmp[] = new Socio[arrSc.length + 1];
            System.arraycopy(arrSc, 0, tmp, 0, arrSc.length);
            tmp[arrSc.length] = obj;
            arrSc = tmp;

            Viaje tmpv[][] = new Viaje[arrSc.length + 1][];
//            Viaje tmpViajesSinAsignar [] = new Viaje[mV[mV.length-1].length];
            System.arraycopy(mV, 0, tmpv, 0, mV.length - 1);

            tmpv[mV.length] = mV[mV.length - 1];
            mV = tmpv;
        }
    }

    public static void solicitarViaje(String folio)
    {
        if (arrSc == null)
        {
            System.out.println("No hay socios disponibles aun");
        } else
        {
            if (verificarViajeIniciado(folio))
            {

                Viaje nViaje = crearViaje(folio);
                nViaje.setFolioCliente(folio);
                int aleatorio = (int) (Math.random() * arrSc.length);
                int c = 0;

                for (int i = 0; i < mV.length; i++)
                {
                    if (mV[i] != null && (mV[i][mV[i].length - 1].getStatus() == 'E' || mV[i][mV[i].length - 1].getStatus() == 'i'))
                    {
                        c += 1;
                    }
                }

                if (c == mV.length - 1)
                {
                    System.out.println("Sin socio asignado, Intente reasignar el viaje en un momento");
                    if (mV[arrSc.length] == null)
                    {
                        mV[arrSc.length] = new Viaje[]
                        {
                            nViaje
                        };
                    } else
                    {
                        System.out.println("Sin socio asignado, Intente reasignar el viaje en un momento");
                        Viaje tmp[] = new Viaje[mV[arrSc.length].length + 1];
                        System.arraycopy(mV[arrSc.length], 0, tmp, 0, mV[arrSc.length].length);
                        tmp[mV[arrSc.length].length] = nViaje;
                        mV[arrSc.length] = tmp;
                    }
                } else
                {
                    int b = 0;
                    while (b == 0)
                    {
                        if (mV[aleatorio] == null)
                        {
                            nViaje.setStatus('E');
                            mV[aleatorio] = new Viaje[]
                            {
                                nViaje
                            };
                            System.out.println("Su viaje ha sido asignado a el conductor " + arrSc[aleatorio].getNom() + " con carro " + arrSc[aleatorio].getModelo());
                            b = 1;
                        } else
                        {
                            if (mV[aleatorio][mV[aleatorio].length - 1].getStatus() != 'E')
                            {
                                nViaje.setStatus('E');
                                Viaje tmp[] = new Viaje[mV[aleatorio].length + 1];
                                System.arraycopy(mV[aleatorio], 0, tmp, 0, mV[aleatorio].length);
                                tmp[mV[aleatorio].length] = nViaje;
                                mV[aleatorio] = tmp;
                                System.out.println("Su viaje ha sido asignado a el conductor " + arrSc[aleatorio].getNom() + " con carro " + arrSc[aleatorio].getModelo());
                                b = 1;
                            } else
                            {
                                aleatorio = (int) (Math.random() * arrSc.length);
                            }
                        }
                    }
                }
            } else
            {
                System.out.println("No puedes solicitar iniciar mas de un viaje");
            }
        }
    }

    public static boolean solicitarViaje(String folio, boolean v)
    {
        if (arrSc == null)
        {
            return true;
        } else
        {
            if (verificarViajeIniciado(folio))
            {

                Viaje nViaje = crearViaje(folio);
                nViaje.setFolioCliente(folio);
                int aleatorio = (int) (Math.random() * arrSc.length);
                int c = 0;

                for (int i = 0; i < mV.length; i++)
                {
                    if (mV[i] != null && (mV[i][mV[i].length - 1].getStatus() == 'E' || mV[i][mV[i].length - 1].getStatus() == 'i'))
                    {
                        c += 1;
                    }
                }

                if (c == mV.length - 1)
                {

                    return false;
                } else
                {
                    int b = 0;
                    while (b == 0)
                    {
                        if (mV[aleatorio] == null)
                        {
                            b = 1;
                            return false;

                        } else
                        {
                            if (mV[aleatorio][mV[aleatorio].length - 1].getStatus() != 'E')
                            {
                                b = 1;
                                return false;
                            } else
                            {
                                aleatorio = (int) (Math.random() * arrSc.length);
                            }
                        }
                    }
                }
            } else
            {
                return true;
            }
        }
        return true;
    }

    public static void cancelarViajeCliente(String folio)
    {
        if (mV == null)
        {
            System.out.println("No hay socios registrados ");
        } else
        {
            for (int i = 0; i < mV.length; i++)
            {
                if (mV[i] != null)
                {
                    for (int j = 0; j < mV[i].length; j++)
                    {
                        if (mV[i][j].getFolioCliente().equals(folio) && (mV[i][j].getStatus() == 'E' || mV[i][j].getStatus() == 'S'))
                        {
                            mV[i][j].setStatus('C');
                            System.out.println("Su viaje ha sido cancelado exitosamente");
                            return;
                        }
                    }
                }
            }
            System.out.println("No se encontraron viajes que se puedan cancelar");
        }
    }

    public static String cancelarViajeClienteToString(String folio)
    {
        if (mV == null)
        {
            System.out.println("No hay socios registrados ");
            return null;
        } else
        {
            for (int i = 0; i < mV.length; i++)
            {
                if (mV[i] != null)
                {
                    for (int j = 0; j < mV[i].length; j++)
                    {
                        if (mV[i][j].getFolioCliente().equals(folio) && (mV[i][j].getStatus() == 'E' || mV[i][j].getStatus() == 'S'))
                        {
                            return mV[i][j].toString();
                        }
                    }
                }
            }
            System.out.println("No se encontraron viajes que se puedan cancelar");
        }
        return null;
    }

    public static boolean cancelarViajeCliente(String folio, boolean b)
    {
        if (mV == null)
        {
            System.out.println("No hay socios registrados ");
            return false;
        } else
        {
            for (int i = 0; i < mV.length; i++)
            {
                if (mV[i] != null)
                {
                    for (int j = 0; j < mV[i].length; j++)
                    {
                        if (mV[i][j].getFolioCliente().equals(folio) && (mV[i][j].getStatus() == 'E' || mV[i][j].getStatus() == 'S'))
                        {
                            return true;
                        }
                    }
                }
            }
            System.out.println("No se encontraron viajes que se puedan cancelar");
        }
        return false;
    }

    public static void consultarViajesCliente(String folio)
    {
        if (mV == null)
        {
            System.out.println("No hay socios ni viajes registrados");
        } else
        {
            int c = 0;
            for (int i = 0; i < mV.length; i++)
            {
                if (mV[i] != null)
                {
                    for (int j = 0; j < mV[i].length; j++)
                    {
                        if (mV[i][j].getFolioCliente().equals(folio))
                        {
                            c++;
                            System.out.println(mV[i][j].toString());
                        }
                    }
                }
            }
            if (c == 0)
            {
                System.out.println("No hay viajes registrados aun");
            }
        }
    }

    public static void consultarGastosCliente(String folio)
    {
        if (mV == null)
        {
            System.out.println("No hay viajes registrados");
        } else
        {
            double gastosTotales = 0;
            int c = 0;
            for (int i = 0; i < mV.length; i++)
            {
                if (mV[i] != null)
                {
                    for (int j = 0; j < mV[i].length; j++)
                    {
                        if (mV[i][j].getFolioCliente().equals(folio) && mV[i][j].getStatus() == 'T')
                        {
                            c++;
                            gastosTotales += mV[i][j].getMonto();
                        }
                    }
                }
            }
            if (c == 0)
            {
                System.out.println("No hay viajes registrados aun");
            } else
            {
                System.out.println("El total de los gastos de todos sus viajes suman la cantidad de: " + gastosTotales);
            }

        }
    }

    public static double consultarGastosClienteTotal(String folio)
    {
        if (mV == null)
        {
            System.out.println("No hay viajes registrados");
            return 0;
        } else
        {
            double gastosTotales = 0;
            int c = 0;
            for (int i = 0; i < mV.length; i++)
            {
                if (mV[i] != null)
                {
                    for (int j = 0; j < mV[i].length; j++)
                    {
                        if (mV[i][j].getFolioCliente().equals(folio) && mV[i][j].getStatus() == 'T')
                        {
                            c++;
                            gastosTotales += mV[i][j].getMonto();
                        }
                    }
                }
            }
            if (c == 0)
            {
                System.out.println("No hay viajes registrados aun");
                return 0;
            } else
            {
                System.out.println("El total de los gastos de todos sus viajes suman la cantidad de: " + gastosTotales);
                return gastosTotales;
            }

        }

    }

    public static void reasignarViaje(String folio)
    {
        if (mV == null)
        {
            System.out.println("No hay socios registrados");
        } else
        {
            if (verificarViajeReasignado(folio))
            {
                int c = 0;

                for (int i = 0; i < mV.length; i++)
                {
                    if (mV[i] != null && (mV[i][mV[i].length - 1].getStatus() == 'E' || mV[i][mV[i].length - 1].getStatus() == 'I'))
                    {
                        c += 1;
                    }
                }

                if (c == mV.length - 1)
                {
                    System.out.println("Reasignacion fallida");
                    System.out.println("Sin socios disponibles por el momento");
                } else
                {
                    int eFila = -1;
                    int eCol = -1;
                    for (int i = 0; i < mV.length; i++)
                    {
                        if (mV[i] != null)
                        {
                            for (int j = 0; j < mV[i].length; j++)
                            {
                                if (mV[i][j].getFolioCliente().equals(folio) && (mV[i][j].getStatus() == 'E' || mV[i][j].getStatus() == 'S'))
                                {

                                    eFila = i;
                                    eCol = j;
                                    break;
                                }
                            }
                        }
                    }
                    Viaje rViaje = mV[eFila][eCol];
                    int b = 0;
                    int aleatorio = (int) (Math.random() * arrSc.length);
                    while (b == 0)
                    {
                        if (mV[aleatorio] == null)
                        {
                            rViaje.setStatus('E');
                            mV[aleatorio] = new Viaje[]
                            {
                                rViaje
                            };
                            System.out.println("Su viaje ha sido reasignado a el conductor " + arrSc[aleatorio].getNom() + " con carro " + arrSc[aleatorio].getModelo());
                            b = 1;
                        } else
                        {
                            if (mV[aleatorio][mV[aleatorio].length - 1].getStatus() != 'E')
                            {
                                rViaje.setStatus('E');
                                Viaje tmp[] = new Viaje[mV[aleatorio].length + 1];
                                System.arraycopy(mV[aleatorio], 0, tmp, 0, mV[aleatorio].length);
                                tmp[mV[aleatorio].length] = rViaje;
                                mV[aleatorio] = tmp;
                                System.out.println("Su viaje ha sido reasignado a el conductor " + arrSc[aleatorio].getNom() + " con carro " + arrSc[aleatorio].getModelo());
                                b = 1;
                            }
                            aleatorio = (int) (Math.random() * arrSc.length);
                        }
                    }

                    int j = 0;
                    Viaje etmp[] = new Viaje[mV[eFila].length - 1];
                    if (mV[eFila].length == 1)
                    {
                        mV[eFila] = null;
                    } else
                    {

                        for (int i = 0; i < mV[eFila].length; i++)
                        {
                            if (i != eCol)
                            {
                                etmp[j] = mV[eFila][i];
                                j++;
                            }
                        }
                        mV[eFila] = etmp;
                    }

                }
            } else
            {
                System.out.println("No puedes reasignar el viaje si el status del viaje es diferente a espera o sin socio asignado");
            }
        }
    }

    public static void modificarDatos(String numSocio)
    {
        int opc = 0;
        System.out.println("Si desea modificar los datos de sus placas presione 1");
        System.out.println("Si desea modificar el modelo del vehiculo presione 2");
        opc = Lecturas.leerEntero(true);
        for (int i = 0; i < arrSc.length; i++)
        {
            if (arrSc[i].getNumSocio().equals(numSocio))
            {
                if (opc == 1)
                {
                    System.out.println("Ingresa las placas que quieres asignar a tu automovil: ");
                    arrSc[i].setPlacas(Lecturas.leerCadena());
                    return;
                } else
                {
                    System.out.println("Ingresa el modelo del carro que deseas asignar a tu automovil");
                    arrSc[i].setModelo(Lecturas.leerCadena());
                    return;
                }
            }
        }
    }

    public static void iniciarViajeSocio(String numSocio)
    {
        if (arrSc != null)
        {
            int pos = -1;
            for (int i = 0; i < arrSc.length; i++)
            {
                if (arrSc[i].getNumSocio().equals(numSocio))
                {
                    pos = i;
                    break;
                }
            }
            if (mV[pos] != null)
            {
                int c = 0;
                for (int i = 0; i < mV[pos].length; i++)
                {
                    if (mV[pos][i].getStatus() == 'I')
                    {
                        c++;
                    }
                }
                if (c < 1)
                {
                    for (int i = 0; i < mV[pos].length; i++)
                    {
                        if (mV[pos][i].getStatus() == 'E')
                        {
                            String folio = mV[pos][i].getFolioCliente();
                            int posCliente = buscarCliente(folio);
                            System.out.println("Su viaje en espera con " + arrCl[posCliente].getNom() + " ha iniciado");
                            mV[pos][i].setStatus('I');
                            return;
                        }
                    }
                } else
                {
                    System.out.println("Ya tiene un viaje iniciado, debe terminarlo primero para poder iniciar otro");
                }
            } else
            {
                System.out.println("No tiene ningun viaje asignado aun");
            }
        }
    }

    public static int iniciarViajeSocioValidacion(String numSocio)
    {
        if (arrSc != null)
        {
            int pos = -1;
            for (int i = 0; i < arrSc.length; i++)
            {
                if (arrSc[i].getNumSocio().equals(numSocio))
                {
                    pos = i;
                    break;
                }
            }
            if (mV[pos] != null)
            {
                int c = 0;
                for (int i = 0; i < mV[pos].length; i++)
                {
                    if (mV[pos][i].getStatus() == 'I')
                    {
                        c++;
                    }
                }
                if (c < 1)
                {
                    for (int i = 0; i < mV[pos].length; i++)
                    {
                        if (mV[pos][i].getStatus() == 'E')
                        {
                            return 1;
                        }
                    }
                } else
                {
                    return 0;
                }
            } else
            {
                return 0;
            }
        }
        return 0;
    }

    public static String iniciarViajeSocioToString(String numSocio)
    {
        if (arrSc != null)
        {
            int pos = -1;
            for (int i = 0; i < arrSc.length; i++)
            {
                if (arrSc[i].getNumSocio().equals(numSocio))
                {
                    pos = i;
                    break;
                }
            }
            if (mV[pos] != null)
            {
                int c = 0;
                for (int i = 0; i < mV[pos].length; i++)
                {
                    if (mV[pos][i].getStatus() == 'I')
                    {
                        c++;
                    }
                }
                if (c < 1)
                {
                    for (int i = 0; i < mV[pos].length; i++)
                    {
                        if (mV[pos][i].getStatus() == 'E')
                        {
                            String folio = mV[pos][i].getFolioCliente();
                            int posCliente = buscarCliente(folio);
                            return "Viaje en espera con " + arrCl[posCliente].getNom();

                        }
                    }
                } else
                {
                    return "Ya tiene un viaje iniciado, debe terminarlo primero para poder iniciar otro";
                }
            } else
            {
                return "No tiene ningun viaje asignado aun";

            }
        }
        return "";
    }

    public static void cancelarViajeSocio(String numSocio)
    {
        if (arrSc != null)
        {
            int pos = -1;
            for (int i = 0; i < arrSc.length; i++)
            {
                if (arrSc[i].getNumSocio().equals(numSocio))
                {
                    pos = i;
                    break;
                }
            }
            if (mV[pos] != null)
            {
                int c = 0;
                for (int i = 0; i < mV[pos].length; i++)
                {
                    if (mV[pos][i].getStatus() == 'E')
                    {
                        c++;
                    }
                }
                if (c == 1)
                {
                    for (int i = 0; i < mV[pos].length; i++)
                    {
                        if (mV[pos][i].getStatus() == 'E')
                        {
                            mV[pos][i].setStatus('C');
                            return;
                        }
                    }
                } else
                {
                    System.out.println("No hay viajes para cancelar");
                }
            } else
            {
                System.out.println("No tiene viajes asignados aun");
            }
        }
    }

    public static String cancelarViajeSocioToString(String numSocio)
    {
        if (arrSc != null)
        {
            int pos = -1;
            for (int i = 0; i < arrSc.length; i++)
            {
                if (arrSc[i].getNumSocio().equals(numSocio))
                {
                    pos = i;
                    break;
                }
            }
            if (mV[pos] != null)
            {
                int c = 0;
                for (int i = 0; i < mV[pos].length; i++)
                {
                    if (mV[pos][i].getStatus() == 'E')
                    {
                        c++;
                    }
                }
                if (c == 1)
                {
                    for (int i = 0; i < mV[pos].length; i++)
                    {
                        if (mV[pos][i].getStatus() == 'E')
                        {

                            return mV[pos][i].toString();
                        }
                    }
                } else
                {
                    return "No hay viajes para cancelar";
                }
            } else
            {
                return "No tiene viajes asignados aun";
            }
        }
        return "SIn viajes en espera";
    }

    public static boolean cancelarViajeSocio(String numSocio, boolean b)
    {
        if (arrSc != null)
        {
            int pos = -1;
            for (int i = 0; i < arrSc.length; i++)
            {
                if (arrSc[i].getNumSocio().equals(numSocio))
                {
                    pos = i;
                    break;
                }
            }
            if (mV[pos] != null)
            {
                int c = 0;
                for (int i = 0; i < mV[pos].length; i++)
                {
                    if (mV[pos][i].getStatus() == 'E')
                    {
                        c++;
                    }
                }
                if (c == 1)
                {
                    for (int i = 0; i < mV[pos].length; i++)
                    {
                        if (mV[pos][i].getStatus() == 'E')
                        {

                            return true;
                        }
                    }
                } else
                {
                    System.out.println("No hay viajes para cancelar");
                    return false;
                }
            } else
            {
                System.out.println("No tiene viajes asignados aun");
                return false;
            }
        }
        return false;
    }

    public static void terminarViajeSocio(String numSocio)
    {
        if (arrSc != null)
        {
            int pos = -1;
            for (int i = 0; i < arrSc.length; i++)
            {
                if (arrSc[i].getNumSocio().equals(numSocio))
                {
                    pos = i;
                    break;
                }
            }
            if (mV[pos] != null)
            {
                int c = 0;
                for (int i = 0; i < mV[pos].length; i++)
                {
                    if (mV[pos][i].getStatus() == 'I')
                    {
                        c++;
                    }
                }
                if (c == 1)
                {
                    for (int i = 0; i < mV[pos].length; i++)
                    {
                        if (mV[pos][i].getStatus() == 'I')
                        {
                            String folio = mV[pos][i].getFolioCliente();
                            int posCliente = buscarCliente(folio);
                            System.out.println("Su viaje iniciado con " + arrCl[posCliente].getNom() + " ha terminado");
                            mV[pos][i].setStatus('T');
                            return;
                        }
                    }
                    System.out.println("No existe ningun viaje iniciado para poder terminarlo");
                } else
                {
                    System.out.println("No hay viajes que se puedan terminar");
                }
            } else
            {
                System.out.println("No tiene ningun viaje asignado aun");
            }
        }
    }

    public static void consultarViajesSocio(String folio)
    {
        if (mV == null)
        {
            System.out.println("No hay socios registrados");
        } else
        {
            int pos = -1;
            for (int i = 0; i < arrSc.length; i++)
            {
                if (arrSc[i].getNumSocio().equals(folio))
                {
                    pos = i;
                    break;
                }
            }

            if (mV[pos] != null)
            {
                for (int j = 0; j < mV[pos].length; j++)
                {
                    System.out.println(mV[pos][j].toString());
                }
            } else
            {
                System.out.println("No hay viajes registrados");
            }

        }
    }

    public static void consultarGananciasSocio(String folio)
    {
        if (mV == null)
        {
            System.out.println("No hay socios registrados");
        } else
        {
            int pos = -1;
            for (int i = 0; i < arrSc.length; i++)
            {
                if (arrSc[i].getNumSocio().equals(folio))
                {
                    pos = i;
                    break;
                }
            }

            if (mV[pos] != null)
            {
                double ganancias = 0;
                for (int j = 0; j < mV[pos].length; j++)
                {
                    if (mV[pos][j].getStatus() == 'T')
                    {
                        ganancias += mV[pos][j].getMonto();
                    }
                }
                System.out.println("El total de las ganancias de todos tus viajes es igual a: " + ganancias);
            } else
            {
                System.out.println("No hay viajes registrados");
            }

        }
    }

    public static int pintaMenu(String mnu[], String tit)
    {
        System.out.println("===== " + tit + " ======");
        for (int i = 0; i < mnu.length; i++)
        {
            System.out.println((i + 1) + ".-" + mnu[i]);
        }
        System.out.println("Elige una opción:");
        return Lecturas.leerEntero(true);
    }

    public static boolean verificarFolioSocio(String folio)
    {
        if (arrSc != null)
        {
            for (int i = 0; i < arrSc.length; i++)
            {
                if (arrSc[i].getNumSocio().equals(folio))
                {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean verificarFolioCliente(String folio)
    {
        if (arrCl != null)
        {
            for (int i = 0; i < arrCl.length; i++)
            {
                if (arrCl[i].getFolioCliente().equals(folio))
                {
                    return true;
                }
            }
        }
        return false;
    }

    public static int buscarCliente(String folio)
    {
        if (arrCl != null)
        {
            for (int i = 0; i < arrCl.length; i++)
            {
                if (arrCl[i].getFolioCliente().equals(folio))
                {
                    return i;
                }
            }
        }
        return -1;
    }

    public static String buscarClienteNombre(int pos)
    {
        if (arrCl != null)
        {
            return arrCl[pos].getNom();
        }
        return "";
    }

    public static boolean verificarViajeIniciado(String folio)
    {
        if (mV != null)
        {
            for (int i = 0; i < mV.length; i++)
            {
                if (mV[i] != null)
                {
                    for (int j = 0; j < mV[i].length; j++)
                    {
                        if (mV[i][j].getFolioCliente().equals(folio) && (mV[i][j].getStatus() == 'E' || mV[i][j].getStatus() == 'I' || mV[i][j].getStatus() == 'S'))
                        {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public static String verificarViajereasignadoString(String folio)
    {
        if (mV != null)
        {
            for (int i = 0; i < mV.length; i++)
            {
                if (mV[i] != null)
                {
                    for (int j = 0; j < mV[i].length; j++)
                    {
                        if (mV[i][j].getFolioCliente().equals(folio) && (mV[i][j].getStatus() == 'E' || mV[i][j].getStatus() == 'S'))
                        {
                            return mV[i][j].toString();
                        }
                    }
                }
            }
        }
        return "";
    }

    public static boolean verificarViajeReasignado(String folio)
    {
        if (mV != null)
        {
            for (int i = 0; i < mV.length; i++)
            {
                if (mV[i] != null)
                {
                    for (int j = 0; j < mV[i].length; j++)
                    {
                        if (mV[i][j].getFolioCliente().equals(folio) && (mV[i][j].getStatus() == 'E' || mV[i][j].getStatus() == 'S'))
                        {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static void verificarSociosDiponibles(String folio)
    {
        if (mV != null)
        {
            for (int i = 0; i < mV.length; i++)
            {
                if (mV[i] != null && (mV[i][mV[i].length - 1].getStatus() == 'T' || mV[i][mV[i].length - 1].getStatus() == 'C'))
                {
                    System.out.println(arrSc[i].toString());
                }
            }
        }

    }

    public static String generarNumFolio()
    {
        String numFolio = "";
        for (int i = 0; i < 5; i++)
        {
            numFolio += String.valueOf(contNumFolio[i]);
        }
        aumentarNumFolio();
        return numFolio;
    }

    public static int[] aumentarNumFolio()
    {
        for (int i = 4; i > -1; i--)
        {
            if (contNumFolio[i] < 9)
            {
                contNumFolio[i]++;
                return contNumFolio;
            }
            contNumFolio[i] = 0;
        }
        contNumFolio = new int[contNumFolio.length + 1];
        contNumFolio[0] = 1;
        return contNumFolio;
    }

    public static int inicioSesion(Cliente arrCl[], String correo, String pass)
    {
        if (arrCl != null)
        {
            for (int i = 0; i < arrCl.length; i++)
            {
                if ((correo.equals(arrCl[i].getCorreo()) && (pass.equals(arrCl[i].getContrasenia()))))
                {
                    return i;
                }

            }
        } else
        {
            return -1;
        }
        return -1;
    }

    public static int inicioSesionS(Socio arrSc[], String correo, String pass)
    {
        if (arrSc != null)
        {
            for (int i = 0; i < arrSc.length; i++)
            {
                if ((correo.equals(arrSc[i].getCorreo()) && (pass.equals(arrSc[i].getContrasenia()))))
                {
                    return i;
                }

            }
        } else
        {

        }
        return -1;
    }

    public static void socioConMasIngresos()
    {
        int pos = 0;
        double ganancias = 0;
        double ganancias1 = 0;
        if (arrCl != null)
        {
            if (arrSc != null)
            {
                if (mV != null)
                {
                    if (mV[0] != null)
                    {
                        for (int j = 0; j < mV[0].length; j++)
                        {
                            if (mV[0][j].getStatus() == 'T')
                            {
                                ganancias += mV[0][j].getMonto();
                            }
                        }
                    }
                    for (int i = 1; i < mV[i].length; i++)
                    {
                        if (mV[i] != null)
                        {
                            for (int j = 0; j < mV[i].length; j++)
                            {
                                if (mV[i][j].getStatus() == 'T')
                                {
                                    ganancias1 += mV[i][j].getMonto();
                                }
                                if (ganancias1 > ganancias)
                                {
                                    ganancias = ganancias1;
                                    pos = i;
                                }
                            }
                        }
                    }
                    System.out.println("El socio con mas ingresos es " + arrSc[pos] + " con un ingreso total de " + ganancias);
                } else
                {
                    System.out.println("No hay viajes registrados");
                }
            } else
            {
                System.out.println("No hay socios registrados");
            }
        } else
        {
            System.out.println("No hay clientes registrados por lo que no existen viajes realizados");
        }
    }

    public static void viajesEnEjecucion()
    {
        int pos = 0;
        System.out.println("..........Viajes en ejecución..........");
        System.out.println("Socio\tCliente\tOrigen\tDestino\t");
        if (arrCl != null)
        {
            if (arrSc != null)
            {
                if (mV != null)
                {
                    for (int i = 0; i < mV.length; i++)
                    {
                        for (int j = 0; j < mV[i].length; j++)
                        {
                            for (int k = 0; k < arrCl.length; k++)
                            {
                                if (arrCl[k].getFolioCliente().equals(mV[i][j].getFolioCliente()))
                                {
                                    pos = k;
                                }
                            }
                            if (mV[i][j].getStatus() == 'I')
                            {
                                System.out.println(arrSc[i].getNom() + "\t" + arrCl[pos].getNom() + "\t" + mV[i][j].getOrigen() + "\t" + mV[i][j].getDestino());
                            }
                        }
                    }
                } else
                {
                    System.out.println("No hay viajes registrados");
                }
            } else
            {
                System.out.println("No hay socios registrados");
            }
        } else
        {
            System.out.println("No hay clientes registrados");
        }
    }

    public static void socioConMasViajesCancelados()
    {
        int ban = 0;
        int ban1 = 0;
        int pos = 0;
        if (arrCl != null)
        {
            if (arrSc != null)
            {
                if (mV != null)
                {
                    for (int i = 0; i < mV.length; i++)
                    {
                        if (mV[i] != null)
                        {
                            for (int j = 0; j < mV[i].length; j++)
                            {
                                if (mV[i][j].getStatus() == 'C')
                                {
                                    ban1++;
                                }
                            }
                            if (ban1 > ban)
                            {
                                ban = ban1;
                                pos = i;
                            }
                        }
                    }
                    System.out.println("El socio con mas viajes cancelados es " + arrSc[pos] + "\nCon un total de " + ban + " viajes cancelados");
                } else
                {
                    System.out.println("No hay viajes registrados");
                }
            } else
            {
                System.out.println("No hay socios registrados");
            }
        } else
        {
            System.out.println("No hay socios registrados");
        }
    }
}
