package com.google.api.client.googleapis.auth.clientlogin;

import com.google.api.client.util.Beta;
import com.google.api.client.util.ClassInfo;
import com.google.api.client.util.FieldInfo;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.ObjectParser;
import com.google.api.client.util.Types;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@Beta
final class AuthKeyValueParser implements ObjectParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AuthKeyValueParser f35028a = null;

    static {
        f35028a = new AuthKeyValueParser();
    }

    private AuthKeyValueParser() {
    }

    @Override // com.google.api.client.util.ObjectParser
    public Object a(InputStream r3, Charset r4, Class r5) {
        return b(new InputStreamReader(r3, r4), r5);
    }

    public Object b(Reader r8, Class r9) {
        ClassInfo r3 = ClassInfo.f(r9);     // Catch: Throwable -> L15
        Object r4 = Types.m(r9);     // Catch: Throwable -> L15
        BufferedReader r5 = new BufferedReader(r8);     // Catch: Throwable -> L15
    L3:
        String r6 = r5.readLine();     // Catch: Throwable -> L15
        if (r6 == null) goto L5;
        int r7 = r6.indexOf(61);     // Catch: Throwable -> L15
        String r10 = r6.substring(0, r7);     // Catch: Throwable -> L15
        String r11 = r6.substring(r7 + 1);     // Catch: Throwable -> L15
        Field r12 = r3.a(r10);     // Catch: Throwable -> L15
        if (r12 != null) goto L10;
        if (GenericData.class.isAssignableFrom(r9) == true) goto L21;
        if (Map.class.isAssignableFrom(r9) == false) goto L3;
        ((Map) r4).put(r10, r11);     // Catch: Throwable -> L15
        goto L3
    L21:
        ((GenericData) r4).set(r10, r11);     // Catch: Throwable -> L15
        goto L3
    L10:
        Class<?> r13 = r12.getType();     // Catch: Throwable -> L15
        if (r13 == Boolean.TYPE) goto L17;
        Object r14 = r11;
        if (r13 == Boolean.class) goto L17;
    L18:
        FieldInfo.l(r12, r4, r14);     // Catch: Throwable -> L15
    L17:
        r14 = Boolean.valueOf(r11);     // Catch: Throwable -> L15
        goto L18
    L5:
        r8.close();
        return r4;
    L15:
        th = move-exception;
        r8.close();
        throw th;
    }
}
