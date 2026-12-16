package org.jaudiotagger.utils.tree;

/* JADX INFO: loaded from: classes6.dex */
public interface MutableTreeNode extends TreeNode {
    void insert(MutableTreeNode r3, int r4);

    void remove(int r3);

    void remove(MutableTreeNode r3);

    void removeFromParent();

    void setParent(MutableTreeNode r3);

    void setUserObject(Object r3);
}
