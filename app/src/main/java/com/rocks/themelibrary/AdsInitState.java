package com.rocks.themelibrary;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\u0003R\"\u0010\u0010\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/rocks/themelibrary/AdsInitState;", "", "<init>", "()V", "Lkotlin/Function0;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "a", "(Lkotlin/jvm/functions/Function0;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "Z", "getInitialized", "()Z", "setInitialized", "(Z)V", "initialized", "", "c", "Ljava/util/List;", "listeners", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class AdsInitState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AdsInitState f74144a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f74145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List f74146c = null;

    static {
        f74144a = new AdsInitState();
        f74146c = new ArrayList();
    }

    private AdsInitState() {
    }

    public final synchronized void a(Function0 r3) {
        monitor-enter(this);
        Intrinsics.h(r3, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);     // Catch: Throwable -> L8
        if (f74145b == false) goto L10;
        r3.invoke();     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L10:
        f74146c.add(r3);     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final synchronized void b() {
        monitor-enter(this);
        f74145b = true;     // Catch: Throwable -> L10
        Iterator r3 = f74146c.iterator();     // Catch: Throwable -> L10
    L6:
        if (r3.hasNext() == false) goto L12;
        ((Function0) r3.next()).invoke();     // Catch: Exception -> L17 Throwable -> L10
        goto L6
    L12:
        f74146c.clear();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
