package org.jaudiotagger.utils.tree;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.EventListener;

/* JADX INFO: loaded from: classes6.dex */
public class EventListenerList implements Serializable {
    private static final Object[] NULL_ARRAY = null;
    protected transient Object[] listenerList;

    static {
        NULL_ARRAY = new Object[0];
    }

    public EventListenerList() {
        this.listenerList = NULL_ARRAY;
    }

    private void readObject(ObjectInputStream r5) throws IOException, ClassNotFoundException {
        this.listenerList = NULL_ARRAY;
        r5.defaultReadObject();
    L3:
        Object r3 = r5.readObject();
        if (r3 == null) goto L6;
        ClassLoader r4 = Thread.currentThread().getContextClassLoader();
        EventListener r6 = (EventListener) r5.readObject();
        add(Class.forName((String) r3, true, r4), r6);
        goto L3
    }

    private void writeObject(ObjectOutputStream r6) throws IOException {
        Object[] r3 = this.listenerList;
        r6.defaultWriteObject();
        int r4 = 0;
    L4:
        if (r4 >= r3.length) goto L11;
        Class r5 = (Class) r3[r4];
        EventListener r7 = (EventListener) r3[r4 + 1];
        if (r7 == null) goto L10;
        if ((r7 instanceof Serializable) == false) goto L10;
        r6.writeObject(r5.getName());
        r6.writeObject(r7);
    L10:
        r4 = r4 + 2;
        goto L4
    L11:
        r6.writeObject(null);
    }

    public synchronized <T extends EventListener> void add(Class<T> r5, T r6) {
        monitor-enter(this);
        if (r6 != null) goto L20;
        monitor-exit(this);
        return;
    L20:
    L11:
        th = move-exception;
        throw th;
    L7:
        if (r5.isInstance(r6) == false) goto L17;
        Object[] r3 = this.listenerList;     // Catch: Throwable -> L11
        if (r3 != NULL_ARRAY) goto L13;
        this.listenerList = new Object[]{r5, r6};     // Catch: Throwable -> L11
    L14:
        monitor-exit(this);
        return;
    L13:
        int r4 = r3.length;     // Catch: Throwable -> L11
        Object[] r7 = new Object[r4 + 2];     // Catch: Throwable -> L11
        System.arraycopy(r3, 0, r7, 0, r4);     // Catch: Throwable -> L11
        r7[r4] = r5;     // Catch: Throwable -> L11
        r7[r4 + 1] = r6;     // Catch: Throwable -> L11
        this.listenerList = r7;     // Catch: Throwable -> L11
        goto L14
    L17:
        throw new IllegalArgumentException("Listener " + r6 + " is not of type " + r5);     // Catch: Throwable -> L11
    }

    public int getListenerCount() {
        return this.listenerList.length / 2;
    }

    public Object[] getListenerList() {
        return this.listenerList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends EventListener> T[] getListeners(Class<T> r7) {
        Object[] r3 = this.listenerList;
        T[] r4 = (T[]) ((EventListener[]) Array.newInstance(r7, getListenerCount(r3, r7)));
        int r5 = r3.length - 2;
        int r6 = 0;
    L3:
        if (r5 < 0) goto L8;
        if (r3[r5] != r7) goto L7;
        r4[r6] = (EventListener) r3[r5 + 1];
        r6 = r6 + 1;
    L7:
        r5 = r5 - 2;
        goto L3
    L8:
        return r4;
    }

    public synchronized <T extends EventListener> void remove(Class<T> r5, T r6) {
        monitor-enter(this);
        if (r6 != null) goto L33;
        monitor-exit(this);
        return;
    L33:
    L16:
        th = move-exception;
        throw th;
    L7:
        if (r5.isInstance(r6) == false) goto L30;
        int r3 = this.listenerList.length - 2;     // Catch: Throwable -> L16
    L10:
        if (r3 < 0) goto L19;
        Object[] r4 = this.listenerList;     // Catch: Throwable -> L16
        if (r4[r3] != r5) goto L18;
        if (r4[r3 + 1].equals(r6) != true) goto L18;
    L20:
        if (r3 == (-1)) goto L27;
        Object[] r7 = this.listenerList;     // Catch: Throwable -> L16
        int r8 = r7.length - 2;     // Catch: Throwable -> L16
        Object[] r9 = new Object[r8];     // Catch: Throwable -> L16
        System.arraycopy(r7, 0, r9, 0, r3);     // Catch: Throwable -> L16
        if (r3 >= r8) goto L24;
        System.arraycopy(this.listenerList, r3 + 2, r9, r3, r8 - r3);     // Catch: Throwable -> L16
    L24:
        if (r8 != 0) goto L26;
        r9 = NULL_ARRAY;     // Catch: Throwable -> L16
    L26:
        this.listenerList = r9;     // Catch: Throwable -> L16
    L27:
        monitor-exit(this);
        return;
    L18:
        r3 = r3 - 2;     // Catch: Throwable -> L16
        goto L10
    L19:
        r3 = -1;
        goto L20
    L30:
        throw new IllegalArgumentException("Listener " + r6 + " is not of type " + r5);     // Catch: Throwable -> L16
    }

    public String toString() {
        Object[] r3 = this.listenerList;
        String r4 = "EventListenerList: " + (r3.length / 2) + " listeners: ";
        int r5 = 0;
    L4:
        if (r5 > (r3.length - 2)) goto L6;
        r4 = (r4 + " type " + ((Class) r3[r5]).getName()) + " listener " + r3[r5 + 1];
        r5 = r5 + 2;
        goto L4
    L6:
        return r4;
    }

    public int getListenerCount(Class<?> r3) {
        return getListenerCount(this.listenerList, r3);
    }

    private int getListenerCount(Object[] r4, Class r5) {
        int r3 = 0;
        int r6 = 0;
    L4:
        if (r3 >= r4.length) goto L9;
        if (r5 != ((Class) r4[r3])) goto L8;
        r6 = r6 + 1;
    L8:
        r3 = r3 + 2;
        goto L4
    L9:
        return r6;
    }
}
