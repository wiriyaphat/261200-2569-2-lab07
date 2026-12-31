import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

public class MySet<E> implements Set<E> {
    private HashMap<E, Integer> map;
    public MySet() {
        map = new HashMap<>();
    }
    @Override
    public int size(){
        return map.size();
    }

    @Override
    public boolean isEmpty(){
        return map.isEmpty();
    }

    @Override
    public boolean contains(Object o){
        return map.containsKey(o);
    }

    @Override
    public boolean add(E e){
        return map.put(e, 0) == null;
    }

    @Override
    public Iterator<E> iterator(){
        return map.keySet().iterator();
    }

    @Override
    public boolean remove(Object o){
        return map.remove(o) != null;
    }

    @Override
    public void clear(){
        map.clear();
    }

    @Override
    public boolean containsAll(Collection<?> c){
        Iterator<?> inC = c.iterator();
        while(inC.hasNext()){
            if(!contains(inC.next())) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean addAll(Collection<? extends E> c){
        Iterator<? extends E> inC = c.iterator();
        boolean result = false;
        while(inC.hasNext()){
            if(add(inC.next())){
                result = true;
            }
        }
        return result;
    }

    @Override
    public boolean removeAll(Collection<?> c){
        Iterator<?> inC = c.iterator();
        boolean result = false;
        while(inC.hasNext()){
            if(remove(inC.next())){
                result = true;
            }
        }
        return result;
    }

    @Override
    public boolean retainAll(Collection<?> c){ //  2 3 4 / 2 3
        Iterator<E> inE = iterator();
        boolean result = false;
        while(inE.hasNext()){
            if(!c.contains(inE.next())){
                inE.remove();
                result = true;
            }
        }
        return result;
    }

    @Override
    public Object[] toArray() {
        return new Object[0];
    }

    @Override
    public <T> T[] toArray(T[] a) {
        return null;
    }
}