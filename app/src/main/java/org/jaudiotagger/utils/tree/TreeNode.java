package org.jaudiotagger.utils.tree;

import java.util.Enumeration;

/* JADX INFO: loaded from: classes6.dex */
public interface TreeNode {
    Enumeration children();

    boolean getAllowsChildren();

    TreeNode getChildAt(int r3);

    int getChildCount();

    int getIndex(TreeNode r3);

    TreeNode getParent();

    boolean isLeaf();
}
