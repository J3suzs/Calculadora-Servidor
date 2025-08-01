import java.net.*;
import java.io.*;
import java.util.Scanner;

public class Cliente {
    public Cliente() {
        try (
            Socket miSocket = new Socket("localhost", 5001);
            DataInputStream dis = new DataInputStream(miSocket.getInputStream());
            DataOutputStream dos = new DataOutputStream(miSocket.getOutputStream());
            Scanner sc = new Scanner(System.in)
        ) {
            System.out.println("Cliente corriendo...");

            System.out.println(dis.readUTF()); 
            System.out.println(dis.readUTF());
            int op = sc.nextInt();
            dos.writeInt(op);

            switch (op) {
                case 1:
                    System.out.println(dis.readUTF()); 
                    int cant = sc.nextInt();
                    dos.writeInt(cant);

                    for (int i = 0; i < cant; i++) {
                        System.out.println(dis.readUTF()); 
                        double num = sc.nextDouble();
                        dos.writeDouble(num);
                    }
                    System.out.println(dis.readUTF()); 
                    break;

                case 2:
                    System.out.println(dis.readUTF());
                    double sen = sc.nextDouble();
                    dos.writeDouble(sen);
                    System.out.println(dis.readUTF());
                    break;

                case 3:
                    System.out.println(dis.readUTF());
                    double cos = sc.nextDouble();
                    dos.writeDouble(cos);
                    System.out.println(dis.readUTF());
                    break;

                case 4:
                    System.out.println(dis.readUTF());
                    double raiz = sc.nextDouble();
                    dos.writeDouble(raiz);
                    System.out.println(dis.readUTF());
                    break;

                case 5:
                    System.out.println(dis.readUTF());
                    double base = sc.nextDouble();
                    dos.writeDouble(base);

                    System.out.println(dis.readUTF());
                    int po = sc.nextInt();
                    dos.writeInt(po);

                    System.out.println(dis.readUTF());
                    break;

                default:
                    System.out.println(dis.readUTF()); 
                    break;
            }

        } catch (Exception e) {
            System.err.println("Error en el cliente:");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Cliente();
    }
}
