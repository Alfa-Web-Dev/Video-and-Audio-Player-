package com.github.kittinunf.fuel.core;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u0000 \u001c2\u00060\u0001j\u0002`\u0002:\u0001\u001dB\u001b\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJC\u0010\u000e\u001a\u000e\u0012\u0006\b\u0001\u0012\u00020\n0\tj\u0002`\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0006\b\u0001\u0012\u00020\n0\tj\u0002`\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0006\b\u0001\u0012\u00020\n0\tj\u0002`\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001b\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/github/kittinunf/fuel/core/FuelError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "exception", "Lcom/github/kittinunf/fuel/core/Response;", "response", "<init>", "(Ljava/lang/Throwable;Lcom/github/kittinunf/fuel/core/Response;)V", "", "Ljava/lang/StackTraceElement;", "Lcom/github/kittinunf/fuel/core/StackTrace;", "wrapped", "cause", "a", "([Ljava/lang/StackTraceElement;[Ljava/lang/StackTraceElement;)[Ljava/lang/StackTraceElement;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "Lcom/github/kittinunf/fuel/core/Response;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/github/kittinunf/fuel/core/Response;", "g", "()Ljava/lang/Throwable;", "", "d", "()Z", "causedByInterruption", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "fuel"}, k = 1, mv = {1, 4, 0})
public class FuelError extends Exception {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f32226b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Response f32227a;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/github/kittinunf/fuel/core/FuelError$Companion;", "", "<init>", "()V", "", "it", "Lcom/github/kittinunf/fuel/core/Response;", "response", "Lcom/github/kittinunf/fuel/core/FuelError;", "a", "(Ljava/lang/Throwable;Lcom/github/kittinunf/fuel/core/Response;)Lcom/github/kittinunf/fuel/core/FuelError;", "fuel"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ FuelError b(Companion r3, Throwable r4, Response r5, int r6, Object r7) {
            if ((r6 & 2) == 0) goto L6;
            r5 = Response.Companion.b(Response.f32304g, null, 1, null);
        L6:
            return r3.a(r4, r5);
        }

        public final FuelError a(Throwable r3, Response r4) {
            Intrinsics.h(r3, "it");
            Intrinsics.h(r4, "response");
            if ((r3 instanceof BubbleFuelError) == false) goto L7;
            return new BubbleFuelError(((BubbleFuelError) r3).i());
        L7:
            if ((r3 instanceof FuelError) == false) goto L11;
            return new BubbleFuelError((FuelError) r3);
        L11:
            return new FuelError(r3, r4);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }
    }

    static {
        f32226b = new Companion(null);
    }

    public FuelError(Throwable r3, Response r4) {
        Intrinsics.h(r3, "exception");
        Intrinsics.h(r4, "response");
        super(r3.getMessage(), r3);
        this.f32227a = r4;
        StackTraceElement[] r5 = getStackTrace();
        Intrinsics.g(r5, "this.stackTrace");
        StackTraceElement[] r6 = r3.getStackTrace();
        Intrinsics.g(r6, "exception.stackTrace");
        setStackTrace(a(r5, r6));
    }

    private final StackTraceElement[] a(StackTraceElement[] r10, StackTraceElement[] r11) {
        ArrayList r3 = new ArrayList();
        int r4 = r10.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L13;
        StackTraceElement r6 = r10[r5];
        int r7 = r11.length;
        int r8 = 0;
    L5:
        if (r8 >= r7) goto L10;
        StackTraceElement r9 = r11[r8];
        if (Intrinsics.c(r9, r6) == true) goto L11;
        r8 = r8 + 1;
    L11:
        if (r9 != null) goto L13;
        r3.add(r6);
        r5 = r5 + 1;
        goto L3
    L10:
        r9 = null;
    L13:
        Object[] r12 = r3.toArray(new StackTraceElement[0]);
        if (r12 == null) goto L18;
        return (StackTraceElement[]) r12;
    L18:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public final boolean d() {
        if ((g() instanceof InterruptedException) == false) goto L5;
        return true;
    L5:
        if ((g() instanceof InterruptedIOException) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final Throwable g() {
        Throwable r3 = this;
    L4:
        if ((r3 instanceof FuelError) == false) goto L8;
        if (r3.getCause() == null) goto L8;
        r3 = r3.getCause();
        Intrinsics.e(r3);
    L8:
        return r3;
    }

    public final Response h() {
        return this.f32227a;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder r3 = new StringBuilder();
        String r4 = g().getMessage();
        if (r4 != null) goto L6;
        r4 = g().getClass().getCanonicalName();
    L6:
        r3.append(r4);
        r3.append("\r\n");
        String r5 = r3.toString();
        StringBuilder r6 = new StringBuilder();
        r6.append(r5);
        StringBuilder r7 = new StringBuilder();
        StackTraceElement[] r8 = getStackTrace();
        Intrinsics.g(r8, "stackTrace");
        int r9 = r8.length;
        int r10 = 0;
        int r11 = 0;
    L8:
        if (r11 >= r9) goto L10;
        StackTraceElement r12 = r8[r11];
        StringBuilder r13 = new StringBuilder();
        r13.append('\t');
        r13.append(r12);
        r7.append(r13.toString());
        Intrinsics.g(r7, "append(value)");
        StringsKt.q(r7);
        r11 = r11 + 1;
        goto L8
    L10:
        Throwable r14 = getCause();
        if (r14 == null) goto L18;
        r7.append("Caused by: ");
        r7.append(r14.toString());
        Intrinsics.g(r7, "append(value)");
        StringsKt.q(r7);
        if ((r14 instanceof FuelError) == true) goto L18;
        StackTraceElement[] r15 = r14.getStackTrace();
        Intrinsics.g(r15, "it.stackTrace");
        int r16 = r15.length;
    L16:
        if (r10 >= r16) goto L18;
        StackTraceElement r17 = r15[r10];
        StringBuilder r18 = new StringBuilder();
        r18.append('\t');
        r18.append(r17);
        r7.append(r18.toString());
        Intrinsics.g(r7, "append(value)");
        StringsKt.q(r7);
        r10 = r10 + 1;
    L18:
        Unit r19 = Unit.f86163a;
        String r20 = r7.toString();
        Intrinsics.g(r20, "StringBuilder().apply(builderAction).toString()");
        r6.append(r20);
        return r6.toString();
    }
}
