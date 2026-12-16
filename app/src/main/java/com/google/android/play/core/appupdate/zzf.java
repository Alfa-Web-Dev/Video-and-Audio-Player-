package com.google.android.play.core.appupdate;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import com.google.android.play.core.common.IntentSenderForResultStarter;

/* JADX INFO: loaded from: classes4.dex */
final class zzf implements IntentSenderForResultStarter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Activity f34262a;

    zzf(zzg r3, Activity r4) {
        this.f34262a = r4;
    }

    @Override // com.google.android.play.core.common.IntentSenderForResultStarter
    public final void a(IntentSender r9, int r10, Intent r11, int r12, int r13, int r14, Bundle r15) {
        this.f34262a.startIntentSenderForResult(r9, r10, r11, r12, r13, r14, r15);
    }
}
