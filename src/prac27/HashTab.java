package prac27;

public class HashTab {
    private int capacity;
    private Node[] nodes;
    private int size = 0;

    public HashTab(int capacity) {
        this.capacity = capacity;
        this.nodes = new Node[capacity];
    }

    public int hashTabHash(String key){
        if(key == null){
            throw new IllegalArgumentException("Ключ не может быть null");
        }
        int keyHash = key.hashCode();
        return Math.abs(keyHash)%capacity;
    }

    public void hashTabAdd(String key, Object val){
        int index = hashTabHash(key);
        Node tek = nodes[index];
        while (tek!=null){
            if(tek.getKey().equals(key)){
                tek.setValue(val);
                return;
            }
            tek = tek.getNext();
        }
        nodes[index] = new Node(key, val, nodes[index]);
        size++;
    }

    public Object hashTabLookup(String key){
        int index = hashTabHash(key);
        Node tek = nodes[index];
        while (tek!=null){
            if(tek.getKey().equals(key)){
                return tek.getValue();
            }
            tek = tek.getNext();
        }
        return null;
    }

    public Object hashTabDelete(String key){
        int index = hashTabHash(key);
        Node prev = nodes[index];
        if(prev == null){
            return null;
        }
        Node tek = prev.getNext();
        if(prev.getKey().equals(key)){
            nodes[index] = tek;
            size--;
            return prev.getValue();
        }
        while (tek!= null){
            if(tek.getKey().equals(key)){
                if(tek.getNext() == null) {
                    prev.setNext(null);
                }else{
                    prev.setNext(tek.getNext());
                }
                size--;
                return tek.getValue();
            }
            prev = tek;
            tek = tek.getNext();
        }
        return null;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder("{ ");
        for (Node node: nodes){
            Node tek = node;
            while (tek != null){
                sb.append(tek.getKey());
                sb.append(":");
                sb.append(tek.getValue());
                sb.append(", ");
                tek = tek.getNext();
            }
        }
        sb.append("}");
        return sb.toString();
    }

}
