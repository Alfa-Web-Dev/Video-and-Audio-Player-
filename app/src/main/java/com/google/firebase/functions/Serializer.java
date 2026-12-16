package com.google.firebase.functions;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00052\u00020\u0001:\u0001\u0006J\u0017\u0010\u0003\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/functions/Serializer;", "", "obj", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)Ljava/lang/Object;", "a", "Companion", "com.google.firebase-firebase-functions"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension
public final class Serializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f43948a = null;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/firebase/functions/Serializer$Companion;", "", "<init>", "()V", "com.google.firebase-firebase-functions"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f43948a = new Companion(null);
    }

    public final Object a(Object r5) {
        if (r5 != null) goto L6;
        return null;
    L6:
        if ((r5 instanceof Number) == false) goto L9;
        return r5;
    L9:
        if ((r5 instanceof String) == false) goto L12;
        return r5;
    L12:
        if ((r5 instanceof Boolean) == false) goto L15;
        return r5;
    L15:
        if ((r5 instanceof JSONObject) == false) goto L38;
        JSONObject r6 = (JSONObject) r5;
        if (r6.has("@type") == false) goto L32;
        String r3 = r6.optString("@type");
        String r4 = r6.optString("value");
        if (Intrinsics.c(r3, "type.googleapis.com/google.protobuf.Int64Value") == false) goto L26;
        Intrinsics.e(r4);     // Catch: NumberFormatException -> L23
        return Long.valueOf(Long.parseLong(r4));
    L24:
        throw new IllegalArgumentException("Invalid Long format:" + r4);
    L26:
        if (Intrinsics.c(r3, "type.googleapis.com/google.protobuf.UInt64Value") == false) goto L32;
        Intrinsics.e(r4);     // Catch: NumberFormatException -> L30
        return Long.valueOf(Long.parseLong(r4));
    L31:
        throw new IllegalArgumentException("Invalid Long format:" + r4);
    L32:
        HashMap r7 = new HashMap();
        Iterator<String> r8 = r6.keys();
    L34:
        if (r8.hasNext() == false) goto L36;
        String r9 = r8.next();
        r7.put(r9, a(r6.opt(r9)));
        goto L34
    L36:
        return r7;
    L38:
        if ((r5 instanceof JSONArray) == false) goto L44;
        ArrayList r10 = new ArrayList();
        JSONArray r11 = (JSONArray) r5;
        int r12 = r11.length();
        int r13 = 0;
    L40:
        if (r13 >= r12) goto L42;
        r10.add(a(r11.opt(r13)));
        r13 = r13 + 1;
        goto L40
    L42:
        return r10;
    L44:
        if (r5 != JSONObject.NULL) goto L47;
        return null;
    L47:
        throw new IllegalArgumentException("Object cannot be decoded from JSON: " + r5);
    }

    public final Object b(Object r5) {
        if (r5 != null) goto L4;
    L74:
        Object r6 = JSONObject.NULL;
        Intrinsics.g(r6, "NULL");
        return r6;
    L4:
        if (r5 == JSONObject.NULL) goto L74;
        if ((r5 instanceof Long) == false) goto L15;
        JSONObject r3 = new JSONObject();
        r3.put("@type", "type.googleapis.com/google.protobuf.Int64Value");     // Catch: JSONException -> L11
        r3.put("value", String.valueOf(((Number) r5).longValue()));     // Catch: JSONException -> L11
        return r3;
    L11:
        e = move-exception;
        throw new RuntimeException("Error encoding Long.", e);
    L15:
        if ((r5 instanceof Number) == false) goto L18;
        return r5;
    L18:
        if ((r5 instanceof String) == false) goto L21;
        return r5;
    L21:
        if ((r5 instanceof Boolean) == false) goto L23;
        return r5;
    L23:
        boolean r4 = r5 instanceof JSONObject;
        if (r4 == false) goto L26;
        return r5;
    L26:
        boolean r7 = r5 instanceof JSONArray;
        if (r7 == false) goto L30;
        return r5;
    L30:
        if ((r5 instanceof Map) == false) goto L46;
        JSONObject r8 = new JSONObject();
        Map r9 = (Map) r5;
        Iterator r10 = r9.keySet().iterator();
    L33:
        if (r10.hasNext() == false) goto L44;
        Object r11 = r10.next();
        if ((r11 instanceof String) == false) goto L43;
        r8.put((String) r11, b(r9.get(r11)));     // Catch: JSONException -> L39
    L39:
        e = move-exception;
        throw new RuntimeException(e);
    L43:
        throw new IllegalArgumentException("Object keys must be strings.");
    L44:
        return r8;
    L46:
        if ((r5 instanceof List) == false) goto L52;
        JSONArray r12 = new JSONArray();
        Iterator r13 = ((List) r5).iterator();
    L49:
        if (r13.hasNext() == false) goto L51;
        r12.put(b(r13.next()));
        goto L49
    L51:
        return r12;
    L52:
        if (r4 == false) goto L67;
        JSONObject r14 = new JSONObject();
        JSONObject r15 = (JSONObject) r5;
        Iterator<String> r16 = r15.keys();
    L55:
        if (r16.hasNext() == false) goto L66;
        String r17 = r16.next();
        if (r17 == null) goto L65;
        r14.put(r17, b(r15.opt(r17)));     // Catch: JSONException -> L61
    L61:
        e = move-exception;
        throw new RuntimeException(e);
    L65:
        throw new IllegalArgumentException("Object keys cannot be null.");
    L66:
        return r14;
    L67:
        if (r7 == false) goto L73;
        JSONArray r18 = new JSONArray();
        JSONArray r19 = (JSONArray) r5;
        int r20 = r19.length();
        int r21 = 0;
    L69:
        if (r21 >= r20) goto L71;
        r18.put(b(r19.opt(r21)));
        r21 = r21 + 1;
        goto L69
    L71:
        return r18;
    L73:
        throw new IllegalArgumentException("Object cannot be encoded in JSON: " + r5);
    }
}
