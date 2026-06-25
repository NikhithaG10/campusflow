package campusflow.co1;

class AVLNode
{
    int classroomId;
    int height;

    AVLNode left;
    AVLNode right;

    AVLNode(int classroomId)
    {
        this.classroomId = classroomId;
        height = 1;
    }
}

public class ClassroomAVL
{
    AVLNode root;

    int height(AVLNode node)
    {
        if(node == null)
        {
            return 0;
        }

        return node.height;
    }

    int max(int a,int b)
    {
        if(a > b)
        {
            return a;
        }

        return b;
    }

    AVLNode rightRotate(AVLNode y)
    {
        AVLNode x = y.left;
        AVLNode t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = max(height(y.left),height(y.right))+1;
        x.height = max(height(x.left),height(x.right))+1;

        return x;
    }

    AVLNode leftRotate(AVLNode x)
    {
        AVLNode y = x.right;
        AVLNode t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = max(height(x.left),height(x.right))+1;
        y.height = max(height(y.left),height(y.right))+1;

        return y;
    }

    int getBalance(AVLNode node)
    {
        if(node == null)
        {
            return 0;
        }

        return height(node.left) - height(node.right);
    }

    AVLNode insert(AVLNode node,int classroomId)
    {
        if(node == null)
        {
            return new AVLNode(classroomId);
        }

        if(classroomId < node.classroomId)
        {
            node.left = insert(node.left,classroomId);
        }
        else if(classroomId > node.classroomId)
        {
            node.right = insert(node.right,classroomId);
        }
        else
        {
            return node;
        }

        node.height = 1 + max(height(node.left),height(node.right));

        int balance = getBalance(node);

        if(balance > 1 && classroomId < node.left.classroomId)
        {
            return rightRotate(node);
        }

        if(balance < -1 && classroomId > node.right.classroomId)
        {
            return leftRotate(node);
        }

        if(balance > 1 && classroomId > node.left.classroomId)
        {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        if(balance < -1 && classroomId < node.right.classroomId)
        {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    void inorder(AVLNode node)
    {
        if(node != null)
        {
            inorder(node.left);
            System.out.println(node.classroomId);
            inorder(node.right);
        }
    }

    public void addClassroom(int classroomId)
    {
        root = insert(root,classroomId);
    }

    public void displayClassrooms()
    {
        System.out.println("Balanced Classroom Records");
        inorder(root);
    }
}