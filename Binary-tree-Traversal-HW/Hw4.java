import java.io.*;
import java.util.*;
class Node{
    int value;
    Node left;
    Node right;
    
    public Node(int value){
        this.value=value;
        this.left=null;
        this.right=null;
    }
}
class BinaryTree{
    Node parent;
    
    public void add(int data){
        parent=addNode(parent,data);
    }
    
    public Node addNode(Node node, int data){
        if(node==null){
            return new Node(data);
        }
        if(data>node.value){
            node.right=addNode(node.right,data);
        }
        if(data<node.value){
            node.left=addNode(node.left,data);
        }
        return node;
    }
    
    public void preTrav(Node data){
        if(data!=null){
            System.out.print(data.value+ " ");
            preTrav(data.left);
            preTrav(data.right);
        }
    }
    
    public void postTrav(Node data){
        if(data!=null){
            postTrav(data.left);
            postTrav(data.right);
            System.out.print(data.value+ " ");
        }
    }
    
    public void inTrav(Node data){
        if(data!=null){
            inTrav(data.left);
            System.out.print(data.value+ " ");
            inTrav(data.right);
        }
    }
    
    public int count(Node data){
        int count;
        if(data==null){
            return 0;
        }else{
            count=count(data.left);
            count++;
            count=count(data.right)+count;
        }
        return count;
    }
    
