package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class h implements b, Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Pattern f55001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f55002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f55003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Context f55004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected WindVaneWebView f55005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Handler f55006f;

    public h(Context r3) {
        this.f55003c = 1;
        this.f55004d = r3;
        this.f55006f = new Handler(Looper.getMainLooper(), this);
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.b
    public void a(WindVaneWebView r3) {
        this.f55005e = r3;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.b
    public boolean b(String r3) {
        if (i.f(r3) == false) goto L6;
        a(i.c(r3));
        d(r3);
        return true;
    L6:
        return false;
    }

    public a c(String r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        a r3 = com.mbridge.msdk.mbsignalcommon.mraid.c.a(this.f55005e, r5);
        if (r3 == null) goto L9;
        r3.f54975b = this.f55005e;
        return r3;
    L9:
        Matcher r6 = this.f55001a.matcher(r5);
        if (r6.matches() == false) goto L23;
        a r4 = new a();
        int r7 = r6.groupCount();
        if (r7 < 5) goto L15;
        r4.f54979f = r6.group(5);
    L15:
        if (r7 < 3) goto L23;
        r4.f54977d = r6.group(1);
        r4.f54980g = r6.group(2);
        String r8 = r6.group(3);
        r4.f54978e = r8;
        HashMap<String, String> r9 = com.mbridge.msdk.mbsignalcommon.base.e.f54876k;
        if (r9 != null) goto L19;
    L21:
        r4.f54975b = this.f55005e;
        return r4;
    L19:
        if (r9.containsKey(r8) == false) goto L21;
        r4.f54978e = com.mbridge.msdk.mbsignalcommon.base.e.f54876k.get(r4.f54978e);
    L23:
        return null;
    }

    public void d(String r3) {
        this.f55002b = r3;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message r6) {
        a r3 = (a) r6.obj;
        if (r3 != null) goto L21;
        return false;
    L21:
    L14:
        e = move-exception;
        e.printStackTrace();
    L20:
        return false;
    L6:
        if (r6.what != 1) goto L20;
        Object r7 = r3.f54976c;     // Catch: Exception -> L14
        com.mbridge.msdk.mbsignalcommon.mapping.b.C0283b r4 = r3.f54974a;     // Catch: Exception -> L14
        if (r4 == null) goto L18;
        if (r7 == null) goto L18;
        if (TextUtils.isEmpty(r3.f54979f) == false) goto L16;
        String r5 = "{}";
    L17:
        r4.a(r7, new Object[]{r3, r5});     // Catch: Exception -> L14
        goto L18
    L16:
        r5 = r3.f54979f;     // Catch: Exception -> L14
    L18:
        return true;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.b
    public void a(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L10;
        a r4 = c(r3);
        if (r4 != null) goto L8;
        return;
    L8:
        a(r4);
        return;
    }

    protected void a(a r6) {
        WindVaneWebView r3 = r6.f54975b;
        if (r3 != null) goto L5;
        Object r4 = null;
    L6:
        if (r4 == null) goto L23;
        com.mbridge.msdk.mbsignalcommon.mapping.b.C0283b r5 = com.mbridge.msdk.mbsignalcommon.mapping.b.a(this.f55004d.getClassLoader(), r4.getClass().getName()).a(r6.f54978e, new Class[]{Object.class, String.class});     // Catch: Exception -> L12 com.mbridge.msdk.mbsignalcommon.mapping.a -> L14
        r5.a();     // Catch: Exception -> L12 com.mbridge.msdk.mbsignalcommon.mapping.a -> L14
        if ((r4 instanceof g) == false) goto L21;
        r6.f54974a = r5;     // Catch: Exception -> L12 com.mbridge.msdk.mbsignalcommon.mapping.a -> L14
        r6.f54976c = r4;     // Catch: Exception -> L12 com.mbridge.msdk.mbsignalcommon.mapping.a -> L14
        a(1, r6);     // Catch: Exception -> L12 com.mbridge.msdk.mbsignalcommon.mapping.a -> L14
        return;
    L21:
        return;
    L14:
        e = move-exception;
        e.printStackTrace();
        return;
    L12:
        e = move-exception;
        e.printStackTrace();
        return;
    L23:
        return;
    L5:
        r4 = r3.getJsObject(r6.f54977d);
        goto L6
    }

    protected void a(int r3, a r4) {
        Message r5 = Message.obtain();
        r5.what = r3;
        r5.obj = r4;
        this.f55006f.sendMessage(r5);
    }

    public void a(Pattern r3) {
        this.f55001a = r3;
    }
}
