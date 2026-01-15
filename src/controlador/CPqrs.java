/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.Pqrs;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author JEHS-PCX
 */
public class CPqrs {

    public void Registar(Pqrs nueva) throws IOException {
        String ruta = "Clientes.txt";
        FileWriter BaseDeDatos = new FileWriter(ruta, true);
        BaseDeDatos.append("::" + nueva.getSucursal() + nueva.getCodigo() + "::" + nueva.getCliente() + "::" + nueva.getFecha() + "\r\n");
        BaseDeDatos.close();
    }
}
