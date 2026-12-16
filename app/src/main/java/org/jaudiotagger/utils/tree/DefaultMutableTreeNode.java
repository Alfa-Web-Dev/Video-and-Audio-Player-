package org.jaudiotagger.utils.tree;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Enumeration;
import java.util.NoSuchElementException;
import java.util.Stack;
import java.util.Vector;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultMutableTreeNode implements Cloneable, MutableTreeNode, Serializable {
    public static final Enumeration<TreeNode> EMPTY_ENUMERATION = null;
    protected boolean allowsChildren;
    protected Vector children;
    protected MutableTreeNode parent;
    protected transient Object userObject;

    final class BreadthFirstEnumeration implements Enumeration<TreeNode> {
        protected Queue queue;
        final /* synthetic */ DefaultMutableTreeNode this$0;

        final class Queue {
            QNode head;
            QNode tail;
            final /* synthetic */ BreadthFirstEnumeration this$1;

            final class QNode {
                public QNode next;
                public Object object;
                final /* synthetic */ Queue this$2;

                public QNode(Queue r3, Object r4, QNode r5) {
                    this.this$2 = r3;
                    this.object = r4;
                    this.next = r5;
                }
            }

            Queue(BreadthFirstEnumeration r3) {
                this.this$1 = r3;
            }

            public Object dequeue() {
                QNode r3 = this.head;
                if (r3 == null) goto L11;
                Object r4 = r3.object;
                QNode r5 = r3.next;
                this.head = r5;
                if (r5 != null) goto L8;
                this.tail = null;
                return r4;
            L8:
                r3.next = null;
                return r4;
            L11:
                throw new NoSuchElementException("No more elements");
            }

            public void enqueue(Object r4) {
                if (this.head != null) goto L6;
                QNode r3 = new QNode(this, r4, null);
                this.tail = r3;
                this.head = r3;
                return;
            L6:
                QNode r5 = this.tail;
                r5.next = new QNode(this, r4, null);
                this.tail = this.tail.next;
            }

            public Object firstObject() {
                QNode r3 = this.head;
                if (r3 == null) goto L7;
                return r3.object;
            L7:
                throw new NoSuchElementException("No more elements");
            }

            public boolean isEmpty() {
                if (this.head != null) goto L6;
                return true;
            L6:
                return false;
            }
        }

        public BreadthFirstEnumeration(DefaultMutableTreeNode r3, TreeNode r4) {
            this.this$0 = r3;
            Vector r5 = new Vector(1);
            r5.addElement(r4);
            Queue r6 = new Queue(this);
            this.queue = r6;
            r6.enqueue(r5.elements());
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            if (this.queue.isEmpty() == false) goto L5;
            return false;
        L5:
            if (((Enumeration) this.queue.firstObject()).hasMoreElements() == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // java.util.Enumeration
        public /* bridge */ /* synthetic */ TreeNode nextElement() {
            return nextElement2();
        }

        @Override // java.util.Enumeration
        /* JADX INFO: renamed from: nextElement, reason: avoid collision after fix types in other method */
        public TreeNode nextElement2() {
            Enumeration r3 = (Enumeration) this.queue.firstObject();
            TreeNode r4 = (TreeNode) r3.nextElement();
            Enumeration r5 = r4.children();
            if (r3.hasMoreElements() == true) goto L6;
            this.queue.dequeue();
        L6:
            if (r5.hasMoreElements() == false) goto L8;
            this.queue.enqueue(r5);
        L8:
            return r4;
        }
    }

    final class PathBetweenNodesEnumeration implements Enumeration<TreeNode> {
        protected Stack<TreeNode> stack;
        final /* synthetic */ DefaultMutableTreeNode this$0;

        public PathBetweenNodesEnumeration(DefaultMutableTreeNode r3, TreeNode r4, TreeNode r5) {
            this.this$0 = r3;
            if (r4 == null) goto L16;
            if (r5 == null) goto L16;
            Stack<TreeNode> r6 = new Stack();
            this.stack = r6;
            r6.push(r5);
            TreeNode r7 = r5;
        L6:
            if (r7 == r4) goto L14;
            r7 = r7.getParent();
            if (r7 != null) goto L13;
            if (r5 == r4) goto L13;
            throw new IllegalArgumentException("node " + r4 + " is not an ancestor of " + r5);
        L13:
            this.stack.push(r7);
            goto L6
        L14:
            return;
        L16:
            throw new IllegalArgumentException("argument is null");
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            if (this.stack.size() <= 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Enumeration
        public /* bridge */ /* synthetic */ TreeNode nextElement() {
            return nextElement2();
        }

        @Override // java.util.Enumeration
        /* JADX INFO: renamed from: nextElement, reason: avoid collision after fix types in other method */
        public TreeNode nextElement2() {
            return this.stack.pop();
        L5:
            throw new NoSuchElementException("No more elements");
        }
    }

    final class PostorderEnumeration implements Enumeration<TreeNode> {
        protected Enumeration<TreeNode> children;
        protected TreeNode root;
        protected Enumeration<TreeNode> subtree;
        final /* synthetic */ DefaultMutableTreeNode this$0;

        public PostorderEnumeration(DefaultMutableTreeNode r3, TreeNode r4) {
            this.this$0 = r3;
            this.root = r4;
            this.children = r4.children();
            this.subtree = DefaultMutableTreeNode.EMPTY_ENUMERATION;
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            if (this.root == null) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Enumeration
        public /* bridge */ /* synthetic */ TreeNode nextElement() {
            return nextElement2();
        }

        @Override // java.util.Enumeration
        /* JADX INFO: renamed from: nextElement, reason: avoid collision after fix types in other method */
        public TreeNode nextElement2() {
            if (this.subtree.hasMoreElements() == false) goto L7;
            return this.subtree.nextElement();
        L7:
            if (this.children.hasMoreElements() == false) goto L10;
            PostorderEnumeration r3 = new PostorderEnumeration(this.this$0, this.children.nextElement());
            this.subtree = r3;
            return r3.nextElement();
        L10:
            TreeNode r4 = this.root;
            this.root = null;
            return r4;
        }
    }

    final class PreorderEnumeration implements Enumeration<TreeNode> {
        protected Stack stack;
        final /* synthetic */ DefaultMutableTreeNode this$0;

        public PreorderEnumeration(DefaultMutableTreeNode r3, TreeNode r4) {
            this.this$0 = r3;
            Vector r5 = new Vector(1);
            r5.addElement(r4);
            Stack r6 = new Stack();
            this.stack = r6;
            r6.push(r5.elements());
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            if (this.stack.empty() == false) goto L5;
            return false;
        L5:
            if (((Enumeration) this.stack.peek()).hasMoreElements() == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // java.util.Enumeration
        public /* bridge */ /* synthetic */ TreeNode nextElement() {
            return nextElement2();
        }

        @Override // java.util.Enumeration
        /* JADX INFO: renamed from: nextElement, reason: avoid collision after fix types in other method */
        public TreeNode nextElement2() {
            Enumeration r3 = (Enumeration) this.stack.peek();
            TreeNode r4 = (TreeNode) r3.nextElement();
            Enumeration r5 = r4.children();
            if (r3.hasMoreElements() == true) goto L6;
            this.stack.pop();
        L6:
            if (r5.hasMoreElements() == false) goto L8;
            this.stack.push(r5);
        L8:
            return r4;
        }
    }

    static {
        EMPTY_ENUMERATION = new AnonymousClass1();
    }

    public DefaultMutableTreeNode() {
        this(null);
    }

    private void readObject(ObjectInputStream r3) throws IOException, ClassNotFoundException {
        r3.defaultReadObject();
        Object[] r4 = (Object[]) r3.readObject();
        if (r4.length > 0) goto L5;
        return;
    L5:
        if (r4[0].equals("userObject") == false) goto L9;
        this.userObject = r4[1];
        return;
    }

    private void writeObject(ObjectOutputStream r5) throws IOException {
        r5.defaultWriteObject();
        Object r3 = this.userObject;
        if (r3 != null) goto L5;
    L7:
        Object[] r4 = new Object[0];
    L8:
        r5.writeObject(r4);
        return;
    L5:
        if ((r3 instanceof Serializable) == false) goto L7;
        r4 = new Object[]{"userObject", r3};
        goto L8
    }

    public void add(MutableTreeNode r3) {
        if (r3 != null) goto L4;
    L7:
        insert(r3, getChildCount());
        return;
    L4:
        if (r3.getParent() != this) goto L7;
        insert(r3, getChildCount() - 1);
    }

    public Enumeration breadthFirstEnumeration() {
        return new BreadthFirstEnumeration(this, this);
    }

    @Override // org.jaudiotagger.utils.tree.TreeNode
    public Enumeration children() {
        Vector r3 = this.children;
        if (r3 != null) goto L7;
        return EMPTY_ENUMERATION;
    L7:
        return r3.elements();
    }

    public Object clone() {
        DefaultMutableTreeNode r3 = (DefaultMutableTreeNode) super.clone();     // Catch: CloneNotSupportedException -> L4
        r3.children = null;     // Catch: CloneNotSupportedException -> L4
        r3.parent = null;     // Catch: CloneNotSupportedException -> L4
        return r3;
    L4:
        e = move-exception;
        throw new Error(e.toString());
    }

    public Enumeration depthFirstEnumeration() {
        return postorderEnumeration();
    }

    @Override // org.jaudiotagger.utils.tree.TreeNode
    public boolean getAllowsChildren() {
        return this.allowsChildren;
    }

    public TreeNode getChildAfter(TreeNode r3) {
        if (r3 == null) goto L14;
        int r4 = getIndex(r3);
        if (r4 == (-1)) goto L12;
        if (r4 < (getChildCount() - 1)) goto L8;
        return null;
    L8:
        return getChildAt(r4 + 1);
    L12:
        throw new IllegalArgumentException("node is not a child");
    L14:
        throw new IllegalArgumentException("argument is null");
    }

    @Override // org.jaudiotagger.utils.tree.TreeNode
    public TreeNode getChildAt(int r3) {
        Vector r4 = this.children;
        if (r4 == null) goto L7;
        return (TreeNode) r4.elementAt(r3);
    L7:
        throw new ArrayIndexOutOfBoundsException("node has no children");
    }

    public TreeNode getChildBefore(TreeNode r3) {
        if (r3 == null) goto L13;
        int r4 = getIndex(r3);
        if (r4 == (-1)) goto L11;
        if (r4 > 0) goto L7;
        return null;
    L7:
        return getChildAt(r4 - 1);
    L11:
        throw new IllegalArgumentException("argument is not a child");
    L13:
        throw new IllegalArgumentException("argument is null");
    }

    @Override // org.jaudiotagger.utils.tree.TreeNode
    public int getChildCount() {
        Vector r3 = this.children;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.size();
    }

    public int getDepth() {
        Enumeration r3 = breadthFirstEnumeration();
        Object r4 = null;
    L4:
        if (r3.hasMoreElements() == false) goto L6;
        r4 = r3.nextElement();
        goto L4
    L6:
        if (r4 == null) goto L10;
        return ((DefaultMutableTreeNode) r4).getLevel() - getLevel();
    L10:
        throw new Error("nodes should be null");
    }

    public TreeNode getFirstChild() {
        if (getChildCount() == 0) goto L7;
        return getChildAt(0);
    L7:
        throw new NoSuchElementException("node has no children");
    }

    public DefaultMutableTreeNode getFirstLeaf() {
        DefaultMutableTreeNode r3 = this;
    L4:
        if (r3.isLeaf() == true) goto L6;
        r3 = (DefaultMutableTreeNode) r3.getFirstChild();
        goto L4
    L6:
        return r3;
    }

    @Override // org.jaudiotagger.utils.tree.TreeNode
    public int getIndex(TreeNode r3) {
        if (r3 == null) goto L10;
        if (isNodeChild(r3) == true) goto L8;
        return -1;
    L8:
        return this.children.indexOf(r3);
    L10:
        throw new IllegalArgumentException("argument is null");
    }

    public TreeNode getLastChild() {
        if (getChildCount() == 0) goto L7;
        return getChildAt(getChildCount() - 1);
    L7:
        throw new NoSuchElementException("node has no children");
    }

    public DefaultMutableTreeNode getLastLeaf() {
        DefaultMutableTreeNode r3 = this;
    L4:
        if (r3.isLeaf() == true) goto L6;
        r3 = (DefaultMutableTreeNode) r3.getLastChild();
        goto L4
    L6:
        return r3;
    }

    public int getLeafCount() {
        Enumeration r3 = breadthFirstEnumeration();
        int r4 = 0;
    L4:
        if (r3.hasMoreElements() == false) goto L9;
        if (((TreeNode) r3.nextElement()).isLeaf() == false) goto L4;
        r4 = r4 + 1;
        goto L4
    L9:
        if (r4 < 1) goto L12;
        return r4;
    L12:
        throw new Error("tree has zero leaves");
    }

    public int getLevel() {
        int r3 = 0;
        TreeNode r4 = this;
    L3:
        r4 = r4.getParent();
        if (r4 == null) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return r3;
    }

    public DefaultMutableTreeNode getNextLeaf() {
        DefaultMutableTreeNode r3 = (DefaultMutableTreeNode) getParent();
        if (r3 != null) goto L6;
        return null;
    L6:
        DefaultMutableTreeNode r4 = getNextSibling();
        if (r4 == null) goto L11;
        return r4.getFirstLeaf();
    L11:
        return r3.getNextLeaf();
    }

    public DefaultMutableTreeNode getNextNode() {
        if (getChildCount() != 0) goto L16;
        DefaultMutableTreeNode r3 = getNextSibling();
        if (r3 != null) goto L14;
        DefaultMutableTreeNode r4 = (DefaultMutableTreeNode) getParent();
    L7:
        if (r4 == null) goto L8;
        DefaultMutableTreeNode r5 = r4.getNextSibling();
        if (r5 != null) goto L12;
        r4 = (DefaultMutableTreeNode) r4.getParent();
        goto L7
    L12:
        return r5;
    L8:
        return null;
    L14:
        return r3;
    L16:
        return (DefaultMutableTreeNode) getChildAt(0);
    }

    public DefaultMutableTreeNode getNextSibling() {
        DefaultMutableTreeNode r3 = (DefaultMutableTreeNode) getParent();
        if (r3 != null) goto L5;
        DefaultMutableTreeNode r4 = null;
    L6:
        if (r4 != null) goto L8;
    L12:
        return r4;
    L8:
        if (isNodeSibling(r4) == true) goto L12;
        throw new Error("child of parent is not a sibling");
    L5:
        r4 = (DefaultMutableTreeNode) r3.getChildAfter(this);
        goto L6
    }

    @Override // org.jaudiotagger.utils.tree.TreeNode
    public TreeNode getParent() {
        return this.parent;
    }

    public TreeNode[] getPath() {
        return getPathToRoot(this, 0);
    }

    protected TreeNode[] getPathToRoot(TreeNode r3, int r4) {
        if (r3 != null) goto L8;
        if (r4 != 0) goto L7;
        return null;
    L7:
        return new TreeNode[r4];
    L8:
        int r5 = r4 + 1;
        TreeNode[] r6 = getPathToRoot(r3.getParent(), r5);
        r6[r6.length - r5] = r3;
        return r6;
    }

    public DefaultMutableTreeNode getPreviousLeaf() {
        DefaultMutableTreeNode r3 = (DefaultMutableTreeNode) getParent();
        if (r3 != null) goto L6;
        return null;
    L6:
        DefaultMutableTreeNode r4 = getPreviousSibling();
        if (r4 == null) goto L11;
        return r4.getLastLeaf();
    L11:
        return r3.getPreviousLeaf();
    }

    public DefaultMutableTreeNode getPreviousNode() {
        DefaultMutableTreeNode r3 = (DefaultMutableTreeNode) getParent();
        if (r3 != null) goto L6;
        return null;
    L6:
        DefaultMutableTreeNode r4 = getPreviousSibling();
        if (r4 != null) goto L9;
        return r3;
    L9:
        if (r4.getChildCount() != 0) goto L12;
        return r4;
    L12:
        return r4.getLastLeaf();
    }

    public DefaultMutableTreeNode getPreviousSibling() {
        DefaultMutableTreeNode r3 = (DefaultMutableTreeNode) getParent();
        if (r3 != null) goto L5;
        DefaultMutableTreeNode r4 = null;
    L6:
        if (r4 != null) goto L8;
    L12:
        return r4;
    L8:
        if (isNodeSibling(r4) == true) goto L12;
        throw new Error("child of parent is not a sibling");
    L5:
        r4 = (DefaultMutableTreeNode) r3.getChildBefore(this);
        goto L6
    }

    public TreeNode getRoot() {
        TreeNode r3 = this;
    L3:
        TreeNode r4 = r3.getParent();
        if (r4 == null) goto L5;
        r3 = r4;
        goto L3
    L5:
        return r3;
    }

    public TreeNode getSharedAncestor(DefaultMutableTreeNode r4) {
        if (r4 != this) goto L5;
        return this;
    L5:
        if (r4 != null) goto L7;
        return null;
    L7:
        int r3 = getLevel();
        int r5 = r4.getLevel();
        if (r5 <= r3) goto L10;
        int r6 = r5 - r3;
        TreeNode r7 = this;
        TreeNode r8 = r4;
    L11:
        if (r6 <= 0) goto L13;
        r8 = r8.getParent();
        r6 = r6 - 1;
    L13:
        if (r8 == r7) goto L14;
        r8 = r8.getParent();
        r7 = r7.getParent();
        if (r8 != null) goto L13;
        if (r8 != null) goto L21;
        if (r7 != null) goto L21;
        return null;
    L21:
        throw new Error("nodes should be null");
    L14:
        return r8;
    L10:
        r6 = r3 - r5;
        r7 = r4;
        r8 = this;
        goto L11
    }

    public int getSiblingCount() {
        TreeNode r3 = getParent();
        if (r3 != null) goto L7;
        return 1;
    L7:
        return r3.getChildCount();
    }

    public Object getUserObject() {
        return this.userObject;
    }

    public Object[] getUserObjectPath() {
        TreeNode[] r3 = getPath();
        Object[] r4 = new Object[r3.length];
        int r5 = 0;
    L4:
        if (r5 >= r3.length) goto L6;
        r4[r5] = ((DefaultMutableTreeNode) r3[r5]).getUserObject();
        r5 = r5 + 1;
        goto L4
    L6:
        return r4;
    }

    @Override // org.jaudiotagger.utils.tree.MutableTreeNode
    public void insert(MutableTreeNode r3, int r4) {
        if (this.allowsChildren == false) goto L20;
        if (r3 == null) goto L18;
        if (isNodeAncestor(r3) == true) goto L16;
        MutableTreeNode r5 = (MutableTreeNode) r3.getParent();
        if (r5 == null) goto L10;
        r5.remove(r3);
    L10:
        r3.setParent(this);
        if (this.children != null) goto L13;
        this.children = new Vector();
    L13:
        this.children.insertElementAt(r3, r4);
        return;
    L16:
        throw new IllegalArgumentException("new child is an ancestor");
    L18:
        throw new IllegalArgumentException("new child is null");
    L20:
        throw new IllegalStateException("node does not allow children");
    }

    @Override // org.jaudiotagger.utils.tree.TreeNode
    public boolean isLeaf() {
        if (getChildCount() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isNodeAncestor(TreeNode r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        TreeNode r4 = this;
    L6:
        if (r4 == r3) goto L7;
        r4 = r4.getParent();
        if (r4 != null) goto L6;
        return false;
    L7:
        return true;
    }

    public boolean isNodeChild(TreeNode r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (getChildCount() != 0) goto L9;
        return false;
    L9:
        if (r3.getParent() != this) goto L12;
        return true;
    L12:
        return false;
    }

    public boolean isNodeDescendant(DefaultMutableTreeNode r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        return r3.isNodeAncestor(this);
    }

    public boolean isNodeRelated(DefaultMutableTreeNode r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (getRoot() != r3.getRoot()) goto L9;
        return true;
    L9:
        return false;
    }

    public boolean isNodeSibling(TreeNode r5) {
        boolean r3 = false;
        if (r5 != null) goto L6;
        return false;
    L6:
        if (r5 != this) goto L8;
        return true;
    L8:
        TreeNode r4 = getParent();
        if (r4 != null) goto L11;
    L13:
        if (r3 == true) goto L15;
    L19:
        return r3;
    L15:
        if (((DefaultMutableTreeNode) getParent()).isNodeChild(r5) == true) goto L19;
        throw new Error("sibling has different parent");
    L11:
        if (r4 != r5.getParent()) goto L13;
        r3 = true;
        goto L13
    }

    public boolean isRoot() {
        if (getParent() != null) goto L6;
        return true;
    L6:
        return false;
    }

    public Enumeration pathFromAncestorEnumeration(TreeNode r3) {
        return new PathBetweenNodesEnumeration(this, r3, this);
    }

    public Enumeration postorderEnumeration() {
        return new PostorderEnumeration(this, this);
    }

    public Enumeration preorderEnumeration() {
        return new PreorderEnumeration(this, this);
    }

    @Override // org.jaudiotagger.utils.tree.MutableTreeNode
    public void remove(int r3) {
        MutableTreeNode r4 = (MutableTreeNode) getChildAt(r3);
        this.children.removeElementAt(r3);
        r4.setParent(null);
    }

    public void removeAllChildren() {
        int r3 = getChildCount() - 1;
    L3:
        if (r3 < 0) goto L5;
        remove(r3);
        r3 = r3 - 1;
        goto L3
    }

    @Override // org.jaudiotagger.utils.tree.MutableTreeNode
    public void removeFromParent() {
        MutableTreeNode r3 = (MutableTreeNode) getParent();
        if (r3 == null) goto L6;
        r3.remove(this);
        return;
    }

    public void setAllowsChildren(boolean r3) {
        if (r3 == this.allowsChildren) goto L8;
        this.allowsChildren = r3;
        if (r3 == true) goto L9;
        removeAllChildren();
        return;
    L9:
        return;
    }

    @Override // org.jaudiotagger.utils.tree.MutableTreeNode
    public void setParent(MutableTreeNode r3) {
        this.parent = r3;
    }

    @Override // org.jaudiotagger.utils.tree.MutableTreeNode
    public void setUserObject(Object r3) {
        this.userObject = r3;
    }

    public String toString() {
        Object r3 = this.userObject;
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.toString();
    }

    public DefaultMutableTreeNode(Object r3) {
        this(r3, true);
    }

    public DefaultMutableTreeNode(Object r3, boolean r4) {
        this.parent = null;
        this.allowsChildren = r4;
        this.userObject = r3;
    }

    @Override // org.jaudiotagger.utils.tree.MutableTreeNode
    public void remove(MutableTreeNode r3) {
        if (r3 == null) goto L10;
        if (isNodeChild(r3) == false) goto L8;
        remove(getIndex(r3));
        return;
    L8:
        throw new IllegalArgumentException("argument is not a child");
    L10:
        throw new IllegalArgumentException("argument is null");
    }
}
