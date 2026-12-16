package org.jaudiotagger.utils.tree;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.EventListener;
import java.util.Vector;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultTreeModel implements Serializable, TreeModel {
    protected boolean asksAllowsChildren;
    protected EventListenerList listenerList;
    protected TreeNode root;

    public DefaultTreeModel(TreeNode r3) {
        this(r3, false);
    }

    private void readObject(ObjectInputStream r3) throws IOException, ClassNotFoundException {
        r3.defaultReadObject();
        Vector r4 = (Vector) r3.readObject();
        if (r4.size() > 0) goto L5;
        return;
    L5:
        if (r4.elementAt(0).equals("root") == false) goto L9;
        this.root = (TreeNode) r4.elementAt(1);
        return;
    }

    private void writeObject(ObjectOutputStream r3) throws IOException {
        Vector r4 = new Vector();
        r3.defaultWriteObject();
        TreeNode r5 = this.root;
        if (r5 != null) goto L5;
    L7:
        r3.writeObject(r4);
        return;
    L5:
        if ((r5 instanceof Serializable) == false) goto L7;
        r4.addElement("root");
        r4.addElement(this.root);
        goto L7
    }

    @Override // org.jaudiotagger.utils.tree.TreeModel
    public void addTreeModelListener(TreeModelListener r3) {
        this.listenerList.add(TreeModelListener.class, r3);
    }

    public boolean asksAllowsChildren() {
        return this.asksAllowsChildren;
    }

    protected void fireTreeNodesChanged(Object r6, Object[] r7, int[] r8, Object[] r9) {
        Object[] r3 = this.listenerList.getListenerList();
        int r4 = r3.length - 2;
        TreeModelEvent r5 = null;
    L3:
        if (r4 < 0) goto L10;
        if (r3[r4] != TreeModelListener.class) goto L9;
        if (r5 != null) goto L8;
        r5 = new TreeModelEvent(r6, r7, r8, r9);
    L8:
        ((TreeModelListener) r3[r4 + 1]).treeNodesChanged(r5);
    L9:
        r4 = r4 - 2;
        goto L3
    }

    protected void fireTreeNodesInserted(Object r6, Object[] r7, int[] r8, Object[] r9) {
        Object[] r3 = this.listenerList.getListenerList();
        int r4 = r3.length - 2;
        TreeModelEvent r5 = null;
    L3:
        if (r4 < 0) goto L10;
        if (r3[r4] != TreeModelListener.class) goto L9;
        if (r5 != null) goto L8;
        r5 = new TreeModelEvent(r6, r7, r8, r9);
    L8:
        ((TreeModelListener) r3[r4 + 1]).treeNodesInserted(r5);
    L9:
        r4 = r4 - 2;
        goto L3
    }

    protected void fireTreeNodesRemoved(Object r6, Object[] r7, int[] r8, Object[] r9) {
        Object[] r3 = this.listenerList.getListenerList();
        int r4 = r3.length - 2;
        TreeModelEvent r5 = null;
    L3:
        if (r4 < 0) goto L10;
        if (r3[r4] != TreeModelListener.class) goto L9;
        if (r5 != null) goto L8;
        r5 = new TreeModelEvent(r6, r7, r8, r9);
    L8:
        ((TreeModelListener) r3[r4 + 1]).treeNodesRemoved(r5);
    L9:
        r4 = r4 - 2;
        goto L3
    }

    protected void fireTreeStructureChanged(Object r6, Object[] r7, int[] r8, Object[] r9) {
        Object[] r3 = this.listenerList.getListenerList();
        int r4 = r3.length - 2;
        TreeModelEvent r5 = null;
    L3:
        if (r4 < 0) goto L10;
        if (r3[r4] != TreeModelListener.class) goto L9;
        if (r5 != null) goto L8;
        r5 = new TreeModelEvent(r6, r7, r8, r9);
    L8:
        ((TreeModelListener) r3[r4 + 1]).treeStructureChanged(r5);
    L9:
        r4 = r4 - 2;
        goto L3
    }

    @Override // org.jaudiotagger.utils.tree.TreeModel
    public Object getChild(Object r3, int r4) {
        return ((TreeNode) r3).getChildAt(r4);
    }

    @Override // org.jaudiotagger.utils.tree.TreeModel
    public int getChildCount(Object r3) {
        return ((TreeNode) r3).getChildCount();
    }

    @Override // org.jaudiotagger.utils.tree.TreeModel
    public int getIndexOfChild(Object r3, Object r4) {
        if (r3 == null) goto L7;
        if (r4 != null) goto L6;
        return -1;
    L6:
        return ((TreeNode) r3).getIndex((TreeNode) r4);
    L7:
        return -1;
    }

    public <T extends EventListener> T[] getListeners(Class<T> r3) {
        return (T[]) this.listenerList.getListeners(r3);
    }

    public TreeNode[] getPathToRoot(TreeNode r3) {
        return getPathToRoot(r3, 0);
    }

    @Override // org.jaudiotagger.utils.tree.TreeModel
    public Object getRoot() {
        return this.root;
    }

    public TreeModelListener[] getTreeModelListeners() {
        return (TreeModelListener[]) this.listenerList.getListeners(TreeModelListener.class);
    }

    public void insertNodeInto(MutableTreeNode r3, MutableTreeNode r4, int r5) {
        r4.insert(r3, r5);
        nodesWereInserted(r4, new int[]{r5});
    }

    @Override // org.jaudiotagger.utils.tree.TreeModel
    public boolean isLeaf(Object r3) {
        if (this.asksAllowsChildren == false) goto L7;
        return !((TreeNode) r3).getAllowsChildren();
    L7:
        return ((TreeNode) r3).isLeaf();
    }

    public void nodeChanged(TreeNode r3) {
        if (this.listenerList == null) goto L15;
        if (r3 == null) goto L16;
        TreeNode r4 = r3.getParent();
        if (r4 == null) goto L12;
        int r5 = r4.getIndex(r3);
        if (r5 == (-1)) goto L17;
        nodesChanged(r4, new int[]{r5});
        return;
    L17:
        return;
    L12:
        if (r3 != getRoot()) goto L18;
        nodesChanged(r3, null);
        return;
    L18:
        return;
    L16:
        return;
    }

    public void nodeStructureChanged(TreeNode r3) {
        if (r3 == null) goto L5;
        fireTreeStructureChanged(this, getPathToRoot(r3), null, null);
        return;
    }

    public void nodesChanged(TreeNode r5, int[] r6) {
        if (r5 == null) goto L16;
        if (r6 == null) goto L12;
        int r3 = r6.length;
        if (r3 <= 0) goto L17;
        Object[] r4 = new Object[r3];
        int r7 = 0;
    L7:
        if (r7 >= r3) goto L9;
        r4[r7] = r5.getChildAt(r6[r7]);
        r7 = r7 + 1;
        goto L7
    L9:
        fireTreeNodesChanged(this, getPathToRoot(r5), r6, r4);
        return;
    L17:
        return;
    L12:
        if (r5 != getRoot()) goto L18;
        fireTreeNodesChanged(this, getPathToRoot(r5), null, null);
        return;
    L18:
        return;
    }

    public void nodesWereInserted(TreeNode r5, int[] r6) {
        if (this.listenerList == null) goto L14;
        if (r5 == null) goto L15;
        if (r6 != null) goto L7;
        return;
    L7:
        if (r6.length <= 0) goto L17;
        int r3 = r6.length;
        Object[] r4 = new Object[r3];
        int r7 = 0;
    L9:
        if (r7 >= r3) goto L11;
        r4[r7] = r5.getChildAt(r6[r7]);
        r7 = r7 + 1;
        goto L9
    L11:
        fireTreeNodesInserted(this, getPathToRoot(r5), r6, r4);
        return;
    L17:
        return;
    L15:
        return;
    }

    public void nodesWereRemoved(TreeNode r3, int[] r4, Object[] r5) {
        if (r3 == null) goto L6;
        if (r4 == null) goto L7;
        fireTreeNodesRemoved(this, getPathToRoot(r3), r4, r5);
        return;
    L7:
        return;
    }

    public void reload() {
        reload(this.root);
    }

    public void removeNodeFromParent(MutableTreeNode r4) {
        MutableTreeNode r3 = (MutableTreeNode) r4.getParent();
        if (r3 == null) goto L7;
        int[] r5 = {r3.getIndex(r4)};
        r3.remove(r5[0]);
        nodesWereRemoved(r3, r5, new Object[]{r4});
        return;
    L7:
        throw new IllegalArgumentException("node does not have a parent.");
    }

    @Override // org.jaudiotagger.utils.tree.TreeModel
    public void removeTreeModelListener(TreeModelListener r3) {
        this.listenerList.remove(TreeModelListener.class, r3);
    }

    public void setAsksAllowsChildren(boolean r3) {
        this.asksAllowsChildren = r3;
    }

    public void setRoot(TreeNode r3) {
        TreeNode r4 = this.root;
        this.root = r3;
        if (r3 != null) goto L7;
        if (r4 == null) goto L7;
        fireTreeStructureChanged(this, null);
        return;
    L7:
        nodeStructureChanged(r3);
    }

    @Override // org.jaudiotagger.utils.tree.TreeModel
    public void valueForPathChanged(TreePath r3, Object r4) {
        MutableTreeNode r5 = (MutableTreeNode) r3.getLastPathComponent();
        r5.setUserObject(r4);
        nodeChanged(r5);
    }

    public DefaultTreeModel(TreeNode r3, boolean r4) {
        this.listenerList = new EventListenerList();
        this.root = r3;
        this.asksAllowsChildren = r4;
    }

    protected TreeNode[] getPathToRoot(TreeNode r3, int r4) {
        if (r3 != null) goto L8;
        if (r4 != 0) goto L7;
        return null;
    L7:
        return new TreeNode[r4];
    L8:
        int r5 = r4 + 1;
        if (r3 != this.root) goto L11;
        TreeNode[] r6 = new TreeNode[r5];
    L12:
        r6[r6.length - r5] = r3;
        return r6;
    L11:
        r6 = getPathToRoot(r3.getParent(), r5);
        goto L12
    }

    public void reload(TreeNode r3) {
        if (r3 == null) goto L5;
        fireTreeStructureChanged(this, getPathToRoot(r3), null, null);
        return;
    }

    private void fireTreeStructureChanged(Object r6, TreePath r7) {
        Object[] r3 = this.listenerList.getListenerList();
        int r4 = r3.length - 2;
        TreeModelEvent r5 = null;
    L3:
        if (r4 < 0) goto L10;
        if (r3[r4] != TreeModelListener.class) goto L9;
        if (r5 != null) goto L8;
        r5 = new TreeModelEvent(r6, r7);
    L8:
        ((TreeModelListener) r3[r4 + 1]).treeStructureChanged(r5);
    L9:
        r4 = r4 - 2;
        goto L3
    }
}
