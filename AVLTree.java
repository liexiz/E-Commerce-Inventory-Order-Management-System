import java.util.Date;
import java.io.*;
import java.time.LocalDate;
public class AVLTree<K extends Comparable<K>, T> {

    private AVLNode<K, T> root;
    private AVLNode<K, T> current;

    public AVLTree() {
        root = current = null;
    }

    //===================== BASIC OPS =====================
    public boolean empty() {
        return root == null;
    }

    public boolean full() {
        return false; 
    }

    public T retrieve() {
        return current.data;
    }

    public void update(T newData) {
        if (current != null)
            current.data = newData;
    }

    public boolean update(K key, T newData) {
        if (!findkey(key))
            return false;
        current.data = newData;
        return true;
    }

    public void deleteSub() {
        if (current == null)
            return;

        if (current == root) {
            root = null;
            current = null;
            return;
        }

        AVLNode<K, T> p = current.parent;
        if (p.left == current)
            p.left = null;
        else
            p.right = null;

        current = root;
    }

    //===================== FIND =====================
    public boolean findkey(K key) {
        current = search(root, key);
        return current != null;
    }

    private AVLNode<K, T> search(AVLNode<K, T> node, K key) {
        if (node == null)
            return null;

        int cmp = key.compareTo(node.key);

        if (cmp == 0)
            return node;
        else if (cmp < 0)
            return search(node.left, key);
        else
            return search(node.right, key);
    }

    //===================== INSERT =====================
    public boolean insert(K key, T data) {
        AVLNode<K, T> newNode = new AVLNode<>(key, data);

        if (root == null) {
            root = current = newNode;
            return true;
        }

        AVLNode<K, T> p = root;
        AVLNode<K, T> parent = null;

        while (p != null) {
            parent = p;
            int cmp = key.compareTo(p.key);

            if (cmp == 0)
                return false; // duplicate
            else if (cmp < 0)
                p = p.left;
            else
                p = p.right;
        }

        newNode.parent = parent;

        if (key.compareTo(parent.key) < 0)
            parent.left = newNode;
        else
            parent.right = newNode;

        rebalancePath(parent);
        return true;
    }

    //===================== REMOVE =====================
    public boolean removeKey(K key) {
        AVLNode<K, T> node = root;

        while (node != null && node.key.compareTo(key) != 0) {
            if (key.compareTo(node.key) < 0)
                node = node.left;
            else
                node = node.right;
        }

        if (node == null)
            return false;

        deleteNode(node);
        return true;
    }

    private void deleteNode(AVLNode<K, T> node) {

        
        if (node.left != null && node.right != null) {
            AVLNode<K, T> successor = node.right;
            while (successor.left != null)
                successor = successor.left;

              
            node.key = successor.key;
            node.data = successor.data;

            node = successor;
        }

         
        AVLNode<K, T> child = (node.left != null) ? node.left : node.right;

        if (child != null)
            child.parent = node.parent;

        if (node.parent == null)
            root = child;
        else if (node == node.parent.left)
            node.parent.left = child;
        else
            node.parent.right = child;

        rebalancePath(node.parent);
    }

    //===================== AVL BALANCE =====================
    private void rebalancePath(AVLNode<K, T> node) {
        while (node != null) {
            updateBalance(node);

            if (node.balanceFactor < -1) { // heavy left
                if (node.left != null && node.left.balanceFactor > 0)
                    rotateLeft(node.left);
                rotateRight(node);
            } else if (node.balanceFactor > 1) { // heavy right
                if (node.right != null && node.right.balanceFactor < 0)
                    rotateRight(node.right);
                rotateLeft(node);
            }

            node = node.parent;
        }
    }

    private void updateBalance(AVLNode<K, T> node) {
        int leftH = height(node.left);
        int rightH = height(node.right);
        node.balanceFactor = rightH - leftH;
    }

    private int height(AVLNode<K, T> node) {
        if (node == null)
            return 0;
        return 1 + Math.max(height(node.left), height(node.right));
    }

    //===================== ROTATIONS =====================
    private void rotateLeft(AVLNode<K, T> x) {
        AVLNode<K, T> y = x.right;
        x.right = y.left;

        if (y.left != null)
            y.left.parent = x;

        y.parent = x.parent;

        if (x.parent == null)
            root = y;
        else if (x == x.parent.left)
            x.parent.left = y;
        else
            x.parent.right = y;

        y.left = x;
        x.parent = y;

        updateBalance(x);
        updateBalance(y);
    }

    private void rotateRight(AVLNode<K, T> x) {
        AVLNode<K, T> y = x.left;
        x.left = y.right;

        if (y.right != null)
            y.right.parent = x;

        y.parent = x.parent;

        if (x.parent == null)
            root = y;
        else if (x == x.parent.right)
            x.parent.right = y;
        else
            x.parent.left = y;

        y.right = x;
        x.parent = y;

        updateBalance(x);
        updateBalance(y);
    }

    //===================== TRAVERSALS =====================
    public void traverseInOrder() {
        inorder(root);
        System.out.println();
    }

    private void inorder(AVLNode<K, T> n) {
        if (n == null) return;
        inorder(n.left);
        System.out.print("[" + n.key + "] ");
        inorder(n.right);
    }

    public void printKeys() {
        printKeysRec(root);
    }

