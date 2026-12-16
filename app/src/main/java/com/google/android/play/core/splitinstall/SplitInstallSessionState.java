package com.google.android.play.core.splitinstall;

import android.app.PendingIntent;
import android.os.Bundle;
import com.facebook.internal.NativeProtocol;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class SplitInstallSessionState {
    public SplitInstallSessionState() {
    }

    public static SplitInstallSessionState b(int r13, int r14, int r15, long r16, long r18, List r20, List r21) {
        if (r14 == 8) goto L7;
        return new zza(r13, r14, r15, r16, r18, r20, r21, null, null);
    L7:
        throw new IllegalArgumentException("REQUIRES_USER_CONFIRMATION state not supported.");
    }

    public static SplitInstallSessionState n(Bundle r12) {
        return new zza(r12.getInt("session_id"), r12.getInt("status"), r12.getInt(NativeProtocol.BRIDGE_ARG_ERROR_CODE), r12.getLong("bytes_downloaded"), r12.getLong("total_bytes_to_download"), r12.getStringArrayList("module_names"), r12.getStringArrayList("languages"), (PendingIntent) r12.getParcelable("user_confirmation_intent"), r12.getParcelableArrayList("split_file_intents"));
    }

    public abstract long a();

    public abstract int c();

    public boolean d() {
        int r3 = i();
        if (r3 != 0) goto L5;
        return true;
    L5:
        if (r3 != 5) goto L7;
        return true;
    L7:
        if (r3 != 6) goto L9;
        return true;
    L9:
        if (r3 == 7) goto L17;
        return false;
    L17:
        return true;
    }

    public List e() {
        if (k() == null) goto L7;
        return new ArrayList(k());
    L7:
        return new ArrayList();
    }

    public List f() {
        if (l() == null) goto L7;
        return new ArrayList(l());
    L7:
        return new ArrayList();
    }

    public abstract PendingIntent g();

    public abstract int h();

    public abstract int i();

    public abstract long j();

    abstract List k();

    abstract List l();

    abstract List m();
}
