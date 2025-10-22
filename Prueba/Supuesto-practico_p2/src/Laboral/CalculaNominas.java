package Laboral;


public class  CalculaNominas {

    public static void main(String[] args) {

        Empleado jc= new Empleado('M',"32000032G","James Cosling",4,7);
        Empleado al= new Empleado('F',"32000031R","Ada Cosling");

        escribe(jc);
        escribe(al);

        al.incrAnyo();
        jc.setCategoria(9);

        escribe(jc);
        escribe(al);


    }

    private static void escribe(Empleado empleado){
        empleado.imprime();
        System.out.println("Sueldo: "+Nomina.sueldo(empleado));
    }

}
