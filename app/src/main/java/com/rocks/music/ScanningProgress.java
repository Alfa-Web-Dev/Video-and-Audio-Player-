package com.rocks.music;

import android.app.Activity;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/rocks/music/ScanningProgress;", "Landroid/app/Activity;", "<init>", "()V", "Landroid/os/Bundle;", "icicle", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Landroid/os/Handler;", "a", "Landroid/os/Handler;", "mHandler", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScanningProgress extends Activity {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f61872b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f61873a;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/rocks/music/ScanningProgress$Companion;", "", "<init>", "()V", "CHECK", "", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f61872b = new Companion(null);
    }

    public ScanningProgress() {
        this.f61873a = new ScanningProgress$mHandler$1(this);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle r4) {
        requestWindowFeature(1);
        super.onCreate(r4);
        setVolumeControlStream(3);
        if (Environment.isExternalStorageRemovable() == false) goto L5;
        setContentView(R.layout.scanning);
    L6:
        getWindow().setLayout(-2, -2);
        setResult(0);
        Message r5 = this.f61873a.obtainMessage(0);
        Intrinsics.g(r5, "obtainMessage(...)");
        this.f61873a.sendMessageDelayed(r5, 1000);
        return;
    L5:
        setContentView(R.layout.scanning_nosdcard);
        goto L6
    }

    @Override // android.app.Activity
    public void onDestroy() {
        this.f61873a.removeMessages(0);
        super.onDestroy();
    }
}
