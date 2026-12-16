package androidx.sqlite.util;

import android.util.Log;
import androidx.annotation.RestrictTo;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\u0011\u001a\u00020\u0010R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Landroidx/sqlite/util/ProcessLock;", "", "name", "", "lockDir", "Ljava/io/File;", "processLock", "", "<init>", "(Ljava/lang/String;Ljava/io/File;Z)V", "lockFile", "threadLock", "Ljava/util/concurrent/locks/Lock;", "lockChannel", "Ljava/nio/channels/FileChannel;", "lock", "", "unlock", "Companion", "sqlite-framework_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
@SourceDebugExtension
public final class ProcessLock {

    @NotNull
    private static final Companion Companion = null;

    @NotNull
    private static final String TAG = "SupportSQLiteLock";

    @NotNull
    private static final Map<String, Lock> threadLocksMap = null;

    @Nullable
    private FileChannel lockChannel;

    @Nullable
    private final File lockFile;
    private final boolean processLock;

    @NotNull
    private final Lock threadLock;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Landroidx/sqlite/util/ProcessLock$Companion;", "", "<init>", "()V", AbstractID3v1Tag.TAG, "", "threadLocksMap", "", "Ljava/util/concurrent/locks/Lock;", "getThreadLock", "key", "sqlite-framework_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public static final /* synthetic */ Lock access$getThreadLock(Companion r3, String r4) {
            return r3.getThreadLock(r4);
        }

        private final Lock getThreadLock(String r4) {
            Map r3 = ProcessLock.access$getThreadLocksMap$cp();
            monitor-enter(r3);
            Map r5 = ProcessLock.access$getThreadLocksMap$cp();     // Catch: Throwable -> L7
            Object r6 = r5.get(r4);     // Catch: Throwable -> L7
            if (r6 != null) goto L9;
            r6 = new ReentrantLock();     // Catch: Throwable -> L7
            r5.put(r4, r6);     // Catch: Throwable -> L7
        L9:
            Lock r7 = (Lock) r6;     // Catch: Throwable -> L7
            monitor-exit(r3);
            return r7;
        L7:
            th = move-exception;
            throw th;
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        threadLocksMap = new HashMap();
    }

    public ProcessLock(@NotNull String r3, @Nullable File r4, boolean r5) {
        Intrinsics.h(r3, "name");
        this.processLock = r5;
        if (r4 == null) goto L5;
        File r6 = new File(r4, r3 + ".lck");
    L6:
        this.lockFile = r6;
        this.threadLock = Companion.access$getThreadLock(Companion, r3);
        return;
    L5:
        r6 = null;
        goto L6
    }

    public static final /* synthetic */ Map access$getThreadLocksMap$cp() {
        return threadLocksMap;
    }

    public static /* synthetic */ void lock$default(ProcessLock r3, boolean r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L5;
        r4 = r3.processLock;
    L5:
        r3.lock(r4);
    }

    public final void lock(boolean r3) {
        this.threadLock.lock();
        if (r3 == false) goto L18;
        File r4 = this.lockFile;     // Catch: IOException -> L9
        if (r4 == null) goto L14;
        File r5 = r4.getParentFile();     // Catch: IOException -> L9
        if (r5 == null) goto L11;
        r5.mkdirs();     // Catch: IOException -> L9
    L11:
        FileChannel r6 = new FileOutputStream(this.lockFile).getChannel();     // Catch: IOException -> L9
        r6.lock();     // Catch: IOException -> L9
        this.lockChannel = r6;     // Catch: IOException -> L9
        return;
    L14:
        throw new IOException("No lock directory was provided.");     // Catch: IOException -> L9
    L9:
        e = move-exception;
        this.lockChannel = null;
        Log.w(TAG, "Unable to grab file lock.", e);
        return;
    }

    public final void unlock() {
        FileChannel r3 = this.lockChannel;     // Catch: IOException -> L7
        if (r3 == null) goto L5;
        r3.close();     // Catch: IOException -> L7
    L5:
        this.threadLock.unlock();
    }
}
