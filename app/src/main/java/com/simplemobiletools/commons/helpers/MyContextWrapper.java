package com.simplemobiletools.commons.helpers;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n \t*\u0004\u0018\u00010\b0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\n \t*\u0004\u0018\u00010\b0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/simplemobiletools/commons/helpers/MyContextWrapper;", "Landroid/content/ContextWrapper;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/content/res/Configuration;", "config", "Ljava/util/Locale;", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/res/Configuration;)Ljava/util/Locale;", "a", "locale", "", "d", "(Landroid/content/res/Configuration;Ljava/util/Locale;)V", "c", "", IjkMediaMeta.IJKM_KEY_LANGUAGE, "e", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/ContextWrapper;", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MyContextWrapper extends ContextWrapper {
    public MyContextWrapper(Context r3) {
        Intrinsics.h(r3, "context");
        super(r3);
    }

    private final Locale a(Configuration r3) {
        return r3.getLocales().get(0);
    }

    private final Locale b(Configuration r3) {
        return r3.locale;
    }

    private final void c(Configuration r3, Locale r4) {
        r3.setLocale(r4);
    }

    private final void d(Configuration r3, Locale r4) {
        r3.locale = r4;
    }

    public final ContextWrapper e(Context r4, String r5) {
        Intrinsics.h(r4, "context");
        Intrinsics.h(r5, IjkMediaMeta.IJKM_KEY_LANGUAGE);
        Configuration r3 = r4.getResources().getConfiguration();
        if (ConstantsKt.u() == false) goto L5;
        Intrinsics.e(r3);
        Locale r6 = a(r3);
    L7:
        if (Intrinsics.c(r5, "") == true) goto L15;
        Intrinsics.e(r6);
        if (Intrinsics.c(r6.getLanguage(), r5) == true) goto L15;
        Locale r7 = new Locale(r5);
        Locale.setDefault(r7);
        if (ConstantsKt.u() == false) goto L13;
        c(r3, r7);
        goto L15
    L13:
        d(r3, r7);
    L15:
        return new MyContextWrapper(r4.createConfigurationContext(r3));
    L5:
        Intrinsics.e(r3);
        r6 = b(r3);
        goto L7
    }
}
