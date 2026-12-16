package com.github.kittinunf.fuel.toolbox.extensions;

import com.github.kittinunf.fuel.core.Method;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\b\u001a\u00020\u0003*\u00020\u00002\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00000\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ljava/net/HttpURLConnection;", "Lcom/github/kittinunf/fuel/core/Method;", "method", "", "a", "(Ljava/net/HttpURLConnection;Lcom/github/kittinunf/fuel/core/Method;)V", "Ljava/lang/Class;", "clazz", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/net/HttpURLConnection;Ljava/lang/Class;Lcom/github/kittinunf/fuel/core/Method;)V", "fuel"}, k = 2, mv = {1, 4, 0})
public final class ForceMethodKt {

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32468a = null;

        static {
            int[] r3 = new int[Method.values().length];
            f32468a = r3;
            r3[Method.f32277i.ordinal()] = 1;
        }
    }

    public static final void a(HttpURLConnection r3, Method r4) {
        Intrinsics.h(r3, "$this$forceMethod");
        Intrinsics.h(r4, "method");
        if (WhenMappings.f32468a[r4.ordinal()] == 1) goto L12;
        r3.setRequestMethod(r4.d());
        return;
    L12:
        Field r5 = r3.getClass().getDeclaredField("delegate");     // Catch: NoSuchFieldException -> L11
        Intrinsics.g(r5, "this");     // Catch: NoSuchFieldException -> L11
        r5.setAccessible(true);     // Catch: NoSuchFieldException -> L11
        HttpURLConnection r6 = (HttpURLConnection) r5.get(r3);     // Catch: NoSuchFieldException -> L11
        if (r6 == null) goto L9;
        a(r6, r4);     // Catch: NoSuchFieldException -> L11
    L9:
        b(r3, r3.getClass(), r4);
    }

    private static final void b(HttpURLConnection r3, Class r4, Method r5) {
        Field r6 = r4.getDeclaredField("method");     // Catch: NoSuchFieldException -> L4
        Intrinsics.g(r6, "this");     // Catch: NoSuchFieldException -> L4
        r6.setAccessible(true);     // Catch: NoSuchFieldException -> L4
        r6.set(r3, r5.d());     // Catch: NoSuchFieldException -> L4
        return;
    L5:
        if (HttpURLConnection.class.isAssignableFrom(r4.getSuperclass()) == false) goto L10;
        Class r7 = r4.getSuperclass();
        Intrinsics.g(r7, "clazz.superclass");
        b(r3, r7, r5);
        return;
    }
}
