package com.example.game_lib;

import android.app.Activity;
import android.content.Intent;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroid/app/Activity;", TypedValues.TransitionType.S_FROM, "Landroid/content/Intent;", TypedValues.TransitionType.S_TO, "", "a", "(Landroid/app/Activity;Landroid/content/Intent;)V", "Game_lib_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GamePlayActivityKt {
    public static final void a(Activity r3, Intent r4) {
        Intrinsics.h(r3, TypedValues.TransitionType.S_FROM);
        Intrinsics.h(r4, TypedValues.TransitionType.S_TO);
        Intent r5 = r3.getIntent();
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.getBooleanExtra("FROM_INBOX", false) != true) goto L9;
        r4.putExtra("FROM_INBOX", true);
        return;
    }
}
