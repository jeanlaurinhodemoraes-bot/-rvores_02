public class Árvores_AVL {

    static class Node {
        int key;
        Node left, right;
        int height; 

        Node(int key) {
            this.key = key;
            this.left = null;
            this.right = null;
            this.height = 1;
        }
    }

    static class BST {
        Node root;

        public BST() {
            root = null;
        }

        public void insert(int key) {
            root = insertRecursive(root, key);
        }

        private Node insertRecursive(Node node, int key) {
            if (node == null) return new Node(key);
            if (key < node.key) node.left = insertRecursive(node.left, key);
            else if (key > node.key) node.right = insertRecursive(node.right, key);
            return node;
        }

        public boolean search(int key) {
            return searchRecursive(root, key);
        }

        private boolean searchRecursive(Node node, int key) {
            if (node == null) return false;
            if (key == node.key) return true;
            return key < node.key ? searchRecursive(node.left, key) : searchRecursive(node.right, key);
        }

        public void delete(int key) {
            root = deleteRecursive(root, key);
        }

        private Node deleteRecursive(Node node, int key) {
            if (node == null) return null;
            if (key < node.key) node.left = deleteRecursive(node.left, key);
            else if (key > node.key) node.right = deleteRecursive(node.right, key);
            else {
            
                if (node.left == null && node.right == null) return null;
                else if (node.left == null) return node.right;
                else if (node.right == null) return node.left;
                else {
    
                    Node succ = minValueNode(node.right);
                    node.key = succ.key;
                    node.right = deleteRecursive(node.right, succ.key);
                }
            }
            return node;
        }

        private Node minValueNode(Node node) {
            Node current = node;
            while (current.left != null) current = current.left;
            return current;
        }


        public void inorder() { inorder(root); System.out.println(); }
        private void inorder(Node node) {
            if (node == null) return;
            inorder(node.left);
            System.out.print(node.key + " ");
            inorder(node.right);
        }

        public void preorder() { preorder(root); System.out.println(); }
        private void preorder(Node node) {
            if (node == null) return;
            System.out.print(node.key + " ");
            preorder(node.left);
            preorder(node.right);
        }

        public void postorder() { postorder(root); System.out.println(); }
        private void postorder(Node node) {
            if (node == null) return;
            postorder(node.left);
            postorder(node.right);
            System.out.print(node.key + " ");
        }

        public int height() { return height(root); }
        private int height(Node node) {
            if (node == null) return 0;
            int hl = height(node.left);
            int hr = height(node.right);
            return Math.max(hl, hr) + 1;
        }
    }

    static class AVL {
        Node root;

        public AVL() { root = null; }

        public void insert(int key) {
            root = insertAVL(root, key);
        }

        private Node insertAVL(Node node, int key) {
            if (node == null) return new Node(key);
            if (key < node.key) node.left = insertAVL(node.left, key);
            else if (key > node.key) node.right = insertAVL(node.right, key);
            else return node; 

            node.height = 1 + Math.max(getHeight(node.left), getHeight(node.right));

            int balance = getBalance(node);                                     
            
            if (balance > 1 && key < node.left.key)
                return rightRotate(node);
        
            if (balance < -1 && key > node.right.key)
                return leftRotate(node);
        
            if (balance > 1 && key > node.left.key) {
                node.left = leftRotate(node.left);
                return rightRotate(node);
            }
        
            if (balance < -1 && key < node.right.key) {
                node.right = rightRotate(node.right);
                return leftRotate(node);
            }

            return node;
        }

        public void delete(int key) {
            root = deleteAVL(root, key);
        }

        private Node deleteAVL(Node node, int key) {
            if (node == null) return null;
            if (key < node.key) node.left = deleteAVL(node.left, key);
            else if (key > node.key) node.right = deleteAVL(node.right, key);
            else {
               
                if (node.left == null || node.right == null) {
                    Node temp = (node.left != null) ? node.left : node.right;
                    if (temp == null) {
                    
                        node = null;
                    } else {
                        node = temp; 
                    }
                } else {
                
                    Node succ = minValueNode(node.right);
                    node.key = succ.key;
                    node.right = deleteAVL(node.right, succ.key);
                }
            }

            if (node == null) return null;

        
            node.height = 1 + Math.max(getHeight(node.left), getHeight(node.right));

            int balance = getBalance(node);

            if (balance > 1 && getBalance(node.left) >= 0)
                return rightRotate(node);
            
            if (balance > 1 && getBalance(node.left) < 0) {
                node.left = leftRotate(node.left);
                return rightRotate(node);
            }
            
            if (balance < -1 && getBalance(node.right) <= 0)
                return leftRotate(node);
         
            if (balance < -1 && getBalance(node.right) > 0) {
                node.right = rightRotate(node.right);
                return leftRotate(node);
            }

            return node;
        }

        private Node minValueNode(Node node) {
            Node current = node;
            while (current.left != null) current = current.left;
            return current;
        }

        private int getHeight(Node node) {
            return node == null ? 0 : node.height;
        }

        private int getBalance(Node node) {
            return node == null ? 0 : getHeight(node.left) - getHeight(node.right);
        }

        private Node rightRotate(Node y) {
            Node x = y.left;
            Node T2 = x.right;

            y.left = T2;

            y.height = 1 + Math.max(getHeight(y.left), getHeight(y.right));
            x.height = 1 + Math.max(getHeight(x.left), getHeight(x.right));

            return x;
        } 

        private Node leftRotate(Node x) {
            Node y = x.right;
            Node T2 = y.left;

            y.left = x;
            x.right = T2;

            x.height = 1 + Math.max(getHeight(x.left), getHeight(x.right));
            y.height = 1 + Math.max(getHeight(y.left), getHeight(y.right));

            return y;
        }

        public void inorder() { inorder(root); System.out.println(); }
        private void inorder(Node node) {
            if (node == null) return;
            inorder(node.left);
            System.out.print(node.key + " ");
            inorder(node.right);
        }

        public void preorder() { preorder(root); System.out.println(); }
        private void preorder(Node node) {
            if (node == null) return;
            System.out.print(node.key + " ");
            preorder(node.left);
            preorder(node.right);
        }

        public void postorder() { postorder(root); System.out.println(); }
        private void postorder(Node node) {
            if (node == null) return;
            postorder(node.left);
            postorder(node.right);
            System.out.print(node.key + " ");
        }

        public int height() { return getHeight(root); }

        public boolean search(int key) {
            return searchRecursive(root, key);
        }

        private boolean searchRecursive(Node node, int key) {
            if (node == null) return false;
            if (key == node.key) return true;
            return key < node.key ? searchRecursive(node.left, key) : searchRecursive(node.right, key);
        }
    }

    public static void main(String[] args) {
        System.out.println("== BST Test ==");
        BST bst = new BST();
        int[] keys = {20, 4, 26, 3, 9, 15};
        for (int k : keys) bst.insert(k);
        System.out.print("Inorder BST: "); bst.inorder();
        System.out.print("Preorder BST: "); bst.preorder();
        System.out.print("Postorder BST: "); bst.postorder();
        System.out.println("BST height: " + bst.height());
        System.out.println("Busca 15 em BST: " + bst.search(15));
        bst.delete(4);
        System.out.print("Inorder após deletar 4: "); bst.inorder();

        System.out.println();
        System.out.println("== AVL Test ==");
        AVL avl = new AVL();
        int[] avalKeys = {10, 20, 30, 40, 50, 25};
        for (int k : avalKeys) avl.insert(k);
        System.out.print("Inorder AVL: "); avl.inorder();
        System.out.print("Preorder AVL: "); avl.preorder();
        System.out.print("Postorder AVL: "); avl.postorder();
        System.out.println("AVL height: " + avl.height());
        System.out.println("Busca 25 em AVL: " + avl.search(25));
        avl.delete(40);
        System.out.print("Inorder após deletar 40: "); avl.inorder();
    }
}

