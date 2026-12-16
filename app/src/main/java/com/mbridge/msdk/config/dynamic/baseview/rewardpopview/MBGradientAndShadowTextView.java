package com.mbridge.msdk.config.dynamic.baseview.rewardpopview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewConst;

/* JADX INFO: loaded from: classes5.dex */
public class MBGradientAndShadowTextView extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f52645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f52646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f52647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f52648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LinearGradient f52649e;
    public float mShadowDx;
    public float mShadowDy;
    public float mShadowRadius;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f52651b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f52652c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f52653d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f52654e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f52655f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f52656g;

        public a() {
            this.f52653d = 40;
            this.f52654e = 3.0f;
            this.f52655f = 1.5f;
            this.f52656g = 1.8f;
        }
    }

    public MBGradientAndShadowTextView(Context r3) {
        super(r3);
        this.f52645a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f52646b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f52647c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f52648d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
        a();
    }

    private void a() {
        setTextSize(this.f52648d);
        setTypeface(Typeface.defaultFromStyle(3));
        this.f52649e = new LinearGradient(0.0f, 0.0f, 0.0f, getTextSize(), this.f52645a, this.f52646b, Shader.TileMode.CLAMP);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas r6) {
        getPaint().setShader(null);
        getPaint().setShadowLayer(3.0f, 1.5f, 1.8f, this.f52647c);
        super.onDraw(r6);
        getPaint().clearShadowLayer();
        getPaint().setShader(this.f52649e);
        super.onDraw(r6);
    }

    public MBGradientAndShadowTextView(Context r3, a r4) {
        super(r3);
        this.f52645a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f52646b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f52647c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f52648d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
        if (r4 == null) goto L5;
        this.f52645a = r4.f52650a;
        this.f52646b = r4.f52651b;
        this.f52647c = r4.f52652c;
        this.f52648d = r4.f52653d;
        this.mShadowRadius = r4.f52654e;
        this.mShadowDx = r4.f52655f;
        this.mShadowDy = r4.f52656g;
    L5:
        a();
    }

    public MBGradientAndShadowTextView(Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        this.f52645a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f52646b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f52647c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f52648d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }

    public MBGradientAndShadowTextView(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.f52645a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f52646b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f52647c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f52648d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }

    @RequiresApi(api = 21)
    public MBGradientAndShadowTextView(Context r3, @Nullable AttributeSet r4, int r5, int r6) {
        super(r3, r4, r5, r6);
        this.f52645a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f52646b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f52647c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f52648d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }
}
