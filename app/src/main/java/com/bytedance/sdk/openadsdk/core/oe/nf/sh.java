package com.bytedance.sdk.openadsdk.core.oe.nf;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes3.dex */
public class sh extends com.bytedance.adsdk.ugeno.nih.lej.qam {
    public sh(Context r3) {
        super(r3);
    }

    @Override // com.bytedance.adsdk.ugeno.nih.lej.qam
    public String cd(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return null;
    L5:
        r4.getClass();
        byte r3 = -1;
        switch(r4.hashCode()) {
            case -282781070: goto L37;
            case -191501435: goto L33;
            case -84569050: goto L29;
            case 3015911: goto L25;
            case 3327403: goto L21;
            case 94756344: goto L17;
            case 104264043: goto L13;
            case 336650556: goto L9;
            default: goto L40;
        };
    L40:
        switch(r3) {
            case 0: goto L56;
            case 1: goto L54;
            case 2: goto L52;
            case 3: goto L50;
            case 4: goto L48;
            case 5: goto L46;
            case 6: goto L44;
            case 7: goto L42;
            default: goto L41;
        };
    L41:
        return null;
    L42:
        return "tt_loading";
    L44:
        return "tt_reward_full_mute";
    L46:
        return "tt_close_btn";
    L48:
        return "tt_ad_logo";
    L50:
        return "tt_back";
    L52:
        return "tt_skip_btn";
    L54:
        return "tt_reward_full_feedback";
    L56:
        return "tt_reward_full_unmute";
    L9:
        if (r4.equals("loading") == false) goto L40;
        r3 = 7;
        goto L40
    L13:
        if (r4.equals("muted") == false) goto L40;
        r3 = 6;
        goto L40
    L17:
        if (r4.equals(CampaignEx.JSON_NATIVE_VIDEO_CLOSE) == false) goto L40;
        r3 = 5;
        goto L40
    L21:
        if (r4.equals("logo") == false) goto L40;
        r3 = 4;
        goto L40
    L25:
        if (r4.equals("back") == false) goto L40;
        r3 = 3;
        goto L40
    L29:
        if (r4.equals("right_arrow") == false) goto L40;
        r3 = 2;
        goto L40
    L33:
        if (r4.equals("feedback") == false) goto L40;
        r3 = 1;
        goto L40
    L37:
        if (r4.equals("unmuted") == false) goto L40;
        r3 = 0;
        goto L40
    }
}
