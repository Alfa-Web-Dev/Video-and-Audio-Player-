package com.mbridge.msdk.config.dynamic.baseview.cusview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.mbridge.msdk.config.dynamic.baseview.ComponentImageView;
import com.mbridge.msdk.config.dynamic.utils.f;
import com.mbridge.msdk.foundation.tools.i0;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class SoundImageView extends ComponentImageView {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f52606c;

    public SoundImageView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.f52606c = true;
        setSoundStatus(true);
    }

    private /* synthetic */ void a(View r4) {
        boolean r3 = this.f52606c;
        setSoundStatus(!r3);
        HashMap r5 = new HashMap();
        if (r3 == true) goto L5;
        String r6 = "0";
    L6:
        r5.put("soundStatus", r6);
        XMLView r7 = this.xmlView;
        if (r7 == null) goto L9;
        r7.updateTouchView(r4);
    L9:
        f.a(this.xmlView, r4.getTag(), r5);
        return;
    L5:
        r6 = "1";
        goto L6
    }

    public static /* synthetic */ void b(SoundImageView r3, View r4) {
        r3.a(r4);
    }

    public boolean getStatus() {
        return this.f52606c;
    }

    public void setSoundStatus(boolean r3) {
        this.f52606c = r3;
        if (r3 == false) goto L6;
        setImageResource(i0.a(getContext(), "mbridge_reward_sound_open", "drawable"));
        return;
    L6:
        setImageResource(i0.a(getContext(), "mbridge_reward_sound_close", "drawable"));
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.ComponentImageView
    public void setViewClickListener() {
        setOnClickListener(new d(this));
    }
}
