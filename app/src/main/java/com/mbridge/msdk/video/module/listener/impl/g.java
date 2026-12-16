package com.mbridge.msdk.video.module.listener.impl;

import androidx.annotation.RequiresApi;
import com.mbridge.msdk.video.module.MBridgeClickMiniCardView;

/* JADX INFO: loaded from: classes5.dex */
public class g extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MBridgeClickMiniCardView f57916b;

    public g(MBridgeClickMiniCardView r3, com.mbridge.msdk.video.module.listener.a r4) {
        super(r4);
        this.f57916b = r3;
    }

    @Override // com.mbridge.msdk.video.module.listener.impl.i, com.mbridge.msdk.video.module.listener.impl.f, com.mbridge.msdk.video.module.listener.a
    @RequiresApi(api = 11)
    public void a(int r4, Object r5) {
        boolean r3 = false;
        switch(r4) {
            case 100: goto L7;
            case 101: goto L6;
            case 102: goto L6;
            case 103: goto L5;
            default: goto L10;
        };
    L5:
        r4 = 107;
        goto L10
    L6:
        r3 = true;
        goto L10
    L7:
        MBridgeClickMiniCardView r6 = this.f57916b;
        if (r6 == null) goto L10;
        r6.webviewshow();
        MBridgeClickMiniCardView r7 = this.f57916b;
        r7.onSelfConfigurationChanged(r7.getResources().getConfiguration());
    L10:
        if (r3 == true) goto L13;
        super.a(r4, r5);
        return;
    }
}
