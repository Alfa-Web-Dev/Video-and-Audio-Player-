package com.apm.insight.b;

import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.lang.reflect.Field;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static MessageQueue f23922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Field f23923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Field f23924c;

    static {
    }

    public static MessageQueue a() {
        if (f23922a != null) goto L11;
        if (Looper.getMainLooper() == null) goto L11;
        Looper r3 = Looper.getMainLooper();
        if (r3 != Looper.myLooper()) goto L9;
        f23922a = Looper.myQueue();
        goto L11
    L9:
        f23922a = r3.getQueue();
    L11:
        return f23922a;
    }

    public static Message a(MessageQueue r3) {
        Field r4 = f23923b;
        if (r4 != null) goto L12;
        Field r5 = Class.forName("android.os.MessageQueue").getDeclaredField("mMessages");     // Catch: Exception -> L6
        f23923b = r5;     // Catch: Exception -> L6
        r5.setAccessible(true);     // Catch: Exception -> L6
        return (Message) f23923b.get(r3);
    L6:
        return null;
    L12:
        return (Message) r4.get(r3);
    L9:
        return null;
    }

    private static Message a(Message r3) {
        Field r4 = f23924c;
        if (r4 != null) goto L12;
        Field r5 = Class.forName("android.os.Message").getDeclaredField("next");     // Catch: Exception -> L6
        f23924c = r5;     // Catch: Exception -> L6
        r5.setAccessible(true);     // Catch: Exception -> L6
        return (Message) f23924c.get(r3);
    L6:
        return null;
    L12:
        return (Message) r4.get(r3);
    L9:
        return null;
    }

    private static JSONObject a(Message r4, long r5) {
        JSONObject r3 = new JSONObject();
        if (r4 != null) goto L20;
    L17:
        return r3;
    L20:
        r3.put("when", r4.getWhen() - r5);     // Catch: JSONException -> L8
        if (r4.getCallback() == null) goto L10;
        r3.put("callback", String.valueOf(r4.getCallback()));     // Catch: JSONException -> L8
    L10:
        r3.put("what", r4.what);     // Catch: JSONException -> L8
        if (r4.getTarget() == null) goto L13;
        r3.put(TypedValues.AttributesType.S_TARGET, String.valueOf(r4.getTarget()));     // Catch: JSONException -> L8
    L14:
        r3.put("arg1", r4.arg1);     // Catch: JSONException -> L8
        r3.put("arg2", r4.arg2);     // Catch: JSONException -> L8
        Object r6 = r4.obj;     // Catch: JSONException -> L8
        if (r6 == null) goto L17;
        r3.put("obj", r6);     // Catch: JSONException -> L8
        goto L17
    L13:
        r3.put("barrier", r4.arg1);     // Catch: JSONException -> L8
    L8:
        e = move-exception;
        e.printStackTrace();
        return r3;
    }

    public static JSONArray a(long r7) {
        MessageQueue r3 = a();
        JSONArray r4 = new JSONArray();
        if (r3 != null) goto L28;
    L20:
        return r4;
    L28:
        monitor-enter(r3);     // Catch: Throwable -> L23
        Message r5 = a(r3);     // Catch: Throwable -> L10
        if (r5 != null) goto L12;
        monitor-exit(r3);     // Catch: Throwable -> L10
        return r4;
    L12:
        int r6 = 0;
        int r8 = 0;
    L13:
        if (r5 == null) goto L19;
        if (r6 >= 100) goto L19;
        r6 = r6 + 1;     // Catch: Throwable -> L10
        r8 = r8 + 1;     // Catch: Throwable -> L10
        JSONObject r9 = a(r5, r7);     // Catch: Throwable -> L10
        r9.put("id", r8);     // Catch: Throwable -> L10 JSONException -> L26
    L18:
        r4.put(r9);     // Catch: Throwable -> L10
        r5 = a(r5);     // Catch: Throwable -> L10
    L19:
        monitor-exit(r3);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        com.apm.insight.c.a();
        com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
        return r4;
    }
}
