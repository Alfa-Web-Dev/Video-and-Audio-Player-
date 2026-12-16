package com.mbridge.msdk.dycreator.baseview.rewardpopview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes5.dex */
public class MBGradientAndShadowTextView extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f53129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f53130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f53132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LinearGradient f53133e;
    public float mShadowDx;
    public float mShadowDy;
    public float mShadowRadius;

    public static class GradientAndShadowParameters {
        public int gradientEndColor;
        public int gradientStartColor;
        public int shadowColor;
        public float shadowDx;
        public float shadowDy;
        public float shadowRadius;
        public int textSize;

        public GradientAndShadowParameters() {
            this.textSize = 40;
            this.shadowRadius = 3.0f;
            this.shadowDx = 1.5f;
            this.shadowDy = 1.8f;
        }
    }

    public MBGradientAndShadowTextView(Context r3) {
        super(r3);
        this.f53129a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f53130b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f53131c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f53132d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
        a();
    }

    private void a() {
        setTextSize(this.f53132d);
        setTypeface(Typeface.defaultFromStyle(3));
        this.f53133e = new LinearGradient(0.0f, 0.0f, 0.0f, getTextSize(), this.f53129a, this.f53130b, Shader.TileMode.CLAMP);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas r6) {
        getPaint().setShader(null);
        getPaint().setShadowLayer(3.0f, 1.5f, 1.8f, this.f53131c);
        super.onDraw(r6);
        getPaint().clearShadowLayer();
        getPaint().setShader(this.f53133e);
        super.onDraw(r6);
    }

    public MBGradientAndShadowTextView(Context r3, GradientAndShadowParameters r4) {
        super(r3);
        this.f53129a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f53130b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f53131c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f53132d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
        if (r4 == null) goto L5;
        this.f53129a = r4.gradientStartColor;
        this.f53130b = r4.gradientEndColor;
        this.f53131c = r4.shadowColor;
        this.f53132d = r4.textSize;
        this.mShadowRadius = r4.shadowRadius;
        this.mShadowDx = r4.shadowDx;
        this.mShadowDy = r4.shadowDy;
    L5:
        a();
    }

    public MBGradientAndShadowTextView(Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        this.f53129a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f53130b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f53131c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f53132d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }

    public MBGradientAndShadowTextView(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.f53129a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f53130b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f53131c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f53132d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }

    @RequiresApi(api = 21)
    public MBGradientAndShadowTextView(Context r3, @Nullable AttributeSet r4, int r5, int r6) {
        super(r3, r4, r5, r6);
        this.f53129a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f53130b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f53131c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f53132d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }
}
