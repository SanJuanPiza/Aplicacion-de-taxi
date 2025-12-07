///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
// */
//package manipulacion;
//
///**
// *
// * @author Cristo
// */
//public class prbViajes
//{
//
//    /**
//     * @param args the command line arguments
//     */
//    public static void main(String[] args)
//    {
////        Cliente arrCl[] = null;
////        Socio arrSc[] = null;
////        Viaje mV[][] = null;
////        
////        arrCl = (Cliente[]) ManipulaArchivos.carga("Cliente.dat", true);
////        if (arrCl == null)
////        {
////            arrCl = new Cliente[0];
////        }
////        try
////        {
////            Cliente.setCons((int) ManipulaArchivos.carga("FoliosCliente.dat"));
////        } catch (Exception e)
////        {
////            Cliente.setCons(0);
////        }
////        
////        arrSc = (Socio[]) ManipulaArchivos.carga("Socio.dat", true);
////        if (arrSc == null)
////        {
////            arrSc = new Socio[0];
////        }
////        try
////        {
////            Socio.setCons((int) ManipulaArchivos.carga("FoliosSocios.dat"));
////        } catch (Exception e)
////        {
////            Socio.setCons(0);
////        }
////        
////        mV = (Viaje[][]) ManipulaArchivos.carga("Viajes.dat", true);
////        if (mV == null || mV.length != arrCl.length)
////        {
////            mV = new Viaje[arrCl.length][];
////        }
//         
//        String[] mnu1 =
//        {
//            "Socio", "Cliente", "Salir"
//        };
//        String[] mnu2 =
//        {
//            "Iniciar sesión", "Registrarse", "Regresar"
//        };
//        String[] mnuCliente =
//        {
//            "Solicitar viaje", "Cancelar viaje", "Consultar viajes", "Consultar gastos", "Reasignar viaje", "Regresar"
//        };
//        String[] mnuSocio =
//        {
//            "Modificar datos", "Iniciar viaje", "Cancelar viaje", "Terminar viaje", "Consultar viajes", "Consultar ganancias", "Regresar"
//        };
//        
//        int opc1, opc2, opc3;
//
//        do
//        {
//            opc1 = MnpScv.pintaMenu(mnu1, "Ingresar como:");
//            switch (opc1)
//            {
//                case 1, 2:
//
//                    do
//                    {
//                        opc2 = MnpScv.pintaMenu(mnu2, "Bienvenido");
//                        switch (opc2)
//                        {
//                            case 1:
//                                String folio;
//
//                                System.out.println("Ingresa tu folio");
//                                folio = Lecturas.leerCadena();
//                                while ((!MnpScv.verificarFolioSocio(folio) && !MnpScv.verificarFolioCliente(folio) && opc2 != 3))
//                                {
//                                    System.out.println("Folio no encontrado");
//                                    System.out.println("Si no tiene cuenta presione 2 para registrarse, de otra manera vuelva a ingresar su folio");
//                                    folio = Lecturas.leerCadena();
//                                    if ("2".equals(folio))
//                                    {
//                                        opc2 = 3;
//                                    }
//
//                                }
//                                if (opc2 == 3)
//                                {
//                                    break;
//                                }
//                                if (opc1 == 1)
//                                {
//                                    do
//                                    {
//                                        opc3 = MnpScv.pintaMenu(mnuSocio, "Selecciona una opcion");
//                                        switch (opc3)
//                                        {
//                                            case 1:
//                                                MnpScv.modificarDatos(folio);
//                                                break;
//                                            case 2:
//                                                MnpScv.iniciarViajeSocio(folio);
//                                                break;
//                                            case 3:
//                                                MnpScv.cancelarViajeSocio(folio);
//                                                break;
//                                            case 4:
//                                                MnpScv.terminarViajeSocio(folio);
//                                                break;
//                                            case 5:
//                                                MnpScv.consultarViajesSocio(folio);
//                                                break;
//                                            case 6:
//                                                MnpScv.consultarGananciasSocio(folio);
//                                                break;
//                                            case 7:
//                                                System.out.println("Regresando....");
//                                                break;
//                                            default:
//                                                System.out.println("Opcion no valida");
//                                        }
//
//                                    } while (opc3 != 7);
//                                    break;
//                                } else
//                                {
//                                    do
//                                    {
//                                        opc3 = MnpScv.pintaMenu(mnuCliente, "Selecciona un opcion");
//                                        switch (opc3)
//                                        {
//                                            case 1:
//                                                MnpScv.solicitarViaje(folio);
//                                                break;
//                                            case 2:
//                                                MnpScv.cancelarViajeCliente(folio);
//                                                break;
//                                            case 3:
//                                                MnpScv.consultarViajesCliente(folio);
//                                                break;
//                                            case 4:
//                                                MnpScv.consultarGastosCliente(folio);
//                                                break;
//                                            case 5:
//                                                MnpScv.reasignarViaje(folio);
//                                                break;
//                                            case 6:
//                                                System.out.println("Regresando...");
//                                                break;
//                                            default:
//                                                System.out.println("Opcion no valida");
//                                        }
//                                    } while (opc3 != 6);
//                                    break;
//                                }
//                            case 2:
//                                if (opc1 == 1)
//                                {
//                                    MnpScv.registrarSocio();
//                                } else
//                                {
//                                    MnpScv.registrarCliente();
//                                }
//                                break;
//                        }
//                    } while (opc2 != 3);
//
//                case 3:
//                    System.out.println("Saliendo...");
//                    break;
//                default:
//                    System.out.println("Opcion no valida");
//                    break;
//            }
//        } while (opc1 != 3);
//
////        ManipulaArchivos.guarda(arrCl, "Clientes.dat");
////        ManipulaArchivos.guarda(arrSc, "Socio.dat");
////        ManipulaArchivos.guarda(mV, "viajes.dat");
//
//    }
//}
