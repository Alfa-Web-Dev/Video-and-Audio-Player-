package com.rocks.music;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.splitinstall.SplitInstallManager;
import com.google.android.play.core.splitinstall.SplitInstallManagerFactory;
import com.google.android.play.core.splitinstall.SplitInstallRequest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/rocks/music/SubtitleTranslateDownloader;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "onReady", "Lkotlin/Function1;", "", "onError", "d", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SubtitleTranslateDownloader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SubtitleTranslateDownloader f61892a = null;

    static {
        f61892a = new SubtitleTranslateDownloader();
    }

    private SubtitleTranslateDownloader() {
    }

    public static /* synthetic */ Unit a(Integer r3) {
        return e(r3);
    }

    public static /* synthetic */ void b(SplitInstallManager r3, SubtitleTranslateDownloader$ensureInstalled$listener$1 r4, Function1 r5, Exception r6) {
        g(r3, r4, r5, r6);
    }

    public static /* synthetic */ void c(Function1 r3, Object r4) {
        f(r3, r4);
    }

    private static final Unit e(Integer r3) {
        Log.d("translate_tag", "startInstall accepted, session=" + r3);
        return Unit.f86163a;
    }

    private static final void f(Function1 r3, Object r4) {
        r3.invoke(r4);
    }

    private static final void g(SplitInstallManager r3, SubtitleTranslateDownloader$ensureInstalled$listener$1 r4, Function1 r5, Exception r6) {
        Intrinsics.h(r6, "it");
        r3.b(r4);
        Log.e("translate_tag", "startInstall failed", r6);
        String r7 = r6.getMessage();
        if (r7 != null) goto L5;
        r7 = "Download failed";
    L5:
        r5.invoke(r7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.play.core.splitinstall.SplitInstallStateUpdatedListener, com.rocks.music.SubtitleTranslateDownloader$ensureInstalled$listener$1] */
    public final void d(Context r4, final Function0 r5, final Function1 r6) {
        Intrinsics.h(r4, "context");
        Intrinsics.h(r5, "onReady");
        Intrinsics.h(r6, "onError");
        final SplitInstallManager r7 = SplitInstallManagerFactory.a(r4);
        Intrinsics.g(r7, "create(...)");
        if (r7.d().contains("subtitle_translate") == false) goto L6;
        Log.d("translate_tag", "already installed");
        r5.invoke();
        return;
    L6:
        SplitInstallRequest r3 = SplitInstallRequest.c().a("subtitle_translate").b();
        Intrinsics.g(r3, "build(...)");
        final ?? r8 = new SubtitleTranslateDownloader$ensureInstalled$listener$1(r7, r5, r6);
        r7.c(r8);
        Task r9 = r7.a(r3);
        final Function1 r10 = new l4();
        r9.addOnSuccessListener(new m4(r10)).addOnFailureListener(new n4(r7, r8, r6));
    }
}
