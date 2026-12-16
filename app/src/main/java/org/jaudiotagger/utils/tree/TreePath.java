package org.jaudiotagger.utils.tree;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Vector;

/* JADX INFO: loaded from: classes6.dex */
public class TreePath implements Serializable {
    private transient Object lastPathComponent;
    private TreePath parentPath;

    public TreePath(Object[] r4) {
        if (r4 == null) goto L11;
        if (r4.length == 0) goto L11;
        this.lastPathComponent = r4[r4.length - 1];
        if (r4.length <= 1) goto L12;
        this.parentPath = new TreePath(r4, r4.length - 1);
        return;
    L12:
        return;
    L11:
        throw new IllegalArgumentException("path in TreePath must be non null and not empty.");
    }

    private void readObject(ObjectInputStream r3) throws IOException, ClassNotFoundException {
        r3.defaultReadObject();
        Vector r4 = (Vector) r3.readObject();
        if (r4.size() > 0) goto L5;
        return;
    L5:
        if (r4.elementAt(0).equals("lastPathComponent") == false) goto L9;
        this.lastPathComponent = r4.elementAt(1);
        return;
    }

    private void writeObject(ObjectOutputStream r3) throws IOException {
        r3.defaultWriteObject();
        Vector r4 = new Vector();
        Object r5 = this.lastPathComponent;
        if (r5 != null) goto L5;
    L7:
        r3.writeObject(r4);
        return;
    L5:
        if ((r5 instanceof Serializable) == false) goto L7;
        r4.addElement("lastPathComponent");
        r4.addElement(this.lastPathComponent);
        goto L7
    }

    public boolean equals(Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof TreePath) == false) goto L17;
        TreePath r7 = (TreePath) r6;
        if (getPathCount() == r7.getPathCount()) goto L10;
        return false;
    L10:
        TreePath r3 = this;
    L11:
        if (r3 == null) goto L16;
        if (r3.lastPathComponent.equals(r7.lastPathComponent) == false) goto L14;
        r7 = r7.parentPath;
        r3 = r3.parentPath;
        goto L11
    L14:
        return false;
    L16:
        return true;
    L17:
        return false;
    }

    public Object getLastPathComponent() {
        return this.lastPathComponent;
    }

    public TreePath getParentPath() {
        return this.parentPath;
    }

    public Object[] getPath() {
        int r3 = getPathCount();
        int r4 = r3 - 1;
        Object[] r5 = new Object[r3];
        TreePath r6 = this;
    L3:
        if (r6 == null) goto L5;
        r5[r4] = r6.lastPathComponent;
        r6 = r6.parentPath;
        r4 = r4 - 1;
        goto L3
    L5:
        return r5;
    }

    public Object getPathComponent(int r4) {
        int r3 = getPathCount();
        if (r4 < 0) goto L11;
        if (r4 >= r3) goto L11;
        int r5 = r3 - 1;
        TreePath r6 = this;
    L6:
        if (r5 == r4) goto L9;
        r6 = r6.parentPath;
        r5 = r5 - 1;
        goto L6
    L9:
        return r6.lastPathComponent;
    L11:
        throw new IllegalArgumentException("Index " + r4 + " is out of the specified range");
    }

    public int getPathCount() {
        int r3 = 0;
        TreePath r4 = this;
    L3:
        if (r4 == null) goto L5;
        r3 = r3 + 1;
        r4 = r4.parentPath;
        goto L3
    L5:
        return r3;
    }

    public int hashCode() {
        return this.lastPathComponent.hashCode();
    }

    public boolean isDescendant(TreePath r4) {
        if (r4 != this) goto L6;
        return true;
    L6:
        if (r4 == null) goto L15;
        int r3 = getPathCount();
        int r5 = r4.getPathCount();
        if (r5 >= r3) goto L10;
        return false;
    L10:
        int r6 = r5 - 1;
        if (r5 <= r3) goto L14;
        r4 = r4.getParentPath();
        r5 = r6;
        goto L10
    L14:
        return equals(r4);
    L15:
        return false;
    }

    public TreePath pathByAddingChild(Object r3) {
        if (r3 == null) goto L6;
        return new TreePath(this, r3);
    L6:
        throw new NullPointerException("Null child not allowed");
    }

    public String toString() {
        StringBuffer r3 = new StringBuffer("[");
        int r4 = getPathCount();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L7;
        if (r5 <= 0) goto L6;
        r3.append(", ");
    L6:
        r3.append(getPathComponent(r5));
        r5 = r5 + 1;
        goto L3
    L7:
        r3.append("]");
        return r3.toString();
    }

    public TreePath(Object r3) {
        if (r3 == null) goto L7;
        this.lastPathComponent = r3;
        this.parentPath = null;
        return;
    L7:
        throw new IllegalArgumentException("path in TreePath must be non null.");
    }

    protected TreePath(TreePath r3, Object r4) {
        if (r4 == null) goto L7;
        this.parentPath = r3;
        this.lastPathComponent = r4;
        return;
    L7:
        throw new IllegalArgumentException("path in TreePath must be non null.");
    }

    protected TreePath(Object[] r3, int r4) {
        int r5 = r4 - 1;
        this.lastPathComponent = r3[r5];
        if (r4 <= 1) goto L6;
        this.parentPath = new TreePath(r3, r5);
        return;
    }

    protected TreePath() {
    }
}
