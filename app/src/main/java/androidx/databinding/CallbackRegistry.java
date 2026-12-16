package androidx.databinding;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CallbackRegistry<C, T, A> implements Cloneable {
    private static final String TAG = "CallbackRegistry";
    private List<C> mCallbacks;
    private long mFirst64Removed;
    private int mNotificationLevel;
    private final NotifierCallback<C, T, A> mNotifier;
    private long[] mRemainderRemoved;

    public static abstract class NotifierCallback<C, T, A> {
        public NotifierCallback() {
        }

        public abstract void onNotifyCallback(C r3, T r4, int r5, A r6);
    }

    public CallbackRegistry(NotifierCallback<C, T, A> r3) {
        this.mCallbacks = new ArrayList();
        this.mFirst64Removed = 0;
        this.mNotifier = r3;
    }

    private boolean isRemoved(int r11) {
        if (r11 < 64) goto L5;
        long[] r7 = this.mRemainderRemoved;
        if (r7 != null) goto L11;
        return false;
    L11:
        int r8 = (r11 / 64) - 1;
        if (r8 < r7.length) goto L14;
        return false;
    L14:
        long r3 = 1 << (r11 % 64);
        if ((r3 & r7[r8]) == 0) goto L17;
        return true;
    L17:
        return false;
    L5:
        if (((1 << r11) & this.mFirst64Removed) == 0) goto L7;
        return true;
    L7:
        return false;
    }

    private void notifyFirst64(T r11, int r12, A r13) {
        notifyCallbacks(r11, r12, r13, 0, Math.min(64, this.mCallbacks.size()), this.mFirst64Removed);
    }

    private void notifyRecurse(T r10, int r11, A r12) {
        int r6 = this.mCallbacks.size();
        long[] r3 = this.mRemainderRemoved;
        if (r3 != null) goto L5;
        int r4 = -1;
    L6:
        notifyRemainder(r10, r11, r12, r4);
        notifyCallbacks(r10, r11, r12, (r4 + 2) * 64, r6, 0);
        return;
    L5:
        r4 = r3.length - 1;
        goto L6
    }

    private void notifyRemainder(T r10, int r11, A r12, int r13) {
        if (r13 >= 0) goto L5;
        notifyFirst64(r10, r11, r12);
        return;
    L5:
        long r7 = this.mRemainderRemoved[r13];
        int r5 = (r13 + 1) * 64;
        int r6 = Math.min(this.mCallbacks.size(), r5 + 64);
        notifyRemainder(r10, r11, r12, r13 - 1);
        notifyCallbacks(r10, r11, r12, r5, r6, r7);
    }

    private void removeRemovedCallbacks(int r8, long r9) {
        int r3 = r8 + 63;
        long r4 = Long.MIN_VALUE;
    L3:
        if (r3 < r8) goto L8;
        if ((r9 & r4) == 0) goto L7;
        this.mCallbacks.remove(r3);
    L7:
        r4 = r4 >>> 1;
        r3 = r3 - 1;
        goto L3
    }

    private void setRemovalBit(int r9) {
        if (r9 >= 64) goto L6;
        this.mFirst64Removed = (1 << r9) | this.mFirst64Removed;
        return;
    L6:
        int r3 = (r9 / 64) - 1;
        long[] r4 = this.mRemainderRemoved;
        if (r4 != null) goto L10;
        this.mRemainderRemoved = new long[this.mCallbacks.size() / 64];
    L12:
        long r5 = 1 << (r9 % 64);
        long[] r10 = this.mRemainderRemoved;
        r10[r3] = r5 | r10[r3];
        return;
    L10:
        if (r4.length > r3) goto L12;
        long[] r6 = new long[this.mCallbacks.size() / 64];
        long[] r7 = this.mRemainderRemoved;
        System.arraycopy(r7, 0, r6, 0, r7.length);
        this.mRemainderRemoved = r6;
        goto L12
    }

    public synchronized void add(C r3) {
        monitor-enter(this);
        if (r3 == null) goto L15;
        int r4 = this.mCallbacks.lastIndexOf(r3);     // Catch: Throwable -> L9
        if (r4 >= 0) goto L7;
    L11:
        this.mCallbacks.add(r3);     // Catch: Throwable -> L9
    L12:
        monitor-exit(this);
        return;
    L7:
        if (isRemoved(r4) == false) goto L12;
    L15:
        throw new IllegalArgumentException("callback cannot be null");     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public synchronized void clear() {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (this.mNotificationLevel != 0) goto L9;
        this.mCallbacks.clear();     // Catch: Throwable -> L6
    L14:
        monitor-exit(this);
        return;
    L9:
        if (this.mCallbacks.isEmpty() == true) goto L14;
        int r3 = this.mCallbacks.size() - 1;     // Catch: Throwable -> L6
    L11:
        if (r3 < 0) goto L14;
        setRemovalBit(r3);     // Catch: Throwable -> L6
        r3 = r3 - 1;
        goto L11
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m47clone() throws CloneNotSupportedException {
        return clone();
    }

    public synchronized ArrayList<C> copyCallbacks() {
        monitor-enter(this);
        ArrayList<C> r3 = new ArrayList(this.mCallbacks.size());     // Catch: Throwable -> L9
        int r4 = this.mCallbacks.size();     // Catch: Throwable -> L9
        int r5 = 0;
    L4:
        if (r5 >= r4) goto L12;
        if (isRemoved(r5) == true) goto L11;
        r3.add(this.mCallbacks.get(r5));     // Catch: Throwable -> L9
    L11:
        r5 = r5 + 1;
        goto L4
    L12:
        monitor-exit(this);
        return r3;
    L9:
        th = move-exception;
        throw th;
    }

    public synchronized boolean isEmpty() {
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L5:
        if (this.mCallbacks.isEmpty() == false) goto L10;
        monitor-exit(this);
        return true;
    L10:
        if (this.mNotificationLevel != 0) goto L13;
        monitor-exit(this);
        return false;
    L13:
        int r3 = this.mCallbacks.size();     // Catch: Throwable -> L20
        int r4 = 0;
    L14:
        if (r4 >= r3) goto L22;
        if (isRemoved(r4) == false) goto L17;
        r4 = r4 + 1;
        goto L14
    L17:
        monitor-exit(this);
        return false;
    L22:
        monitor-exit(this);
        return true;
    }

    public synchronized void notifyCallbacks(T r4, int r5, A r6) {
        monitor-enter(this);
        this.mNotificationLevel++;     // Catch: Throwable -> L12
        notifyRecurse(r4, r5, r6);     // Catch: Throwable -> L12
        int r7 = this.mNotificationLevel - 1;     // Catch: Throwable -> L12
        this.mNotificationLevel = r7;     // Catch: Throwable -> L12
        if (r7 != 0) goto L18;
        long[] r8 = this.mRemainderRemoved;     // Catch: Throwable -> L12
        if (r8 == null) goto L15;
        int r9 = r8.length - 1;     // Catch: Throwable -> L12
    L8:
        if (r9 < 0) goto L15;
        long r3 = this.mRemainderRemoved[r9];     // Catch: Throwable -> L12
        if (r3 == 0) goto L14;
        removeRemovedCallbacks((r9 + 1) * 64, r3);     // Catch: Throwable -> L12
        this.mRemainderRemoved[r9] = 0;     // Catch: Throwable -> L12
    L14:
        r9 = r9 - 1;     // Catch: Throwable -> L12
    L15:
        long r10 = this.mFirst64Removed;     // Catch: Throwable -> L12
        if (r10 == 0) goto L18;
        removeRemovedCallbacks(0, r10);     // Catch: Throwable -> L12
        this.mFirst64Removed = 0;     // Catch: Throwable -> L12
    L18:
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public synchronized void remove(C r3) {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (this.mNotificationLevel != 0) goto L8;
        this.mCallbacks.remove(r3);     // Catch: Throwable -> L6
    L11:
        monitor-exit(this);
        return;
    L8:
        int r4 = this.mCallbacks.lastIndexOf(r3);     // Catch: Throwable -> L6
        if (r4 < 0) goto L11;
        setRemovalBit(r4);     // Catch: Throwable -> L6
        goto L11
    }

    public synchronized CallbackRegistry<C, T, A> clone() {
        monitor-enter(this);
        CallbackRegistry<C, T, A> r3 = (CallbackRegistry) super.clone();     // Catch: Throwable -> L12 CloneNotSupportedException -> L17
        r3.mFirst64Removed = 0;     // Catch: Throwable -> L12 CloneNotSupportedException -> L14
        r3.mRemainderRemoved = null;     // Catch: Throwable -> L12 CloneNotSupportedException -> L14
        int r4 = 0;
        r3.mNotificationLevel = 0;     // Catch: Throwable -> L12 CloneNotSupportedException -> L14
        r3.mCallbacks = new ArrayList();     // Catch: Throwable -> L12 CloneNotSupportedException -> L14
        int r5 = this.mCallbacks.size();     // Catch: Throwable -> L12 CloneNotSupportedException -> L14
    L7:
        if (r4 >= r5) goto L20;
        if (isRemoved(r4) == true) goto L16;
        r3.mCallbacks.add(this.mCallbacks.get(r4));     // Catch: Throwable -> L12 CloneNotSupportedException -> L14
    L16:
        r4 = r4 + 1;
    L20:
        monitor-exit(this);
        return r3;
    L14:
        CloneNotSupportedException e3 = e;
    L19:
        e3.printStackTrace();     // Catch: Throwable -> L12
    L17:
        e = move-exception;
        r3 = null;
        e3 = e;
    L12:
        th = move-exception;
        throw th;
    }

    public synchronized void copyCallbacks(List<C> r4) {
        monitor-enter(this);
        r4.clear();     // Catch: Throwable -> L9
        int r3 = this.mCallbacks.size();     // Catch: Throwable -> L9
        int r5 = 0;
    L4:
        if (r5 >= r3) goto L12;
        if (isRemoved(r5) == true) goto L11;
        r4.add(this.mCallbacks.get(r5));     // Catch: Throwable -> L9
    L11:
        r5 = r5 + 1;
        goto L4
    L12:
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void notifyCallbacks(T r7, int r8, A r9, int r10, int r11, long r12) {
        long r3 = 1;
    L3:
        if (r10 >= r11) goto L8;
        if ((r12 & r3) != 0) goto L7;
        this.mNotifier.onNotifyCallback(this.mCallbacks.get(r10), r7, r8, r9);
    L7:
        r3 = r3 << 1;
        r10 = r10 + 1;
        goto L3
    }
}
