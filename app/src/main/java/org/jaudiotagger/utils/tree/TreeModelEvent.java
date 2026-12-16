package org.jaudiotagger.utils.tree;

import java.util.EventObject;

/* JADX INFO: loaded from: classes6.dex */
public class TreeModelEvent extends EventObject {
    protected int[] childIndices;
    protected Object[] children;
    protected TreePath path;

    public TreeModelEvent(Object r3, Object[] r4, int[] r5, Object[] r6) {
        this(r3, new TreePath(r4), r5, r6);
    }

    public int[] getChildIndices() {
        int[] r3 = this.childIndices;
        if (r3 == null) goto L6;
        int r4 = r3.length;
        int[] r5 = new int[r4];
        System.arraycopy(r3, 0, r5, 0, r4);
        return r5;
    L6:
        return null;
    }

    public Object[] getChildren() {
        Object[] r3 = this.children;
        if (r3 == null) goto L6;
        int r4 = r3.length;
        Object[] r5 = new Object[r4];
        System.arraycopy(r3, 0, r5, 0, r4);
        return r5;
    L6:
        return null;
    }

    public Object[] getPath() {
        TreePath r3 = this.path;
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3.getPath();
    }

    public TreePath getTreePath() {
        return this.path;
    }

    @Override // java.util.EventObject
    public String toString() {
        StringBuffer r3 = new StringBuffer();
        r3.append(getClass().getName() + " " + Integer.toString(hashCode()));
        if (this.path == null) goto L5;
        r3.append(" path " + this.path);
    L5:
        int r4 = 0;
        if (this.childIndices == null) goto L13;
        r3.append(" indices [ ");
        int r5 = 0;
    L9:
        if (r5 >= this.childIndices.length) goto L11;
        r3.append(Integer.toString(this.childIndices[r5]) + " ");
        r5 = r5 + 1;
        goto L9
    L11:
        r3.append("]");
    L13:
        if (this.children == null) goto L20;
        r3.append(" children [ ");
    L16:
        if (r4 >= this.children.length) goto L18;
        r3.append(this.children[r4] + " ");
        r4 = r4 + 1;
        goto L16
    L18:
        r3.append("]");
    L20:
        return r3.toString();
    }

    public TreeModelEvent(Object r3, TreePath r4, int[] r5, Object[] r6) {
        super(r3);
        this.path = r4;
        this.childIndices = r5;
        this.children = r6;
    }

    public TreeModelEvent(Object r3, Object[] r4) {
        this(r3, new TreePath(r4));
    }

    public TreeModelEvent(Object r3, TreePath r4) {
        super(r3);
        this.path = r4;
        this.childIndices = new int[0];
    }
}
