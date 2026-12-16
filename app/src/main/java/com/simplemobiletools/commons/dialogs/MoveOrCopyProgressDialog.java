package com.simplemobiletools.commons.dialogs;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.Window;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rocks.themelibrary.R;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\u000f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\"\u0010 \u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010#\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR$\u0010*\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010-\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010\u001b\u001a\u0004\b+\u0010\u001d\"\u0004\b,\u0010\u001f¨\u0006."}, d2 = {"Lcom/simplemobiletools/commons/dialogs/MoveOrCopyProgressDialog;", "", "Landroid/content/Context;", "context", "", "isCopyOperation", "<init>", "(Landroid/content/Context;Z)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()V", "c", "", "pos", "size", CmcdData.STREAMING_FORMAT_HLS, "(II)V", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "Landroid/app/ProgressDialog;", "Landroid/app/ProgressDialog;", "progress", "d", "I", "f", "()I", "setProgressStatus", "(I)V", "progressStatus", "e", "setProgressMax", "progressMax", "Ljava/lang/Thread;", "Ljava/lang/Thread;", "getThread", "()Ljava/lang/Thread;", "setThread", "(Ljava/lang/Thread;)V", "thread", "g", "setTotalProgressTime", "totalProgressTime", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MoveOrCopyProgressDialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f78691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f78692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ProgressDialog f78693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f78694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f78695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Thread f78696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f78697g;

    public MoveOrCopyProgressDialog(Context r3, boolean r4) {
        this.f78691a = r3;
        this.f78692b = r4;
        this.f78694d = 1;
        this.f78695e = 100;
        this.f78697g = 100;
    }

    public static /* synthetic */ void a(MoveOrCopyProgressDialog r3) {
        d(r3);
    }

    public static final /* synthetic */ ProgressDialog b(MoveOrCopyProgressDialog r3) {
        return r3.f78693c;
    }

    private static final void d(MoveOrCopyProgressDialog r3) {
        ProgressDialog r4 = r3.f78693c;     // Catch: Exception -> L11
        if (r4 == null) goto L15;
        if (r4 != null) goto L6;
        return;
    L6:
        if (r4.isShowing() != true) goto L17;
        ProgressDialog r5 = r3.f78693c;     // Catch: Exception -> L11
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
        r3.f78693c = null;
    }

    public final void c() {
        new Handler(Looper.getMainLooper()).postDelayed(new s(this), 100);
    }

    public final int e() {
        return this.f78695e;
    }

    public final int f() {
        return this.f78694d;
    }

    public final int g() {
        return this.f78697g;
    }

    public final void h(int r3, int r4) {
        this.f78694d = r3;
        this.f78697g = r4;
        this.f78695e = r4;
    }

    public final void i() {
        ProgressDialog r3 = new ProgressDialog(this.f78691a);
        this.f78693c = r3;
        String r4 = null;
        if (this.f78692b == false) goto L8;
        Context r5 = this.f78691a;
        if (r5 == null) goto L7;
        r4 = r5.getString(R.string.copying);
    L7:
        r3.setMessage(r4);
    L12:
        ProgressDialog r6 = this.f78693c;
        if (r6 == null) goto L17;
        Window r7 = r6.getWindow();
        if (r7 == null) goto L17;
        r7.setFlags(16, 16);
    L17:
        ProgressDialog r8 = this.f78693c;
        if (r8 == null) goto L20;
        r8.setProgressStyle(1);
    L20:
        ProgressDialog r9 = this.f78693c;
        if (r9 == null) goto L23;
        r9.setProgress(0);
    L23:
        ProgressDialog r10 = this.f78693c;
        if (r10 == null) goto L26;
        r10.show();
    L26:
        Thread r11 = new MoveOrCopyProgressDialog$startMoveOrCopy$1(this);
        this.f78696f = r11;
        r11.start();
        return;
    L8:
        Context r12 = this.f78691a;
        if (r12 == null) goto L11;
        r4 = r12.getString(R.string.moving);
    L11:
        r3.setMessage(r4);
        goto L12
    }
}
