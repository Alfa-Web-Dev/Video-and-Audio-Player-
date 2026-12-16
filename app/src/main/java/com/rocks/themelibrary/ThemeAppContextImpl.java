package com.rocks.themelibrary;

import android.content.Context;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/rocks/themelibrary/ThemeAppContextImpl;", "", "a", "Companion", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThemeAppContextImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f75108a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f75109b;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/rocks/themelibrary/ThemeAppContextImpl$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;)V", "mContext", "Landroid/content/Context;", "a", "()Landroid/content/Context;", "c", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final Context a() {
            return ThemeAppContextImpl.a();
        }

        public final void b(Context r3) {
            Intrinsics.h(r3, "context");
            c(r3);
        }

        public final void c(Context r3) {
            ThemeAppContextImpl.b(r3);
        }

        private Companion() {
        }
    }

    static {
        f75108a = new Companion(null);
    }

    public static final /* synthetic */ Context a() {
        return f75109b;
    }

    public static final /* synthetic */ void b(Context r3) {
        f75109b = r3;
    }
}
