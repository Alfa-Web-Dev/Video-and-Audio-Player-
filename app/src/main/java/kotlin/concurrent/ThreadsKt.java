package kotlin.concurrent;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aQ\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", "start", "isDaemon", "Ljava/lang/ClassLoader;", "contextClassLoader", "", "name", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "Lkotlin/Function0;", "", "block", "Ljava/lang/Thread;", "a", "(ZZLjava/lang/ClassLoader;Ljava/lang/String;ILkotlin/jvm/functions/Function0;)Ljava/lang/Thread;", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName
@SourceDebugExtension
public final class ThreadsKt {
    public static final Thread a(boolean r3, boolean r4, ClassLoader r5, String r6, int r7, final Function0 r8) {
        Intrinsics.h(r8, "block");
        Thread r9 = new ThreadsKt$thread$thread$1(r8);
        if (r4 == false) goto L5;
        r9.setDaemon(true);
    L5:
        if (r7 <= 0) goto L7;
        r9.setPriority(r7);
    L7:
        if (r6 == null) goto L9;
        r9.setName(r6);
    L9:
        if (r5 == null) goto L11;
        r9.setContextClassLoader(r5);
    L11:
        if (r3 == false) goto L13;
        r9.start();
    L13:
        return r9;
    }

    public static /* synthetic */ Thread b(boolean r3, boolean r4, ClassLoader r5, String r6, int r7, Function0 r8, int r9, Object r10) {
        if ((r9 & 1) == 0) goto L6;
        r3 = true;
    L6:
        if ((r9 & 2) == 0) goto L9;
        r4 = false;
    L9:
        if ((r9 & 4) == 0) goto L12;
        r5 = null;
    L12:
        if ((r9 & 8) == 0) goto L15;
        r6 = null;
    L15:
        if ((r9 & 16) == 0) goto L17;
        r7 = -1;
    L17:
        int r11 = r7;
        String r12 = r6;
        ClassLoader r13 = r5;
        return a(r3, r4, r13, r12, r11, r8);
    }
}