    public int howManyEven(Node data, int counter){
        if(data==null){
            return counter;
        }else{
            counter=howManyEven(data.left,counter);
            counter=howManyEven(data.right,counter);
            if(data.value%2==0){
                counter++;
            }
        }
        return counter;
    }
    
}
public class MyClass {
    public static void main(String args[]) throws IOException{
        File file= new File("/uploads/DATA.txt");
        Scanner data= new Scanner (file);
        BinaryTree tree1=new BinaryTree();
        BinaryTree tree2=new BinaryTree();
        BinaryTree tree3=new BinaryTree();
        BinaryTree tree4=new BinaryTree();
        BinaryTree tree5=new BinaryTree();
        BinaryTree tree6=new BinaryTree();
        BinaryTree tree13=new BinaryTree();
        BinaryTree tree46=new BinaryTree();
        int num=data.nextInt();
        while(num!=-999){
            tree1.add(num);
            tree13.add(num);
            num=data.nextInt();
        }
        System.out.println("Tree for set 1");
        System.out.print("Tree inorder:");
        tree1.inTrav(tree1.parent);
        System.out.println(" ");
        System.out.print("Tree postorder:");
        tree1.postTrav(tree1.parent);
        System.out.println(" ");
        System.out.print("Tree preorder:");
        tree1.preTrav(tree1.parent);
        System.out.println(" ");
        System.out.printf("The tree has %s nodes in it\n\n",tree1.count(tree1.parent));
        
        num=data.nextInt();
        while(num!=-999){
            tree2.add(num);
            tree13.add(num);
            num=data.nextInt();
        }
        System.out.println("Tree for set 2");
        System.out.print("Tree inorder:");
        tree2.inTrav(tree2.parent);
        System.out.println(" ");
        System.out.print("Tree postorder:");
        tree2.postTrav(tree2.parent);
        System.out.println(" ");
        System.out.print("Tree preorder:");
        tree2.preTrav(tree2.parent);
        System.out.println(" ");
        System.out.printf("The tree has %s nodes in it\n\n",tree2.count(tree2.parent));
        
        num=data.nextInt();
        while(num!=-999){
            tree3.add(num);
            tree13.add(num);
            num=data.nextInt();
        }
        System.out.println("Tree for set 3");
        System.out.print("Tree inorder:");
        tree3.inTrav(tree3.parent);
        System.out.println(" ");
        System.out.print("Tree postorder:");
        tree3.postTrav(tree3.parent);
        System.out.println(" ");
        System.out.print("Tree preorder:");
        tree3.preTrav(tree3.parent);
        System.out.println(" ");
        System.out.printf("The tree has %s nodes in it\n\n",tree3.count(tree3.parent));
        
        num=data.nextInt();
        while(num!=-999){
            tree4.add(num);
            tree46.add(num);
            num=data.nextInt();
        }
        System.out.println("Tree for set 4");
        System.out.print("Tree inorder:");
        tree4.inTrav(tree4.parent);
        System.out.println(" ");
        System.out.print("Tree postorder:");
        tree4.postTrav(tree4.parent);
        System.out.println(" ");
        System.out.print("Tree preorder:");
        tree4.preTrav(tree4.parent);
        System.out.println(" ");
        System.out.printf("The tree has %s nodes in it\n\n",tree4.count(tree4.parent));
        
        num=data.nextInt();
        while(num!=-999){
            tree5.add(num);
            tree46.add(num);
            num=data.nextInt();
        }
        System.out.println("Tree for set 5");
        System.out.print("Tree inorder:");
        tree5.inTrav(tree5.parent);
        System.out.println(" ");
        System.out.print("Tree postorder:");
        tree5.postTrav(tree5.parent);
        System.out.println(" ");
        System.out.print("Tree preorder:");
        tree5.preTrav(tree5.parent);
        System.out.println(" ");
        System.out.printf("The tree has %s nodes in it\n\n",tree5.count(tree5.parent));
        
        num=data.nextInt();
        while(num!=-999){
            tree6.add(num);
            tree46.add(num);
            num=data.nextInt();
        }
        System.out.println("Tree for set 6");
        System.out.print("Tree inorder:");
        tree6.inTrav(tree6.parent);
        System.out.println(" ");
        System.out.print("Tree postorder:");
        tree6.postTrav(tree6.parent);
        System.out.println(" ");
        System.out.print("Tree preorder:");
        tree6.preTrav(tree6.parent);
        System.out.println(" ");
        System.out.printf("The tree has %s nodes in it\n\n",tree6.count(tree6.parent));
        
        System.out.println("Tree for set 6");
        System.out.print("Tree inorder:");
        tree6.inTrav(tree6.parent);
        System.out.println(" ");
        System.out.print("Tree postorder:");
        tree6.postTrav(tree6.parent);
        System.out.println(" ");
        System.out.print("Tree preorder:");
        tree6.preTrav(tree6.parent);
        System.out.println(" ");
        System.out.printf("The tree has %s nodes in it\n\n",tree6.count(tree6.parent));
        
        System.out.println("Tree for set combined sets of 1,2,3");
        System.out.print("Tree inorder:");
        tree13.inTrav(tree13.parent);
        System.out.println(" ");
        System.out.print("Tree postorder:");
        tree13.postTrav(tree13.parent);
        System.out.println(" ");
        System.out.print("Tree preorder:");
        tree13.preTrav(tree13.parent);
        System.out.println(" ");
        System.out.printf("The tree of combined sets of 1,2,3 has %s nodes in it\n\n",tree13.count(tree13.parent));
        
        System.out.println("Tree for set combined sets of 4,5,6");
        System.out.print("Tree inorder:");
        tree46.inTrav(tree46.parent);
        System.out.println(" ");
        System.out.print("Tree postorder:");
        tree46.postTrav(tree46.parent);
        System.out.println(" ");
        System.out.print("Tree preorder:");
        tree46.preTrav(tree46.parent);
        System.out.println(" ");
        System.out.printf("The tree of combined sets of 4,5,6 has %s nodes in it\n\n",tree46.count(tree46.parent));
        
        System.out.printf("Tree for set 1 has %s even and %s odd\n", tree1.howManyEven(tree1.parent,0), tree1.count(tree1.parent)-tree1.howManyEven(tree1.parent,0));
        System.out.printf("Tree for set 2 has %s even and %s odd\n",tree2.howManyEven(tree2.parent,0), tree2.count(tree2.parent)-tree2.howManyEven(tree2.parent,0));
        System.out.printf("Tree for set 3 has %s even and %s odd\n", tree3.howManyEven(tree3.parent,0), tree3.count(tree3.parent)-tree3.howManyEven(tree3.parent,0));
        System.out.printf("Tree for set 4 has %s even and %s odd\n", tree4.howManyEven(tree4.parent,0), tree4.count(tree4.parent)-tree4.howManyEven(tree4.parent,0));
        System.out.printf("Tree for set 5 has %s even and %s odd\n", tree5.howManyEven(tree5.parent,0), tree5.count(tree5.parent)-tree5.howManyEven(tree5.parent,0));
        System.out.printf("Tree for set 6 has %s even and %s odd\n", tree6.howManyEven(tree6.parent,0), tree6.count(tree6.parent)-tree6.howManyEven(tree6.parent,0));
        System.out.printf("Tree for the combined sets of 1,2,3 has %s even and %s odd\n", tree13.howManyEven(tree13.parent,0), tree13.count(tree13.parent)-tree13.howManyEven(tree13.parent,0));
        System.out.printf("Tree for the combined sets of 4,5,6 has %s even and %s odd\n", tree46.howManyEven(tree46.parent,0), tree46.count(tree46.parent)-tree46.howManyEven(tree46.parent,0));
    }
}


