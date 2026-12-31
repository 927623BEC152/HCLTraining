public class GenericList<T extends Number> {
//int[] items = new int[10]; -> supports only int datatype
//Object obj = new Object();

    T[] items = (T[])new Object[10];  //-> support all  datatype
    int count;

    public void add(T item){
        items[count] = item;
        count++;
    }
    public T get(int index){
        return items[index];
    }

    
}
