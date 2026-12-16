package com.github.kittinunf.fuel;

import com.github.kittinunf.fuel.core.FuelManager;
import com.github.kittinunf.fuel.core.Request;
import com.github.kittinunf.fuel.core.RequestFactory;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ>\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u00052$\b\u0002\u0010\u000f\u001a\u001e\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\r0\f\u0018\u00010\u000bj\u0004\u0018\u0001`\u000eH\u0096\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0019\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/github/kittinunf/fuel/Fuel;", "Lcom/github/kittinunf/fuel/core/RequestFactory$Convenience;", "<init>", "()V", "Lkotlin/Function0;", "", "function", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function0;)V", "path", "", "Lkotlin/Pair;", "", "Lcom/github/kittinunf/fuel/core/Parameters;", "parameters", "Lcom/github/kittinunf/fuel/core/Request;", "a", "(Ljava/lang/String;Ljava/util/List;)Lcom/github/kittinunf/fuel/core/Request;", "", "Z", "getTrace", "()Z", "setTrace", "(Z)V", "trace", "fuel"}, k = 1, mv = {1, 4, 0})
public final class Fuel implements RequestFactory.Convenience {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f32152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Fuel f32153c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ FuelManager f32154a;

    static {
        f32153c = new Fuel();
    }

    private Fuel() {
        this.f32154a = FuelManager.f32230t.a();
    }

    public Request a(String r3, List r4) {
        Intrinsics.h(r3, "path");
        return this.f32154a.c(r3, r4);
    }

    public final void b(Function0 r3) {
        Intrinsics.h(r3, "function");
        if (f32152b == false) goto L6;
        Object r4 = r3.invoke();
        System.out.println(r4);
        return;
    }
}
