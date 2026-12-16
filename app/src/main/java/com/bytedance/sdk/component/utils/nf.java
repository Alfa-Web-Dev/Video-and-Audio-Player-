package com.bytedance.sdk.component.utils;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.view.View;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public class nf {
    private static qam qam;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.nf$nf, reason: collision with other inner class name */
    public interface InterfaceC0069nf {
        void qam();

        void qam(Throwable r3);
    }

    public interface qam {
        ExecutorService lej();

        boolean nf();

        boolean qam();
    }

    private static boolean lej(Context r4, Intent r5, InterfaceC0069nf r6) {
        if (r4 == null) goto L19;
        if (r5 == null) goto L19;
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "eu05nBW1fd61Xt5R", "X+EegQKufeaDXt5LhQW5", 67);
        if (r6 == null) goto L19;
        r6.qam(th);
        goto L19
    L7:
        if ((r4 instanceof Activity) == true) goto L11;
        r5.addFlags(268435456);     // Catch: Throwable -> L9
    L11:
        r4.startActivity(r5);     // Catch: Throwable -> L9
        if (r6 == null) goto L22;
        r6.qam();     // Catch: Throwable -> L9
        return true;
    L22:
        return true;
    L19:
        return false;
    }

    static /* synthetic */ boolean nf(Context r3, Intent r4, InterfaceC0069nf r5) {
        return lej(r3, r4, r5);
    }

    public static void qam(qam r3) {
        qam = r3;
    }

    public static void qam(final Context r3, final Intent r4, final InterfaceC0069nf r5) {
        qam r6 = qam;
        if (r6 != null) goto L5;
    L10:
        lej(r3, r4, r5);
        return;
    L5:
        if (r6.nf() == false) goto L10;
        ExecutorService r7 = qam.lej();
        if (r7 == null) goto L10;
        r7.execute(new AnonymousClass1(r3, r4, r5));
    }

    public static boolean qam(final Context r3, final Intent r4, final InterfaceC0069nf r5, boolean r6) {
        if (r6 == false) goto L12;
        qam r7 = qam;
        if (r7 == null) goto L12;
        if (r7.qam() == false) goto L12;
        ExecutorService r8 = qam.lej();
        if (r8 == null) goto L12;
        r8.execute(new AnonymousClass2(r3, r4, r5));
        return true;
    L12:
        return lej(r3, r4, r5);
    }

    public static Activity qam(View r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        Context r4 = r3.getContext();
        if ((r4 instanceof Activity) == true) goto L8;
        View r5 = r3.getRootView();
        if (r5 != null) goto L12;
        return null;
    L12:
        View r6 = r5.findViewById(R.id.content);
        if (r6 != null) goto L15;
        return null;
    L15:
        Context r7 = r6.getContext();
        if (r7 != null) goto L19;
        return null;
    L19:
        if ((r7 instanceof Activity) == false) goto L23;
        return (Activity) r7;
    L23:
        if ((r7 instanceof ContextWrapper) == false) goto L28;
        Context r8 = ((ContextWrapper) r7).getBaseContext();
        if ((r8 instanceof Activity) == false) goto L28;
        return (Activity) r8;
    L28:
        return null;
    L8:
        return (Activity) r4;
    }

    public static boolean qam(Activity r3) {
        if (r3 != null) goto L4;
        return true;
    L4:
        if (r3.isFinishing() == false) goto L6;
        return true;
    L6:
        if (r3.isDestroyed() == true) goto L13;
        return false;
    L13:
        return true;
    }
}
