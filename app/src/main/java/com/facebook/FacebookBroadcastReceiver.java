package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.internal.NativeProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0014J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J \u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0014¨\u0006\u0010"}, d2 = {"Lcom/facebook/FacebookBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onFailedAppCall", "", "appCallId", "", "action", "extras", "Landroid/os/Bundle;", "onReceive", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "onSuccessfulAppCall", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class FacebookBroadcastReceiver extends BroadcastReceiver {
    public FacebookBroadcastReceiver() {
    }

    protected void onFailedAppCall(@NotNull String r3, @NotNull String r4, @NotNull Bundle r5) {
        Intrinsics.h(r3, "appCallId");
        Intrinsics.h(r4, "action");
        Intrinsics.h(r5, "extras");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context r3, @NotNull Intent r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "intent");
        String r5 = r4.getStringExtra(NativeProtocol.EXTRA_PROTOCOL_CALL_ID);
        String r6 = r4.getStringExtra(NativeProtocol.EXTRA_PROTOCOL_ACTION);
        Bundle r7 = r4.getExtras();
        if (r5 == null) goto L12;
        if (r6 == null) goto L13;
        if (r7 != null) goto L7;
        return;
    L7:
        if (NativeProtocol.isErrorResult(r4) == false) goto L10;
        onFailedAppCall(r5, r6, r7);
        return;
    L10:
        onSuccessfulAppCall(r5, r6, r7);
        return;
    L13:
        return;
    }

    protected void onSuccessfulAppCall(@NotNull String r3, @NotNull String r4, @NotNull Bundle r5) {
        Intrinsics.h(r3, "appCallId");
        Intrinsics.h(r4, "action");
        Intrinsics.h(r5, "extras");
    }
}
