
import java.util.Enumeration;
import java.util.Hashtable;

public class hashTable {
    public static void main(String[] args){
        Hashtable<Integer, String> htFood = new Hashtable<>();
        htFood.put(1, "Tao");
        htFood.put(2, "Cam");
        htFood.put(3, "Oi");
        htFood.put(4, "Buoi");
        htFood.put(5, "Khoai");
        htFood.put(6, "Xoai");
        htFood.put(7, "Dua");
        htFood.put(8, "Chuoi");
        htFood.put(9, "Mit");

        System.out.println("Value of key 8 is " + htFood.get(8));
        System.out.println("Key 2 co trong htFood khong:" + htFood.containsKey(2));
        System.out.println("Key 10 co trong htFood khong:" + htFood.containsKey(10));
        System.out.println("Value Xoai co trong htFood khong:" + htFood.containsValue("Xoai"));
        System.out.println("Value Ngon co trong htFood khong:" + htFood.contains("Ngo"));
        System.out.println("htFood co rong khong:" + htFood.isEmpty());

        System.out.println("Xoa di phan tu co key = 2:");
        htFood.remove(2);
        System.out.println("Key 2 co trong htFood khong:" + htFood.containsKey(2));
        System.out.println("Thay the phan tu co key bang 1:");
        htFood.replace(1, "Chanh");
        System.out.println("Value of key 1 is " + htFood.get(1));
        Enumeration listKey = htFood.keys();
        while(listKey.hasMoreElements()){
            Integer k = (Integer)listKey.nextElement();
            System.out.println("Key: " + k);
            System.out.println("Value:" + htFood.get(k));
            System.out.println("------------------------------------");
        }
    }
}
