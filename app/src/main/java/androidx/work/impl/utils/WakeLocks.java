package androidx.work.impl.utils;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.Logger;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u001c\u0010\u0004\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {AbstractID3v1Tag.TAG, "", "checkWakeLocks", "", "newWakeLock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "context", "Landroid/content/Context;", ViewHierarchyConstants.TAG_KEY, "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName
@SourceDebugExtension
public final class WakeLocks {

    @NotNull
    private static final String TAG = null;

    static {
        String r3 = Logger.tagWithPrefix("WakeLocks");
        Intrinsics.g(r3, "tagWithPrefix(\"WakeLocks\")");
        TAG = r3;
    }

    public static final void checkWakeLocks() {
        LinkedHashMap r3 = new LinkedHashMap();
        WakeLocksHolder r4 = WakeLocksHolder.INSTANCE;
        monitor-enter(r4);
        r3.putAll(r4.getWakeLocks());     // Catch: Throwable -> L15
        Unit r5 = Unit.f86163a;     // Catch: Throwable -> L15
        monitor-exit(r4);
        Iterator r6 = r3.entrySet().iterator();
    L8:
        if (r6.hasNext() == false) goto L14;
        Map.Entry r7 = (Map.Entry) r6.next();
        PowerManager.WakeLock r8 = (PowerManager.WakeLock) r7.getKey();
        String r9 = (String) r7.getValue();
        if (r8 == null) goto L8;
        if (r8.isHeld() != true) goto L8;
        Logger.get().warning(TAG, "WakeLock held for " + r9);
        goto L8
    L14:
        return;
    L15:
        th = move-exception;
        throw th;
    }

    @NotNull
    public static final PowerManager.WakeLock newWakeLock(@NotNull Context r3, @NotNull String r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, ViewHierarchyConstants.TAG_KEY);
        Object r5 = r3.getApplicationContext().getSystemService("power");
        Intrinsics.f(r5, "null cannot be cast to non-null type android.os.PowerManager");
        String r6 = "WorkManager: " + r4;
        PowerManager.WakeLock r7 = ((PowerManager) r5).newWakeLock(1, r6);
        WakeLocksHolder r8 = WakeLocksHolder.INSTANCE;
        monitor-enter(r8);
        String r9 = r8.getWakeLocks().put(r7, r6);     // Catch: Throwable -> L8
        monitor-exit(r8);
        Intrinsics.g(r7, "wakeLock");
        return r7;
    L8:
        th = move-exception;
        throw th;
    }
}
