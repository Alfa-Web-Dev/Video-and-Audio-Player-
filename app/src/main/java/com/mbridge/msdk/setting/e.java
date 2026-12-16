package com.mbridge.msdk.setting;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap<String, f> f55748b;

    static /* synthetic */ class a {
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final e f55749a = null;

        static {
            f55749a = new e(null);
        }

        static /* synthetic */ e a() {
            return f55749a;
        }
    }

    /* synthetic */ e(a r3) {
        this();
    }

    public static e a() {
        return b.a();
    }

    public void b(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L18;
        return;
    L18:
        JSONObject r3 = new JSONObject(r5);     // Catch: Exception -> L8
        if (this.f55748b != null) goto L10;
        this.f55748b = new HashMap();     // Catch: Exception -> L8
    L10:
        Iterator<String> r6 = r3.keys();     // Catch: Exception -> L8
    L11:
        if (r6.hasNext() == false) goto L21;
        String r4 = r6.next();     // Catch: Exception -> L8
        String r7 = r3.getString(r4);     // Catch: Exception -> L8
        f r8 = new f();     // Catch: Exception -> L8
        r8.a(r4);     // Catch: Exception -> L8
        r8.b(r7);     // Catch: Exception -> L8
        this.f55748b.put(r4, r8);     // Catch: Exception -> L8
        goto L11
    L21:
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
    }

    private e() {
        this.f55747a = 6;
        this.f55748b = new HashMap();
    }

    public int a(String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L21;
        HashMap<String, f> r3 = this.f55748b;
        if (r3 == null) goto L21;
        if (r3.containsKey(r4) == false) goto L21;
        f r5 = this.f55748b.get(r4);
        if (r5 != null) goto L13;
        return 0;
    L13:
        if (r5.b() == false) goto L16;
        int r6 = 1;
    L19:
        r5.a(false);
        return r6;
    L16:
        if (r5.a() < this.f55747a) goto L18;
        r6 = 2;
        goto L19
    L18:
        r6 = 0;
    L21:
        return 0;
    }
}
