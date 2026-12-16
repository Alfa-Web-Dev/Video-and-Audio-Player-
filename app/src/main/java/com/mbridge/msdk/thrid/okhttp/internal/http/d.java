package com.mbridge.msdk.thrid.okhttp.internal.http;

import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.apache.http.impl.cookie.DateUtils;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<DateFormat> f56444a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f56445b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final DateFormat[] f56446c = null;

    static class a extends ThreadLocal<DateFormat> {
        a() {
        }

        protected DateFormat a() {
            SimpleDateFormat r3 = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            r3.setLenient(false);
            r3.setTimeZone(com.mbridge.msdk.thrid.okhttp.internal.c.f56373p);
            return r3;
        }

        @Override // java.lang.ThreadLocal
        protected /* bridge */ /* synthetic */ DateFormat initialValue() {
            return a();
        }
    }

    static {
        f56444a = new a();
        f56445b = new String[]{"EEE, dd MMM yyyy HH:mm:ss zzz", DateUtils.PATTERN_RFC1036, "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z", "EEE MMM d yyyy HH:mm:ss z"};
        f56446c = new DateFormat[15];
    }

    public static Date a(String r10) {
        if (r10.length() != 0) goto L5;
        return null;
    L5:
        ParsePosition r3 = new ParsePosition(0);
        Date r4 = f56444a.get().parse(r10, r3);
        if (r3.getIndex() != r10.length()) goto L8;
        return r4;
    L8:
        String[] r5 = f56445b;
        monitor-enter(r5);
        int r6 = r5.length;     // Catch: Throwable -> L15
        int r7 = 0;
    L11:
        if (r7 >= r6) goto L22;
        DateFormat[] r8 = f56446c;     // Catch: Throwable -> L15
        DateFormat r9 = r8[r7];     // Catch: Throwable -> L15
        if (r9 != null) goto L17;
        r9 = new SimpleDateFormat(f56445b[r7], Locale.US);     // Catch: Throwable -> L15
        r9.setTimeZone(com.mbridge.msdk.thrid.okhttp.internal.c.f56373p);     // Catch: Throwable -> L15
        r8[r7] = r9;     // Catch: Throwable -> L15
    L17:
        r3.setIndex(0);     // Catch: Throwable -> L15
        Date r11 = r9.parse(r10, r3);     // Catch: Throwable -> L15
        if (r3.getIndex() != 0) goto L19;
        r7 = r7 + 1;     // Catch: Throwable -> L15
        goto L11
    L19:
        monitor-exit(r5);     // Catch: Throwable -> L15
        return r11;
    L22:
        monitor-exit(r5);     // Catch: Throwable -> L15
        return null;
    L15:
        th = move-exception;
        throw th;
    }

    public static String a(Date r3) {
        return f56444a.get().format(r3);
    }
}
