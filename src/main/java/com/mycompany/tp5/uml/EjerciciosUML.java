/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tp5.uml;

/**
 *
 * @author Martin
 */
public class EjerciciosUML {

    public static void main(String[] args) {
        
       // Pasaporte - Foto - Titular//
      
       //titular titular = new titular("Nidia Samaniego" , 92860317);
       //pasaporte pasaporte;
       //pasaporte = new pasaporte (2345870 , "23/07/2024" ,"imagenFoto1", " JPG");
       
       //pasaporte.setTitular(titular); // asociacion bidireccional
       
       //System.out.println("Titular: " + titular.getNombre() + ", DNI: " + titular.getDni());
       //System.out.println("Pasaporte N°: " + pasaporte.getNumero() + ", Fecha emisión: " + pasaporte.getFechaEmision());
       //System.out.println("Foto Imagen: " + pasaporte.getFoto().getImagen() + pasaporte.getFoto().getFormato());
      
       // Celular - Batería - Usuario
       
       //Bateria V4 = new Bateria ("LiHV", "4.35V");
       //celular equipo = new celular (23124567, "Motorola", "ZT67",V4 );
       //usuario Usuario = new usuario ("Nidia", 30860317);
        
       //equipo.setUsuario(Usuario);// asociacion bidireccional
       //equipo.mostrarCelular();
        
       // Libro - Autor - Editorial 
       
       //autor autor1 = new autor("Espido Freire", "Española");
       //editorial editorial1= new editorial ("ANAYA","C. de Valentín Beato, 21, San Blas-Canillejas, 28037 Madrid, España");
       //libro libro1 = new libro ("El Chico de la flecha", 34569873, editorial1);
        
       //libro1.setAutor(autor1); // asociacion 1 a 1 
       //libro1.mostrarAutor();
       
       
       // TarjetaDeCrédito - Cliente - Banco 
       
       //cliente cliente1 = new cliente("Martin Perez",34678576);
       //banco banco1 = new banco("BBVA",703456789);
       //tarjeta tarjeta1 = new tarjeta(463498764,"05-28",banco1);
       
       //tarjeta1.setCliente(cliente1); //asociacion bidireccional
       //cliente1.setTarjeta(tarjeta1);
       
       //System.out.println(" Numero de tarjeta: " + tarjeta1.getNumero()+ " vencimiento : " + tarjeta1.getFechaVencimiento());
       //System.out.println(" banco: " + banco1.getNombre() + " CUIT : " + banco1.getCuit());
       //System.out.println(" Cliente asociado a tarjeta: " + tarjeta1.getCliente().getNombre());
       //System.out.println(" Tarjeta asociada a Cliente: " + cliente1.getTarjeta().getNumero());
       
       
       // Computadora - PlacaMadre - Propietario
       
       //propietario propietario = new propietario ("Nidia", 30860456);
       //computadora pc1 = new computadora ("HP", 234567,"ARG3456FV", 2345);
       
       //pc1.setPropietario(propietario); // asociacion bidireccional
       //propietario.setComputadora(pc1);
       
       //System.out.println("Datos de la PC: " + pc1.getMarca() + " Nro. Serie: " + pc1.getNumeroSerie());
       //System.out.println("Datos Placa Madre:  Modelo " + pc1.getPlacaMadre().getModelo() + " Chipset: " + pc1.getPlacaMadre().getChipset());
       //System.out.println("Propietario asociado a pc: " + pc1.getPropietario().getNombre()+ " DNI : " + pc1.getPropietario().getDni());
       //System.out.println("PC asociado al propietario : " + propietario.getComputadora().getMarca() + " Nro. Serie : " + propietario.getComputadora().getNumeroSerie());
    
       // Reserva - Cliente - Mesa
       
       //cliente1 cliente = new cliente1("Martin Perez", 4563478);
       //mesa mesa1 = new mesa(17, 6);
       //reserva reserva1 = new reserva("23-4-25", "20:30", mesa1);
       
       //reserva1.setCliente1(cliente); // asociacion 1 1 
       //reserva1.mostrarReserva();
       
       // Vehículo - Motor - Conductor
       
       //motor motor = new motor(" Naftero", 872347);
       //conductor conductor = new conductor ("Martin Perez", 2349056);
       //vehiculo vehiculo = new vehiculo("AS2345TY", "ETIOS", motor);
       
       //vehiculo.setConductor(conductor); // asociacion bidireccional
       //conductor.setVehiculo(vehiculo);
       
       //vehiculo.datosVehiculo();
       //System.out.println("Vehiculo asociado a conductor: " + conductor.getNombre());
       //System.out.println("Conductor asociado a vehiculo: " + vehiculo.getPatente());
       
       // Documento - FirmaDigital - Usuario
       
       //usuario1 usuario1 = new usuario1 ("Martn perez", "holamundo@gmail.com");
       //documento documento = new documento("Procurador", "documento pdf", 345678, "22-09-25", usuario1);
       
       //documento.datosDocumento();
       
       
       // CitaMédica - Paciente - Profesional 
       
       //paciente paciente = new paciente("Martin Perez", "Medicus");
       //profecional profecional = new profecional("Carlos Dozo", "Traumatologo");
       //citaMedica citaMedica = new citaMedica("29-09-25", "20:30 Hs");
       
       //citaMedica.setPaciente(paciente); // asociacion 1 1 
       //citaMedica.setProfecional(profecional);
       
       //citaMedica.mostrarCita();
       
       //  Cuenta Bancaria - Clave Seguridad - Titular
       
       //titular1 titular1 = new titular1 ("Martin Perez", 30789564);
       //cuentaBanco cuentaBanco = new cuentaBanco(3456789, 35690.87, 4576, "23-04-25");
       
       //titular1.setCuentaBanco(cuentaBanco); // asociacion bidireccional
       //cuentaBanco.setTitular1(titular1);
       
       //cuentaBanco.datoBanco();
       
       // Ejercicios de Dependencia de Uso 

       //Reproductor - Canción – Artista
       
       
       //cancion cancion1 = new cancion("when you are smiling");
       //artista art = new artista("Louis Armstrong", "Jazz");
       //reproductor reproductor1 = new reproductor();
       
       //cancion1.setArtista(art); //asociacion 1 1 
       //reproductor1.reproducir(cancion1);
       //System.out.println(art.getNombre() + " " + art.getGenero()); 
       
       // Impuesto - Contribuyente - Calculadora 
       
       //impuesto impuesto = new impuesto(56789);
       //contribuyente contribuyente = new contribuyente("Martin Perez", 304569876);
       //calculadora calculadora = new calculadora ();
       
       //impuesto.setContribuyente(contribuyente); // asociacion 1 1 
       //calculadora.calculadora(impuesto);
       //System.out.println(contribuyente.getNombre() + " " + contribuyente.getCuil()); 
       
       
       // Ejercicios de Dependencia de Creación

       //  GeneradorQR - Usuario - CódigoQR
       
       //codigoQr codigoQr = new codigoQr (3456789);
       //generadorQr generadorQr = new generadorQr();
       //usuario2 usuario2 = generadorQr.generador("Juan Perez", "juan@example.com");
       
       //codigoQr.setUsuario2(usuario2); // asociadion 1 1 
       //System.out.println("Código QR valor: " + codigoQr.getValor());
       //System.out.println("Usuario asociado: " + codigoQr.getUsuario2().getNombre());
       
       // Editor Video - Proyecto – Render
       
       Proyecto proyecto = new Proyecto("Mi Video", 120);
       EditorVideo editor = new EditorVideo();
       editor.exportar("MP4", proyecto);
     
       
       

       
      }

  
    }
 

