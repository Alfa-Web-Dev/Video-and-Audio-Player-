package com.rocks.videostudio.ui.common;

import android.app.Activity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroid/app/Activity;", "", "a", "(Landroid/app/Activity;)Z", "video_studio_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StudioThemeKt {
    public static final boolean a(Activity r3) {
        Intrinsics.h(r3, "<this>");
        if (r3.isFinishing() == false) goto L5;
        return false;
    L5:
        if (r3.isDestroyed() == true) goto L10;
        return true;
    L10:
        return false;
    }
}
