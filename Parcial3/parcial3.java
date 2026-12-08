import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
public class parcial3 {
public static void main(String[] args) throws IOException {
Scanner teclado=new Scanner(System.in);
String[] peliculas=new String[5];
char[][][] sala=new char[5][5][5];
int[] vendidas=new int[5];
int cantidad=0,opcion=0,p,fila,columna,total=0;
final int precio=12000;
while(opcion!=7){
System.out.println("1. Registrar película\n2. Ver cartelera\n3. Comprar entrada\n4. Ver estado de la sala\n5. Consultar ingresos\n6. Generar respaldo TXT\n7. Salir");
System.out.println("Ingrese una opción:");
opcion=teclado.nextInt();
teclado.nextLine();
switch(opcion){
case 1:
if(cantidad==5){System.out.println("Cartelera llena");break;}
System.out.println("Ingrese el nombre de la película:");
peliculas[cantidad]=teclado.nextLine();
if(peliculas[cantidad].equals("")){System.out.println("Nombre inválido");break;}
for(int i=0;i<5;i++)
for(int j=0;j<5;j++) sala[cantidad][i][j]='D';
cantidad++;
System.out.println("Película registrada");
break;
case 2: case 3: case 4:
if(cantidad==0){System.out.println("No hay películas registradas");break;}
for(int i=0;i<cantidad;i++) System.out.println((i+1)+". "+peliculas[i]);
if(opcion==2) break;
if(opcion==3 && cantidad<3){System.out.println("Registre mínimo 3 películas");break;}
System.out.println("Seleccione la película:");
p=teclado.nextInt()-1;
if(p<0 || p>=cantidad){System.out.println("Película inválida");break;}
System.out.println("D = Disponible, O = Ocupado\n   1 2 3 4 5");
for(int i=0;i<5;i++){
System.out.print((i+1)+"  ");
for(int j=0;j<5;j++) System.out.print(sala[p][i][j]+" ");
System.out.println();
}
System.out.println("Asientos disponibles: "+(25-vendidas[p]));
if(opcion==4) break;
if(vendidas[p]==25){System.out.println("Sala llena");break;}
System.out.println("Ingrese la fila:");
fila=teclado.nextInt()-1;
System.out.println("Ingrese la columna:");
columna=teclado.nextInt()-1;
if(fila<0 || fila>=5 || columna<0 || columna>=5) System.out.println("Asiento inválido");
else if(sala[p][fila][columna]=='O') System.out.println("Asiento ocupado");
else{
sala[p][fila][columna]='O';
vendidas[p]++;
total++;
System.out.println("Entrada vendida. Valor: $"+precio);
}
break;
case 5:
System.out.println("Entradas vendidas: "+total+"\nAsientos disponibles: "+(cantidad*25-total)+"\nIngresos: $"+(total*precio));
break;
case 6: case 7:
BufferedWriter bw=new BufferedWriter(new FileWriter("C:/Users/soyol/Desktop/ventas.txt"));
bw.write("REPORTE CINEUNIAJC\nD = Disponible, O = Ocupado\n");
for(int i=0;i<cantidad;i++){
bw.write("\nPelícula: "+peliculas[i]+"\nEntradas vendidas: "+vendidas[i]+"\nAsientos disponibles: "+(25-vendidas[i])+"\nIngresos: $"+(vendidas[i]*precio)+"\n   1 2 3 4 5\n");
for(int f=0;f<5;f++){
bw.write((f+1)+"  ");
for(int c=0;c<5;c++) bw.write(sala[i][f][c]+" ");
bw.write("\n");
}
}
bw.write("\nTotal de entradas vendidas: "+total+"\nTotal de asientos disponibles: "+(cantidad*25-total)+"\nIngresos totales: $"+(total*precio));
bw.close();
System.out.println("Reporte generado en ventas.txt");
break;
default:
System.out.println("Opción inválida");
}
}
teclado.close();
}
}