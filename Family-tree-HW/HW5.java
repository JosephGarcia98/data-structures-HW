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
class GeneralTree{
    Node parent;
    
    public GeneralTree(int x){
        Node node=new Node(x);
        this.parent=node;
    }
    public Node addSon(Node node, int value){
        if(node==null){
            return new Node(value);
        }else{
            node.right=addSon(node.right, value);
        }
        return node;
    }
    public Node add(Node node,int value, int father){
        if(node==null){
            return node;
        }
        if(father==node.value){
            node.left=addSon(node.left, value);
        }else{
            node.left=add(node.left, value, father);
            node.right=add(node.right, value, father);
        }
        return node;
    }
    public Node oldSon(Node node,int x){
        if(node==null){
            return node;
        }
        if(node.value==x){
            System.out.println(node.left.value);
        }else{
            oldSon(node.right, x);
            oldSon(node.left, x);
        }
        return node;
    }
    public Node youngSon(Node node,int x){
        if(node==null){
            return node;
        }
        if(node.value==x){
            findYoung(node.left);
        }else{
            youngSon(node.left, x);
            youngSon(node.right, x);
        }
        return node;
    }
    public void findYoung(Node node){
        if(node.right==null){
            System.out.println(node.value);
        }else{
            findYoung(node.right);
        }
    }
    public Node allSon(Node node, int x){
        if(node==null){
            return node;
        }
        if(node.value==x){
            printAllSon(node.left);
        }else{
            allSon(node.left, x);
            allSon(node.right,x);
        }
        return node;
    }
    public void printAllSon(Node node){
        if(node!=null){
            System.out.print(node.value+ " ");
            printAllSon(node.right);
        }
    }
    public Node findDad(Node node,int x, Node father){
        if(node==null){
            return node;
        }
        if(node.value==x){
            return father;
        }else{
            father=findDad(node.right,x,father);
            if(father!=null){
                return father;
            }else{
                father=node;
                father=findDad(node.left,x,father);
            }
        }
        return father;
    }
    public void oldBrother(Node node, int x){
        Node brother=findDad(node,x,null);
        System.out.println(brother.left.value);
    }
    public void youngBrother(Node node, int x){
        Node brother=findDad(node,x,null);
        findYoung(brother.left);
    }
    public Node findGrand(Node node, int x, Node father){
        father=findDad(node,x,father);
        father=findDad(node,father.value,father);
        return father;
    }
    public void oldUncle(Node node, int x){
        Node grand=findGrand(node,x,null);
        System.out.println(grand.left.value);
    }
    public void youngUncle(Node node, int x){
        Node grand=findGrand(node,x,null);
        findYoung(grand.left);
    }
    public void allBrothers(Node node, int x){
        Node father=findDad(node,x,null);
        printKids(father.left,x);
    }
    public void allUncles(Node node, int x){
        Node grand=findGrand(node,x,null);
        Node father=findDad(node,x,null);
        printKids(grand.left,father.value);
    }
    public void printKids(Node node, int x){
        if(node!=null){
            if(node.value==x){
                printKids(node.right,x);
        	}else{
            	System.out.print(node.value+ " ");
            	printKids(node.right,x);
        	}
        }
    }
}
public class MyClass {
  public static void main(String args[]) {
      GeneralTree tree=new GeneralTree(0);
      tree.add(tree.parent,1,0);
      tree.add(tree.parent,2,0);
      tree.add(tree.parent,3,0);
      tree.add(tree.parent,4,1);
      tree.add(tree.parent,5,1);
      tree.add(tree.parent,6,3);
      tree.add(tree.parent,7,5);
      tree.add(tree.parent,8,6);
      System.out.print("The oldest son of Jones is ");
      tree.oldSon(tree.parent, 0);
      System.out.print("The youngest son of Jones is ");
      tree.youngSon(tree.parent,0);
      System.out.print("All Bobs kids names are ");
      tree.allSon(tree.parent, 1);
      System.out.println();
      System.out.print("Brains oldest brother is ");
      tree.oldBrother(tree.parent,3);
      System.out.print("Dans younger brother is ");
      tree.youngBrother(tree.parent,2);
      System.out.println("The dad of Deville is " +tree.findDad(tree.parent,8,null).value);
      System.out.println("The grandfather of Deville is " +tree.findGrand(tree.parent,8,null).value);
      System.out.print("Jakes youngest uncle is ");
      tree.youngUncle(tree.parent,5);
      System.out.print("Michael oldest uncle is ");
      tree.oldUncle(tree.parent,6);
      System.out.print("All Dan brothers are ");
      tree.allBrothers(tree.parent,2);
      System.out.println();
      System.out.print("All of michaels uncles are ");
      tree.allUncles(tree.parent,6);
  }
}