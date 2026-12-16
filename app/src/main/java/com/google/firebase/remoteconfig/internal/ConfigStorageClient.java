package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import androidx.annotation.AnyThread;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@AnyThread
public class ConfigStorageClient {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f44614c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f44615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f44616b;

    static {
        f44614c = new HashMap();
    }

    private ConfigStorageClient(Context r3, String r4) {
        this.f44615a = r3;
        this.f44616b = r4;
    }

    public static synchronized ConfigStorageClient c(Context r3, String r4) {
        monitor-enter(ConfigStorageClient.class);
        Map r5 = f44614c;     // Catch: Throwable -> L7
        if (r5.containsKey(r4) == true) goto L9;
        r5.put(r4, new ConfigStorageClient(r3, r4));     // Catch: Throwable -> L7
    L9:
        ConfigStorageClient r6 = (ConfigStorageClient) r5.get(r4);     // Catch: Throwable -> L7
        monitor-exit(ConfigStorageClient.class);
        return r6;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized Void a() {
        monitor-enter(this);
        this.f44615a.deleteFile(this.f44616b);     // Catch: Throwable -> L7
        monitor-exit(this);
        return null;
    L7:
        th = move-exception;
        throw th;
    }

    String b() {
        return this.f44616b;
    }

    public synchronized ConfigContainer d() {
        monitor-enter(this);
        FileInputStream r3 = this.f44615a.openFileInput(this.f44616b);     // Catch: Throwable -> L13 Throwable -> L15
    L28:
        int r4 = r3.available();     // Catch: Throwable -> L11 Throwable -> L25
        byte[] r5 = new byte[r4];     // Catch: Throwable -> L11 Throwable -> L25
        r3.read(r5, 0, r4);     // Catch: Throwable -> L11 Throwable -> L25
        ConfigContainer r6 = ConfigContainer.b(new JSONObject(new String(r5, "UTF-8")));     // Catch: Throwable -> L11 Throwable -> L25
        r3.close();     // Catch: Throwable -> L9
        monitor-exit(this);
        return r6;
    L11:
        Throwable th = th;
    L16:
        if (r3 == null) goto L18;
        r3.close();     // Catch: Throwable -> L9
    L18:
        throw th;     // Catch: Throwable -> L9
    L19:
        if (r3 == null) goto L23;
        r3.close();     // Catch: Throwable -> L9
    L23:
        monitor-exit(this);
        return null;
    L9:
        th = move-exception;
        throw th;
    L15:
        r3 = null;
    L13:
        th = move-exception;
        r3 = null;
        th = th;
        goto L16
    }

    public synchronized Void e(ConfigContainer r4) {
        monitor-enter(this);
        FileOutputStream r3 = this.f44615a.openFileOutput(this.f44616b, 0);     // Catch: Throwable -> L9
        r3.write(r4.toString().getBytes("UTF-8"));     // Catch: Throwable -> L11
        r3.close();     // Catch: Throwable -> L9
        monitor-exit(this);
        return null;
    L11:
        th = move-exception;
        r3.close();     // Catch: Throwable -> L9
        throw th;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }
}
