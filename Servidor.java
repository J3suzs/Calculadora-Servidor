import java.net.*;
import java.io.*;

public class Servidor {
    public Servidor() {
        try (ServerSocket ss = new ServerSocket(5001)) {
            System.out.println("Servidor corriendo...");
            Socket miSocket = ss.accept();
            try (
                DataInputStream dis = new DataInputStream(miSocket.getInputStream());
                DataOutputStream dos = new DataOutputStream(miSocket.getOutputStream())
            ) {
                System.out.println("Mandando menú");
                dos.writeUTF("Elija la operacion que desea realizar: ");
                dos.writeUTF("1.-Suma de números\n2.-Seno\n3.-Coseno\n4.-Raiz cuadrada\n5.-Elevar una base a una potencia");
                int op = dis.readInt();
                System.out.println("Recibiendo la opcion elegida....");
                System.out.println("la opcion elegida es: " + op);
                switch (op) {
                    case 1:
                        System.out.println("1.-Suma de numeros...");
                        dos.writeUTF("Que cantidad de numeros desea sumar:");
                        int cant = dis.readInt();
                        double sum = 0;
                        for (int i = 0; i < cant; i++) {
                            dos.writeUTF("Ingrese el número #" + (i + 1));
                            double num = dis.readDouble();
                            sum += num;
                        }
                        dos.writeUTF("La suma de los numeros es: " + sum);
                        break;

                    case 2:
                        System.out.println("2.-Seno...");
                        dos.writeUTF("Ingrese el numero a calcular el seno");
                        double sen = dis.readDouble();
                        dos.writeUTF("El seno de: " + sen + " Es " + Math.sin(sen));
                        break;

                    case 3:
                        System.out.println("3.-Coseno...");
                        dos.writeUTF("Ingrese el numero a calcular el coseno");
                        double cos = dis.readDouble();
                        dos.writeUTF("El coseno de: " + cos + " Es: " + Math.cos(cos));
                        break;

                    case 4:
                        System.out.println("4.-Raiz cuadrada...");
                        dos.writeUTF("Ingrese el numero a calcular la raiz");
                        double raiz = dis.readDouble();
                        if (raiz >= 0) {
                            dos.writeUTF("La raiz de " + raiz + " es " + Math.sqrt(raiz));
                        } else {
                            dos.writeUTF("Tas mal chavo, es negativa");
                        }
                        break;

                    case 5:
                        System.out.println("5.-Potencia...");
                        dos.writeUTF("Ingrese el numero que desea elevar");
                        double base = dis.readDouble();
                        dos.writeUTF("Ingrese a que numero desea elevarlo");
                        int po = dis.readInt();
                        dos.writeUTF("El numero " + base + " elevado a la " + po + " es: " + Math.pow(base, po));
                        break;

                    default:
                        dos.writeUTF("Opción no válida.");
                        break;
                }
            } catch (Exception e) {
                System.err.println("Error");
                e.printStackTrace();
            }
        } catch (Exception e) {
            System.err.println("Error en el servidor:");
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        new Servidor();
    }
}
