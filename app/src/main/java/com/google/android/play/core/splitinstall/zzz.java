package com.google.android.play.core.splitinstall;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import com.google.android.play.core.common.IntentSenderForResultStarter;

/* JADX INFO: loaded from: classes4.dex */
final class zzz implements IntentSenderForResultStarter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Activity f34942a;

    @Override // com.google.android.play.core.common.IntentSenderForResultStarter
    public final void a(IntentSender r3, int r4, Intent r5, int r6, int r7, int r8, Bundle r9) {
        this.f34942a.startIntentSenderForResult(r3, r4, r5, r6, r7, r8);
    }
}
