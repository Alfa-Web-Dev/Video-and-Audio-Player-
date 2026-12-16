package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.mbridge.msdk.foundation.tools.i0;

/* JADX INFO: loaded from: classes5.dex */
public class SoundImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f53059a;

    public SoundImageView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.f53059a = true;
    }

    public boolean getStatus() {
        return this.f53059a;
    }

    public void setSoundStatus(boolean r3) {
        this.f53059a = r3;
        if (r3 == false) goto L6;
        setImageResource(i0.a(getContext(), "mbridge_reward_sound_open", "drawable"));
        return;
    L6:
        setImageResource(i0.a(getContext(), "mbridge_reward_sound_close", "drawable"));
    }

    public SoundImageView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.f53059a = true;
    }

    public SoundImageView(Context r3) {
        super(r3);
        this.f53059a = true;
    }
}
