package ads_mobile_sdk;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class tt3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f15630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable f15631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f15632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewOutlineProvider f15633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f15634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f15635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f15636g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f15637h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f15638i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f15639j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f15640k;

    public tt3(View r3) {
        Intrinsics.h(r3, "view");
        this.f15630a = r3;
        this.f15631b = r3.getBackground();
        this.f15632c = r3.getElevation();
        this.f15633d = r3.getOutlineProvider();
        this.f15634e = r3.getClipToOutline();
        this.f15635f = r3.getPivotX();
        this.f15636g = r3.getPivotY();
        this.f15637h = r3.getScaleX();
        this.f15638i = r3.getScaleY();
        this.f15639j = r3.getTranslationX();
        this.f15640k = r3.getTranslationY();
    }

    public final void a() {
        this.f15630a.setBackground(this.f15631b);
        this.f15630a.setElevation(this.f15632c);
        this.f15630a.setOutlineProvider(this.f15633d);
        this.f15630a.setClipToOutline(this.f15634e);
        this.f15630a.setPivotX(this.f15635f);
        this.f15630a.setPivotY(this.f15636g);
        this.f15630a.setScaleX(this.f15637h);
        this.f15630a.setScaleY(this.f15638i);
        this.f15630a.setTranslationX(this.f15639j);
        this.f15630a.setTranslationY(this.f15640k);
    }
}