    private void printKeysRec(AVLNode<K, T> n) {
        if (n == null) return;
        printKeysRec(n.left);
        System.out.println(n.key);
        printKeysRec(n.right);
    }

    public void printKeysData() {
        printDataRec(root);
    }

    private void printDataRec(AVLNode<K, T> n) {
        if (n == null) 
        	return;
        printDataRec(n.left);
        System.out.println(n.data);
        printDataRec(n.right);
    }

    public LinkedList<T> inOrdertraverseData() {
        LinkedList<T> list = new LinkedList<>();
        inOrderDataRec(root, list);
        return list;
    }

    private void inOrderDataRec(AVLNode<K, T> n, LinkedList<T> list) {
        if (n == null) return;
        inOrderDataRec(n.left, list);
        list.insert(n.data);
        inOrderDataRec(n.right, list);
    }
    
    public boolean find(K key) {
        T data = searchTreeHelper(this.root, key);
        if ( data != null)
            return true;
        return false;
    }
    
    private T searchTreeHelper(AVLNode<K,T> node, K key) {
        // Place your code here\\
         if (node == null)
             return null;
         else if (node.key.compareTo(key) ==0) {
             current = node;
             return node.data;
         } 
         else if (node.key.compareTo(key) >0)
              return searchTreeHelper(node.left, key);
         else
              return searchTreeHelper(node.right, key);
    }

    //===================== INTERVAL SEARCH (BY KEY) =====================
    public LinkedList<T> intervalSearch(K k1, K k2) {
        LinkedList<T> r = new LinkedList<>();
        intervalRec(root, k1, k2, r);
        return r;
    }

    private void intervalRec(AVLNode<K, T> n, K k1, K k2, LinkedList<T> r) {
        if (n == null) return;
        intervalRec(n.left, k1, k2, r);

        if (n.key.compareTo(k1) >= 0 && n.key.compareTo(k2) <= 0)
            r.insert(n.data);

        intervalRec(n.right, k1, k2, r);
    }

    //===================== INTERVAL BY PRICE =====================
    public LinkedList<T> intervalSearchPrice(double p1, double p2) {
        LinkedList<T> r = new LinkedList<>();
        intervalPriceRec(root, p1, p2, r);
        return r;
    }

    private void intervalPriceRec(AVLNode<K, T> n, double p1, double p2, LinkedList<T> r) {
        if (n == null) return;
        intervalPriceRec(n.left, p1, p2, r);

        if (n.data instanceof Product) {
            double price = ((Product) n.data).getPrice();
            if (price >= p1 && price <= p2)
                r.insert(n.data);
        }

        intervalPriceRec(n.right, p1, p2, r);
    }
    
   //===================== INTERVAL BY Date =====================
    public AVLTree <Date,T> intervalSearchDate(LocalDate k1, LocalDate k2) {
        AVLTree <Date,T> q = new AVLTree <Date,T>();
        if (root != null)
            if ( root.data instanceof Order )
               recIntervalSearchDate (k1 , k2, root , q);
        return q;
    }
    
	public void recIntervalSearchDate (LocalDate Ldate1, LocalDate Ldate2, AVLNode <K, T> p , AVLTree <Date,T> q) {
        if (p == null)
            return;
        
        recIntervalSearchDate (Ldate1, Ldate2 , p.left , q);
        if ( p.data instanceof Order )
        	if (((Order) p.data).getOrderDate().isAfter(Ldate1) && ((Order) p.data).getOrderDate().isBefore(Ldate2)) {
        		
				Date date = new Date (((Order) p.data).getOrderDate().getDayOfMonth()
                                        , ((Order) p.data).getOrderDate().getMonthValue()
                                        , ((Order) p.data).getOrderDate().getYear() );
                        q.insert(date , p.data);
             }
                        
                recIntervalSearchDate (Ldate1, Ldate2 , p.right , q);
            
         
    }   
    //===================== OUT OF STOCK =====================
    public void inOrdertraverseOutStock() {
        outStockRec(root);
    }

    private void outStockRec(AVLNode<K, T> n) {
        if (n == null) return;
        outStockRec(n.left);

        if (n.data instanceof Product && ((Product) n.data).getStock() == 0)
            System.out.println(n.data);

        outStockRec(n.right);
    }
  //===================== Load To File =====================
    public void LoadToFile ( String fileName) {
        
        try {
                FileWriter myWriter = new FileWriter(fileName);
                private_LoadToFile ( myWriter, root);
                myWriter.close();

        } 
        catch(IOException ex){
                     System.out.println(ex.getMessage());
        } 

    }
    private void private_LoadToFile ( FileWriter myWriter,  AVLNode <K, T>  node) throws IOException {
        if ( node == null)
            return;
        private_LoadToFile ( myWriter,  node.left);
        if (node.data instanceof Customer)
            myWriter.write(((Customer) node.data).getdataToFile() +"\n");
        if (node.data instanceof Order)
            myWriter.write(((Order) node.data).getdataToFile() +"\n");
        if (node.data instanceof Product)
            myWriter.write(((Product) node.data).getdataToFile() +"\n");
        private_LoadToFile ( myWriter,  node.right);
        
    }  

  //===================== Print Data =====================
    public void printData() {
        private_printData(root);
    }
    
    private void private_printData(AVLNode<K, T>  node) {
        if (node == null)
            return ;
        private_printData(node.left);
        System.out.println(node.data);
        System.out.println("");
        private_printData(node.right);
        
    }
    
}
