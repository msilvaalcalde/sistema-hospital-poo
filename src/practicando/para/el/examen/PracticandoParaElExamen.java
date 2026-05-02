/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practicando.para.el.examen;

import java.time.LocalDate;
import java.util.Scanner;

/**
 *
 * @author marantonio55
 */
public class PracticandoParaElExamen {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        ControlPaciente control=new ControlPaciente();
        
        String respuesta= "SI";
        while(respuesta.equalsIgnoreCase("SI"))
        {
            try
            {
                System.out.println("/////Registro de Pacientes//////");
                System.out.println("Nombre");
                String nombre=sc.nextLine();

                System.out.println("Apellido paterno");
                String apellidoPaterno=sc.nextLine();

                System.out.println("Apellido materno");
                String apellidoMaterno=sc.nextLine();

                System.out.println("Tipo de documento (DNI/CE): ");
                String tipoDocumento=sc.nextLine();

                System.out.println("Numero de documento: ");
                String nroDocumento=sc.nextLine();

                if(nroDocumento.length()< 8)
                {
                    throw new Exception("Documento invalido");

                }

                System.out.println("Fecha de nacimiento (AAAA-MM-DD): ");
                String fechaTexto=sc.nextLine();

                LocalDate fechaNacimiento = LocalDate.parse(fechaTexto);

                System.out.println("Tipo de sangre: ");
                String tipoSangre=sc.nextLine();

                System.out.println("Alergias: ");
                String alergias=sc.nextLine();

                System.out.println("Celular: ");
                String celular=sc.nextLine();

                if(celular.length()!=9)
                {
                    throw new Exception("Complete los 9 dijitos.");
                }

                System.out.println("Correo: ");
                String correo=sc.nextLine();

                if(!correo.contains("@"))
                {
                    throw new Exception("Correo erroneo.");
                }

                Paciente p = new Paciente();

                p.setNombre(nombre);
                p.setApellidoPaterno(apellidoPaterno);
                p.setApellidoMaterno(apellidoMaterno);
                p.setTipoDocumento(tipoDocumento);
                p.setNroDocumento(nroDocumento);
                p.setFechaNacimiento(fechaNacimiento);
                p.setTipoSangre(tipoSangre);
                p.setAlergias(alergias);
                p.setCelular(celular);
                p.setCorreo(correo);

                control.agregarPacientes(p);

                System.out.println("Paciente registrado con exito. ");




            } catch(Exception e)
            {
                System.out.println("Error: " + e.getMessage());
            }
            
        System.out.println("Desea registrar a un paciente nuevo (SI/NO): ");
        respuesta=sc.nextLine();
        
        }
        System.out.println("\n =------Lista de Pacientes------");
        control.listarPaciente();
        
        sc.close();
    }
    
}
