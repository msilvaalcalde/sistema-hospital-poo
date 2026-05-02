/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicando.para.el.examen;

import java.util.ArrayList;

/**
 *
 * @author marantonio55
 */
public class ControlPaciente {

    private ArrayList<Paciente> listaPacientes;
    
    public ControlPaciente() {
        listaPacientes= new ArrayList<>();
    }
    
    public void agregarPacientes(Paciente paciente)
    {
        listaPacientes.add(paciente);
    }
    
    public void listarPaciente()
    {
        if(listaPacientes.isEmpty())
        {
            System.out.println("No hay pacientes registrados");
        }
        else 
        {
            for(Paciente paciente : listaPacientes )
            {
                System.out.println(paciente.mostrarDatos());
            }
        }
    }
}
