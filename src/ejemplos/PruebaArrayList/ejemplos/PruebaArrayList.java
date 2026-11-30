package PruebaArrayList.ejemplos;

import java.util.List;
import java.util.ArrayList;

/*public class PruebaArrayList {

    public static void main (String[] args){
        List<String> marcas = new ArrayList<>();
        marcas.add("Nike");
        marcas.add("Adidas");
        marcas.add("Supreme");
        System.out.println(marcas); //marcas.toString()
        System.out.println("Hay %d marcas". formatted(marcas.size()));
    }
}

public class Borrar {

    public static void main (String[] args){
        List<Alumno> alumnos = new ArrayList<>();
        alumnos.add(new Alumno ("Juan"));
        alumnos.add(new Alumno ("Ana"));
        alumnos.add(new Alumno ("Carlos"));
        alumnos.add(alumnos.get(0));
        System.out.println(alumnos); //alumnos.toString()
        System.out.println("Hay %d alumnos". formatted(alumnos.size()));
    }
} //da error pq no está donde debe

public String toString(){
    return this.nombre;
}// para q te ejecute el array

/*Mostrar la segunda marca

    System.out.println(marcas.get(index:1));

//Índice fuera de rango -> Excepción IndexOutOfBoundsExceptions
    System.out.println(marcas.get(index:3));

//Recorrer todos los elementos de una lista

    System.out.println("For colecciones");
        for(int i=0 < marcas.size(); i++){
         System.out.println(marcas.get(i));
    }

//Es igual q la anterior
    for(String marca : marcas){
        System.out.println(marca);
    }

//Recorrer los alumnos
    for(Alumno a:alumnos){
        System.out.println(a.getApellido() + "," + alumno.getNombre);
    }

//Buscar elementos (se emplea EQUALS)
//Existe el elemento? (contains)
    System.out.println(marcas.contains(o:"Adidas")); //true
    System.out.println(marcas.contains(o:"adidas")); //false
//Dónde está? indexOf -> posición (-1 si no está)
    System.out.println();
    System.out.println(marcas.indexOf(o:"Adidas")); //devuelve 1
    System.out.println(marcas.contains(o:"adidas")); //devuelve -1


//si quiero asegurarme de k lo k es, es un alumno:
    Alumno otro = (Alumno) obj; //Lo guarda como alumno
//Buscar un alumno
    System.out.println(alumnos.indexOf(o:"Ana"));
    Alumno buscar = new Alumno ();
    buscar.setNombre("Ana");

//Sustituir una marca por otra (set)
    marcas.set(index:2, element:"New Balance");
    System.out.println(marcas);
// Fuera de rango -> IndexOutOfBoundsException
    marcas.set(index:3, element:"Otro");
    System.out.println(marcas);


    System.out.println();
//Insertar en una posición
    marcas.add(index:1, element: "Jordan");
    System.out.println(marcas);

//Eliminar elementos (remove)
//Por posición
    System.out.println("Eliminado" + marcas.remove(index:2));
    System.out.println(marcas);
// Fuera de rango -> IndexOutOfBoundsException
    marcas.remove(-3);
    System.out.println();
// por objeto (EQUALS)
//devuelve true y quita jordan 
    System.out.println(marcas.remove(o:"Jordan"));
    System.out.println(marcas);
    System.out.println(marcas.remove(o:"nike"));
    System.out.println(marcas);
//devuelve false y le da un tipo de error pq no encuentra nike en minúsculas, y no puede eliminarlo.

//Borrar alumno
    System.out.println();
    Alumno eliminar=new Alumno();
    System.out.println(nombre:"Ana");
    alumnos.remove(eliminar);
    System.out.println(alumnos);

/*Scanner sc = new Scanner (System.in);
String nombre = sc.nextLine ();
buscar.setNombre(nombre);
int pos = alumnos.indexOf(buscar);
if (pos != -1){
    Alumno encontrado = alumnos.get(pos);
    System.out.println("""
                        Nombre: %s
                        Apellido: %s
                        """.formatted(encontrado));
}


    List<Double> precios = new ArrayList<>();
    precios.add(12.5);
    precios.add(18.5);
    precios.add(20.0);
    System.out.println("Precio Medio:");



    System.out.println(alumnos);
    System.out.println("Precios:" + precios);
    System.out.println("Precios mayores o iguales a 15.0" + iltrarMayorQue(precios,límite:15.0));
    

    private Double calcularPrecioMedio (List<Double> precios){
        if(precios.isEmpty()){
            return0.0;
        
        }

        Double total = 0.0;
        for(Double precio : precios){
            total += precio;
        }
        return total / precios.size();
    }

        private static List<Double> filtrarMayorQue (List<Double> precios, Double límite){
            List<Double> filtrado = new ArrayList<>();
            for (Double precio : precios){
                if (precio >= límite){
                    filtrado.add(precio);
                }
            }
            return filtrado;
        }

        */