import java.util.Arrays;

public class App {
    public static void main(String[] args) throws Exception {

        int[] arr = { 1, 2, 3, 4, 6 };

        PyList list = new PyList(arr);
        System.out.println(list.getElementsSize());
        System.out.println(list.getLastElementValue());
        System.out.println(list.getLastElementIndex());
        System.out.println(Arrays.toString(list.getElements()));

        System.out.println("---------------------------------");

        // list.resize();

        // System.out.println(list.getElementsSize());
        // System.out.println(list.getLastElementValue());
        // System.out.println(list.getLastElementIndex());
        // System.out.println(Arrays.toString(list.getElements()));

        // System.out.println("---------------------------------");
        // System.out.println("aggiungo un valore");
        // list.addLast(77);
        // list.addLast(76);
        // list.addLast(75);
        // list.addLast(74);
        // list.addLast(73);
        // list.addLast(72);

        // System.out.println(list.getElementsSize());
        // System.out.println(list.getLastElementValue());
        // System.out.println(list.getLastElementIndex());
        // System.out.println(Arrays.toString(list.getElements()));

        // System.out.println("---------------------------------");
        // System.out.println("rimuovo un valore");

        // list.removeLast();

        // System.out.println(list.getElementsSize());
        // System.out.println(list.getLastElementValue());
        // System.out.println(list.getLastElementIndex());
        // System.out.println(Arrays.toString(list.getElements()));
    }
}
