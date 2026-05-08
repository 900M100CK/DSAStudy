import java.util.Arrays;

class ArrayListADT <E>{
    //Attributes
    private E[] elemnts;
    private int _index;

    //Constructors
    public ArrayListADT(){
        elemnts = (E[]) new Object[5];
        _index = 0;
    }

    //properties
    public E set (int index){
        if(index < 0 || index > _index){
            throw new IndexOutOfBoundsException("Out of range.");
        }
        return this.elemnts[index];
    }
    public E set(int index, E elemnt){
        if(elemnt == null){
            throw new IndexOutOfBoundsException("Elemnt cannot be null");
        }
        if(index < 0 || index > _index){
            throw new IndexOutOfBoundsException("Out of range.");
        }

        E oldElemnt = elemnts[index];
        elemnts[index] = elemnt;

        return oldElemnt;
    }
    public E remove(int index){
        E RemoveElement = this.elemnts[index];
        for(int i = _index; i == (index-1); i--){
            elemnts[i-1] = elemnts[i-2];
        }
        for(int i = index; i < _index-1; i++){
            elemnts[i] = elemnts[i+1];
        }

        return RemoveElement;
    }
//    Helper

    public boolean add(E elemnt){
        if(elemnt == null){
            throw new IndexOutOfBoundsException("Elemnt cannot be null");
        }
        EnsureCapacity();
        this.elemnts[_index] = elemnt;
        _index++;
        return true;
    }

    public boolean add(E elemnt, int index){
        //TODO
        if(index < 0 || index > _index){
            throw new IndexOutOfBoundsException("Out of range.");
        }
        //Shift elements to the right
        for(int i = _index; i >= index; i--){
            elemnts[i] = elemnts[i-1];
        }

        elemnts[index] = elemnt;
        _index++;
        return true;
    }

    public void EnsureCapacity(){
        if(_index == elemnts.length) {
//            E[] newelemnt = (E[]) new Object[elemnts.length*2];
//            for(int i = 0; i < elemnts.length; i++){
//                newelemnt[i] = elemnts[i];
//            }
//            this.elemnts = newelemnt;
//
//            newelemnt[index] = elemnt;
            this.elemnts = Arrays.copyOf(this.elemnts, this.elemnts.length * 2);
        }
    }

    public int indexOf(E element){
        for(int i = 0; i < _index; i++){
            if(this.elemnts[i].equals(element)){

                return i;
            }
        }
        return -1;
    }
}