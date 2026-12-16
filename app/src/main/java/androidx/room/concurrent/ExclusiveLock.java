package androidx.room.concurrent;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0001\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\u000e\u001a\u0002H\u000f\"\u0004\b\u0000\u0010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\u0010\u0016R\u0014\u0010\b\u001a\u00060\tj\u0002`\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Landroidx/room/concurrent/ExclusiveLock;", "", "filename", "", "useFileLock", "", "<init>", "(Ljava/lang/String;Z)V", "threadLock", "Ljava/util/concurrent/locks/ReentrantLock;", "Landroidx/room/concurrent/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "fileLock", "Landroidx/room/concurrent/FileLock;", "withLock", "T", "onLocked", "Lkotlin/Function0;", "onLockError", "Lkotlin/Function1;", "", "", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Companion", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ExclusiveLock {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final Map<String, ReentrantLock> threadLocksMap = null;

    @Nullable
    private final FileLock fileLock;

    @NotNull
    private final ReentrantLock threadLock;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\n\u001a\u00060\bj\u0002`\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\b\u0012\u00060\bj\u0002`\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/room/concurrent/ExclusiveLock$Companion;", "", "Landroidx/room/concurrent/SynchronizedObject;", "<init>", "()V", "threadLocksMap", "", "", "Ljava/util/concurrent/locks/ReentrantLock;", "Landroidx/room/concurrent/ReentrantLock;", "getThreadLock", "key", "(Ljava/lang/String;)Ljava/util/concurrent/locks/ReentrantLock;", "getFileLock", "Landroidx/room/concurrent/FileLock;", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public static final /* synthetic */ FileLock access$getFileLock(Companion r3, String r4) {
            return r3.getFileLock(r4);
        }

        public static final /* synthetic */ ReentrantLock access$getThreadLock(Companion r3, String r4) {
            return r3.getThreadLock(r4);
        }

        private final FileLock getFileLock(String r3) {
            return new FileLock(r3);
        }

        private final ReentrantLock getThreadLock(String r3) {
            monitor-enter(this);
            Map r4 = ExclusiveLock.access$getThreadLocksMap$cp();     // Catch: Throwable -> L6
            Object r5 = r4.get(r3);     // Catch: Throwable -> L6
            if (r5 != null) goto L8;
            r5 = new ReentrantLock();     // Catch: Throwable -> L6
            r4.put(r3, r5);     // Catch: Throwable -> L6
        L8:
            ReentrantLock r6 = (ReentrantLock) r5;     // Catch: Throwable -> L6
            monitor-exit(this);
            return r6;
        L6:
            th = move-exception;
            throw th;
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        threadLocksMap = new LinkedHashMap();
    }

    public ExclusiveLock(@NotNull String r3, boolean r4) {
        Intrinsics.h(r3, "filename");
        Companion r5 = Companion;
        this.threadLock = Companion.access$getThreadLock(r5, r3);
        if (r4 == false) goto L5;
        FileLock r6 = Companion.access$getFileLock(r5, r3);
    L6:
        this.fileLock = r6;
        return;
    L5:
        r6 = null;
        goto L6
    }

    public static final /* synthetic */ Map access$getThreadLocksMap$cp() {
        return threadLocksMap;
    }

    public final <T> T withLock(@NotNull Function0<? extends T> r3, @NotNull Function1 r4) {
        Intrinsics.h(r3, "onLocked");
        Intrinsics.h(r4, "onLockError");
        this.threadLock.lock();
        boolean r5 = false;
        FileLock r6 = this.fileLock;     // Catch: Throwable -> L7
        if (r6 == null) goto L9;
        r6.lock();     // Catch: Throwable -> L7
    L9:
        r5 = true;
        T r7 = (T) r3.invoke();
        FileLock r8 = this.fileLock;     // Catch: Throwable -> L7
        if (r8 == null) goto L14;
        r8.unlock();     // Catch: Throwable -> L7
    L14:
        this.threadLock.unlock();
        return r7;
    L16:
        th = move-exception;
        FileLock r9 = this.fileLock;     // Catch: Throwable -> L7
        if (r9 == null) goto L20;
        r9.unlock();     // Catch: Throwable -> L7
    L20:
        throw th;     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        if (r5 == false) goto L25;
        throw th;     // Catch: Throwable -> L23
    L25:
        r4.invoke(th);     // Catch: Throwable -> L23
        throw new KotlinNothingValueException();     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        this.threadLock.unlock();
        throw th;
    }
}
