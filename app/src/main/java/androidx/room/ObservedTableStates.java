package androidx.room;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001 B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u0018J\u0015\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u001aJ\r\u0010\u001b\u001a\u00020\u001cH\u0000¢\u0006\u0002\b\u001dJ\r\u0010\u001e\u001a\u00020\u001cH\u0000¢\u0006\u0002\b\u001fR\u0014\u0010\u0006\u001a\u00060\u0007j\u0002`\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Landroidx/room/ObservedTableStates;", "", "size", "", "<init>", "(I)V", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "Landroidx/room/concurrent/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "tableObserversCount", "", "tableObservedState", "", "needsSync", "", "getTablesToSync", "", "Landroidx/room/ObservedTableStates$ObserveOp;", "getTablesToSync$room_runtime_release", "()[Landroidx/room/ObservedTableStates$ObserveOp;", "onObserverAdded", "tableIds", "", "onObserverAdded$room_runtime_release", "onObserverRemoved", "onObserverRemoved$room_runtime_release", "resetTriggerState", "", "resetTriggerState$room_runtime_release", "forceNeedSync", "forceNeedSync$room_runtime_release", "ObserveOp", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension
public final class ObservedTableStates {

    @NotNull
    private final ReentrantLock lock;
    private boolean needsSync;

    @NotNull
    private final boolean[] tableObservedState;

    @NotNull
    private final long[] tableObserversCount;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/room/ObservedTableStates$ObserveOp;", "", "<init>", "(Ljava/lang/String;I)V", "NO_OP", "ADD", "REMOVE", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final enum ObserveOp extends Enum<ObserveOp> {
        private static final /* synthetic */ EnumEntries $ENTRIES = null;
        private static final /* synthetic */ ObserveOp[] $VALUES = null;
        public static final ObserveOp ADD = null;
        public static final ObserveOp NO_OP = null;
        public static final ObserveOp REMOVE = null;

        private static final /* synthetic */ ObserveOp[] $values() {
            return new ObserveOp[]{NO_OP, ADD, REMOVE};
        }

        static {
            NO_OP = new ObserveOp("NO_OP", 0);
            ADD = new ObserveOp("ADD", 1);
            REMOVE = new ObserveOp("REMOVE", 2);
            ObserveOp[] r3 = $values();
            $VALUES = r3;
            $ENTRIES = EnumEntriesKt.a(r3);
        }

        private ObserveOp(String r3, int r4) {
            super(r3, r4);
        }

        @NotNull
        public static EnumEntries<ObserveOp> getEntries() {
            return $ENTRIES;
        }

        public static ObserveOp valueOf(String r3) {
            return (ObserveOp) Enum.valueOf(ObserveOp.class, r3);
        }

        public static ObserveOp[] values() {
            return (ObserveOp[]) $VALUES.clone();
        }
    }

    public ObservedTableStates(int r3) {
        this.lock = new ReentrantLock();
        this.tableObserversCount = new long[r3];
        this.tableObservedState = new boolean[r3];
    }

    public final void forceNeedSync$room_runtime_release() {
        ReentrantLock r3 = this.lock;
        r3.lock();
        this.needsSync = true;     // Catch: Throwable -> L6
        Unit r4 = Unit.f86163a;     // Catch: Throwable -> L6
        r3.unlock();
        return;
    L6:
        th = move-exception;
        r3.unlock();
        throw th;
    }

    @Nullable
    public final ObserveOp[] getTablesToSync$room_runtime_release() {
        ReentrantLock r3 = this.lock;
        r3.lock();
    L20:
        th = move-exception;
        r3.unlock();
        throw th;
    L4:
        ObserveOp[] r4 = null;
        if (this.needsSync == true) goto L9;
        r3.unlock();
        return null;
    L9:
        this.needsSync = false;     // Catch: Throwable -> L20
        int r5 = this.tableObserversCount.length;     // Catch: Throwable -> L20
        ObserveOp[] r6 = new ObserveOp[r5];     // Catch: Throwable -> L20
        int r7 = 0;
        boolean r8 = false;
    L10:
        if (r7 >= r5) goto L26;
        boolean r9 = true;
        if (this.tableObserversCount[r7] <= 0) goto L14;
        boolean r10 = true;
    L15:
        boolean[] r11 = this.tableObservedState;     // Catch: Throwable -> L20
        if (r10 == r11[r7]) goto L23;
        r11[r7] = r10;     // Catch: Throwable -> L20
        if (r10 == false) goto L22;
        ObserveOp r12 = ObserveOp.ADD;     // Catch: Throwable -> L20
    L24:
        r6[r7] = r12;     // Catch: Throwable -> L20
        r7 = r7 + 1;
        r8 = r9;
        goto L10
    L22:
        r12 = ObserveOp.REMOVE;     // Catch: Throwable -> L20
        goto L24
    L23:
        r9 = r8;
        r12 = ObserveOp.NO_OP;     // Catch: Throwable -> L20
        goto L24
    L14:
        r10 = false;
        goto L15
    L26:
        if (r8 == false) goto L28;
        r4 = r6;
    L28:
        r3.unlock();
        return r4;
    }

    public final boolean onObserverAdded$room_runtime_release(@NotNull int[] r11) {
        Intrinsics.h(r11, "tableIds");
        ReentrantLock r3 = this.lock;
        r3.lock();
        int r4 = r11.length;     // Catch: Throwable -> L9
        int r5 = 0;
        boolean r6 = false;
    L4:
        if (r5 >= r4) goto L12;
        int r7 = r11[r5];     // Catch: Throwable -> L9
        long[] r8 = this.tableObserversCount;     // Catch: Throwable -> L9
        long r9 = r8[r7];     // Catch: Throwable -> L9
        r8[r7] = 1 + r9;     // Catch: Throwable -> L9
        if (r9 != 0) goto L11;
        r6 = true;
        this.needsSync = true;     // Catch: Throwable -> L9
    L11:
        r5 = r5 + 1;
        goto L4
    L12:
        r3.unlock();
        return r6;
    L9:
        th = move-exception;
        r3.unlock();
        throw th;
    }

    public final boolean onObserverRemoved$room_runtime_release(@NotNull int[] r13) {
        Intrinsics.h(r13, "tableIds");
        ReentrantLock r3 = this.lock;
        r3.lock();
        int r4 = r13.length;     // Catch: Throwable -> L9
        int r5 = 0;
        boolean r6 = false;
    L4:
        if (r5 >= r4) goto L12;
        int r7 = r13[r5];     // Catch: Throwable -> L9
        long[] r8 = this.tableObserversCount;     // Catch: Throwable -> L9
        long r9 = r8[r7];     // Catch: Throwable -> L9
        r8[r7] = r9 - 1;     // Catch: Throwable -> L9
        if (r9 != 1) goto L11;
        r6 = true;
        this.needsSync = true;     // Catch: Throwable -> L9
    L11:
        r5 = r5 + 1;
        goto L4
    L12:
        r3.unlock();
        return r6;
    L9:
        th = move-exception;
        r3.unlock();
        throw th;
    }

    public final void resetTriggerState$room_runtime_release() {
        ReentrantLock r3 = this.lock;
        r3.lock();
        ArraysKt.C(this.tableObservedState, false, 0, 0, 6, null);     // Catch: Throwable -> L6
        this.needsSync = true;     // Catch: Throwable -> L6
        Unit r4 = Unit.f86163a;     // Catch: Throwable -> L6
        r3.unlock();
        return;
    L6:
        th = move-exception;
        r3.unlock();
        throw th;
    }
}
