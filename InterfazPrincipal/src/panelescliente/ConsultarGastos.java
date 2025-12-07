/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package panelescliente;

import Interfaces.VntnLogin;
import Interfaces.VntnRegistroC;
import Interfaces.VntnRegistroS;
import cjb.ci.Validaciones;
import clases.Cliente;
import clases.ManipulaArchivos;
import java.awt.Color;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import manipulacion.MnpScv;

/**
 *
 * @author user
 */
public class ConsultarGastos extends javax.swing.JPanel
{

    public static Cliente arrCl[] = null;

    /**
     * Creates new form principal
     */
    public ConsultarGastos()
    {
        initComponents();
    }

    private void actualizarCampoTexto(JTextField campo, String textoPorDefecto)
    {
        if (campo.getText().equals(textoPorDefecto))
        {
            campo.setText("");
            campo.setForeground(Color.BLACK);
        } else if (campo.getText().isEmpty())
        {
            campo.setForeground(Color.BLACK);
        }
    }

    private void cargarDatos()
    {
//        JOptionPane.showMessageDialog(this,
//                                "El total de sus gastos es igual a $" ,
//                                "Gastos totales",
//                                JOptionPane.INFORMATION_MESSAGE);
//        arrCl = (Cliente[]) ManipulaArchivos.carga("Clientes.dat", true);
//        if (arrCl == null)
//        {
//            arrCl = new Cliente[0];
//        }
//        try
//        {
//            Cliente.setCons((int) ManipulaArchivos.carga("FoliosCliente.dat"));
//        } catch (Exception e)
//        {
//            Cliente.setCons(0);
//        }
        if (VntnRegistroC.arrCl != null)
        {
            for (int l = 0; l < VntnRegistroC.arrCl.length; l++)
            {
                if (VntnRegistroC.arrCl[l].getFolioCliente().equals(VntnLogin.folio))
                {
                    DefaultTableModel modelo = (DefaultTableModel) tablaViajes.getModel();
                    modelo.setRowCount(0);

                    if (VntnRegistroS.mV == null)
                    {
                        modelo.addRow(new Object[]
                        {
                            "Sin datos", "Sin datos", "Sin datos", "Sin datos"
                        });
                    } else
                    {
                        int contador = 0;
                        for (int i = 0; i < VntnRegistroS.mV.length; i++)
                        {
                            if (VntnRegistroS.mV[i] != null)
                            {
                                for (int j = 0; j < VntnRegistroS.mV[i].length; j++)
                                {
                                    if (VntnRegistroS.mV[i][j].getFolioCliente().equals(VntnLogin.folio))
                                    {
                                        contador++;
                                        String fecha = VntnRegistroS.mV[i][j].getFecha();
                                        String destino = VntnRegistroS.mV[i][j].getDestino();
                                        double costo = VntnRegistroS.mV[i][j].getMonto();
                                        char estado = VntnRegistroS.mV[i][j].getStatus();

                                        modelo.addRow(new Object[]
                                        {
                                            fecha, destino, costo, estado
                                        });
                                    }
                                }
                            }
                        }

                        if (contador == 0)
                        {
                            modelo.addRow(new Object[]
                            {
                                "Sin viajes", "Sin viajes", "Sin viajes", "Sin viajes"
                            });
                        }
                    }
                    tablaViajes.repaint();

                    double gastoTotal = consultarGastosClienteTotal(VntnLogin.folio);
                    if (gastoTotal > 0)
                    {
                        JOptionPane.showMessageDialog(this,
                                "El total de sus gastos es igual a $" + gastoTotal,
                                "Gastos totales",
                                JOptionPane.INFORMATION_MESSAGE);
                    } else
                    {
                        JOptionPane.showMessageDialog(this,
                                "No se encontraron gastos registrados",
                                "Gastos totales",
                                JOptionPane.INFORMATION_MESSAGE);
                    }
                } 
            }
        }

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents()
    {

        bckg = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaViajes = new javax.swing.JTable();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator3 = new javax.swing.JSeparator();
        jSeparator4 = new javax.swing.JSeparator();
        jSeparator5 = new javax.swing.JSeparator();
        jSeparator6 = new javax.swing.JSeparator();
        btnConsultar = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(750, 430));

        bckg.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI Semibold", 1, 24)); // NOI18N
        jLabel1.setText("Registro de Gastos");

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Carro icono.jpg"))); // NOI18N

        tablaViajes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][]
            {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String []
            {
                "Fecha del viaje", "Destino", "Costo", "Estado"
            }
        )
        {
            boolean[] canEdit = new boolean []
            {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex)
            {
                return canEdit [columnIndex];
            }
        });
        tablaViajes.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_NEXT_COLUMN);
        jScrollPane1.setViewportView(tablaViajes);

        jSeparator1.setForeground(new java.awt.Color(138, 52, 71));
        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jSeparator2.setForeground(new java.awt.Color(182, 150, 3));
        jSeparator2.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jSeparator3.setForeground(new java.awt.Color(138, 52, 71));
        jSeparator3.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jSeparator4.setForeground(new java.awt.Color(138, 52, 71));
        jSeparator4.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jSeparator5.setForeground(new java.awt.Color(182, 150, 3));
        jSeparator5.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jSeparator6.setForeground(new java.awt.Color(138, 52, 71));
        jSeparator6.setOrientation(javax.swing.SwingConstants.VERTICAL);

        btnConsultar.setText("Consultar");
        btnConsultar.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                btnConsultarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout bckgLayout = new javax.swing.GroupLayout(bckg);
        bckg.setLayout(bckgLayout);
        bckgLayout.setHorizontalGroup(
            bckgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bckgLayout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addComponent(jSeparator1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator3)
                .addGroup(bckgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(bckgLayout.createSequentialGroup()
                        .addGroup(bckgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(bckgLayout.createSequentialGroup()
                                .addGap(254, 254, 254)
                                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(203, 203, 203))
                            .addGroup(bckgLayout.createSequentialGroup()
                                .addGap(189, 189, 189)
                                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(119, 119, 119))
                            .addGroup(bckgLayout.createSequentialGroup()
                                .addGap(60, 60, 60)
                                .addComponent(jScrollPane1)))
                        .addGap(85, 85, 85))
                    .addGroup(bckgLayout.createSequentialGroup()
                        .addGap(243, 243, 243)
                        .addComponent(btnConsultar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(jSeparator4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator6, javax.swing.GroupLayout.DEFAULT_SIZE, 2, Short.MAX_VALUE)
                .addGap(41, 41, 41))
        );
        bckgLayout.setVerticalGroup(
            bckgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bckgLayout.createSequentialGroup()
                .addGroup(bckgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(bckgLayout.createSequentialGroup()
                        .addGap(72, 72, 72)
                        .addComponent(jSeparator2, javax.swing.GroupLayout.DEFAULT_SIZE, 310, Short.MAX_VALUE)
                        .addGap(72, 72, 72))
                    .addGroup(bckgLayout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addComponent(jSeparator3, javax.swing.GroupLayout.DEFAULT_SIZE, 390, Short.MAX_VALUE)
                        .addGap(22, 22, 22))
                    .addGroup(bckgLayout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(bckgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(bckgLayout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addGroup(bckgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jSeparator4, javax.swing.GroupLayout.DEFAULT_SIZE, 412, Short.MAX_VALUE)
                                    .addGroup(bckgLayout.createSequentialGroup()
                                        .addComponent(jSeparator5, javax.swing.GroupLayout.DEFAULT_SIZE, 352, Short.MAX_VALUE)
                                        .addGap(60, 60, 60))
                                    .addGroup(bckgLayout.createSequentialGroup()
                                        .addGap(30, 30, 30)
                                        .addComponent(jSeparator6, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
                                        .addGap(2, 2, 2))))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, bckgLayout.createSequentialGroup()
                                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(66, 66, 66)
                                .addComponent(btnConsultar)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 71, Short.MAX_VALUE)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 95, Short.MAX_VALUE)
                                .addGap(48, 48, 48))
                            .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE))))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(bckg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bckg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_btnConsultarActionPerformed
    {//GEN-HEADEREND:event_btnConsultarActionPerformed
        cargarDatos();
    }//GEN-LAST:event_btnConsultarActionPerformed

       public static double consultarGastosClienteTotal(String folio)
    {
        if (VntnRegistroS.mV == null)
        {
            System.out.println("No hay viajes registrados");
            return 0;
        } else
        {
            double gastosTotales = 0;
            int c = 0;
            for (int i = 0; i < VntnRegistroS.mV.length; i++)
            {
                if (VntnRegistroS.mV[i] != null)
                {
                    for (int j = 0; j < VntnRegistroS.mV[i].length; j++)
                    {
                        if (VntnRegistroS.mV[i][j].getFolioCliente().equals(folio) && VntnRegistroS.mV[i][j].getStatus() == 'T')
                        {
                            c++;
                            gastosTotales += VntnRegistroS.mV[i][j].getMonto();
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

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bckg;
    private javax.swing.JButton btnConsultar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JTable tablaViajes;
    // End of variables declaration//GEN-END:variables
}
