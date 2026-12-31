public class Main {

    public static void main(String[] args) {

        GenericList<Integer> gl = new GenericList<>();

        gl.add(10);
        gl.add(20);

        System.out.println(gl.get(0));
        System.out.println(gl.get(1));

        GenericList<String> stringlist = new GenericList<>();

        stringlist.add("hii");

        System.out.println(stringlist.get(0));
    }
}