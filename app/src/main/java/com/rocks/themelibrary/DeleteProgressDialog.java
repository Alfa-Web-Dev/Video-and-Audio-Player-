package com.rocks.themelibrary;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.Window;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\"\u0010\u001f\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010#\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR$\u0010*\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010-\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b+\u0010\u001c\"\u0004\b,\u0010\u001e¨\u0006."}, d2 = {"Lcom/rocks/themelibrary/DeleteProgressDialog;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "title", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)V", "c", "()V", "", "pos", "size", CmcdData.STREAMING_FORMAT_HLS, "(II)V", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroid/app/ProgressDialog;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/app/ProgressDialog;", "progress", "I", "f", "()I", "setProgressStatus", "(I)V", "progressStatus", "d", "e", "setProgressMax", "progressMax", "Ljava/lang/Thread;", "Ljava/lang/Thread;", "getThread", "()Ljava/lang/Thread;", "setThread", "(Ljava/lang/Thread;)V", "thread", "g", "setTotalProgressTime", "totalProgressTime", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeleteProgressDialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f74387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ProgressDialog f74388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f74389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f74390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Thread f74391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f74392f;

    public DeleteProgressDialog(Context r3) {
        this.f74387a = r3;
        this.f74389c = 1;
        this.f74390d = 100;
        this.f74392f = 100;
    }

    public static /* synthetic */ void a(DeleteProgressDialog r3) {
        d(r3);
    }

    public static final /* synthetic */ ProgressDialog b(DeleteProgressDialog r3) {
        return r3.f74388b;
    }

    private static final void d(DeleteProgressDialog r3) {
        ProgressDialog r4 = r3.f74388b;     // Catch: Exception -> L11
        if (r4 == null) goto L15;
        if (r4 != null) goto L6;
        return;
    L6:
        if (r4.isShowing() != true) goto L17;
        ProgressDialog r5 = r3.f74388b;     // Catch: Exception -> L11
        if (r5 == null) goto L18;
        r5.dismiss();     // Catch: Exception -> L11
        return;
    L18:
        return;
    L17:
        return;
    L15:
        return;
    L11:
        r3.f74388b = null;
    }

    public final void c() {
        new Handler(Looper.getMainLooper()).postDelayed(new o0(this), 100);
    }

    public final int e() {
        return this.f74390d;
    }

    public final int f() {
        return this.f74389c;
    }

    public final int g() {
        return this.f74392f;
    }

    public final void h(int r3, int r4) {
        this.f74389c = r3;
        this.f74392f = r4;
        this.f74390d = r4;
    }

    public final void i(String r3) {
        Intrinsics.h(r3, "title");
        ProgressDialog r4 = new ProgressDialog(this.f74387a);
        this.f74388b = r4;
        r4.setMessage(r3);
        ProgressDialog r5 = this.f74388b;
        if (r5 == null) goto L5;
        r5.setProgressStyle(1);
    L5:
        ProgressDialog r6 = this.f74388b;
        if (r6 == null) goto L10;
        Window r7 = r6.getWindow();
        if (r7 == null) goto L10;
        r7.setFlags(16, 16);
    L10:
        ProgressDialog r8 = this.f74388b;
        if (r8 == null) goto L13;
        r8.setProgress(0);
    L13:
        ProgressDialog r9 = this.f74388b;
        if (r9 == null) goto L16;
        r9.show();
    L16:
        Thread r10 = new DeleteProgressDialog$startDeleting$1(this);
        this.f74391e = r10;
        r10.start();
    }
}
