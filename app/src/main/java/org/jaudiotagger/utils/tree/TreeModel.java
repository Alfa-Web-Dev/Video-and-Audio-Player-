package org.jaudiotagger.utils.tree;

/* JADX INFO: loaded from: classes6.dex */
public interface TreeModel {
    void addTreeModelListener(TreeModelListener r3);

    Object getChild(Object r3, int r4);

    int getChildCount(Object r3);

    int getIndexOfChild(Object r3, Object r4);

    Object getRoot();

    boolean isLeaf(Object r3);

    void removeTreeModelListener(TreeModelListener r3);

    void valueForPathChanged(TreePath r3, Object r4);
}
