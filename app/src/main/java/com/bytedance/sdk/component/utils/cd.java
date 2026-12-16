package com.bytedance.sdk.component.utils;

import android.annotation.TargetApi;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes2.dex */
public class cd {
    private static final qam qam = null;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.cd$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    @TargetApi(19)
    private static class nf extends qam {
        private nf() {
            super(null);
        }

        @Override // com.bytedance.sdk.component.utils.cd.qam
        public void qam(WebView r6, String r7) {
            if (r6 != null) goto L5;
            return;
        L5:
            if (r7 != null) goto L7;
        L18:
            r6.loadUrl(r7);     // Catch: Throwable -> L15
            return;
        L15:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "d+EskTauZfKUQ9tOyDqpPHDvObwOrGU=", "V+EskTauZQ==", 50);
            return;
        L7:
            if (r7.startsWith("javascript:") == false) goto L18;
            r6.evaluateJavascript(r7, null);     // Catch: Throwable -> L11
            return;
        L11:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "d+EskTauZfKUQ9tOyDqpPHDvObwOrGU=", "V+EskTauZQ==", 37);
            boolean r3 = th instanceof IllegalStateException;
            goto L18
        }

        /* synthetic */ nf(AnonymousClass1 r3) {
            this();
        }
    }

    private static class qam {
        private qam() {
        }

        public void qam(WebView r4, String r5) {
            if (r4 != null) goto L9;
            return;
        L9:
            r4.loadUrl(r5);     // Catch: Throwable -> L6
            return;
        L6:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "d+EskTauZfKUQ9tOyDOhO17HIIUP", "V+EskTauZQ==", 18);
        }

        /* synthetic */ qam(AnonymousClass1 r3) {
            this();
        }
    }

    static {
        qam = new nf(null);
    }

    public static void qam(WebView r3, String r4) {
        qam.qam(r3, r4);
    }
}
