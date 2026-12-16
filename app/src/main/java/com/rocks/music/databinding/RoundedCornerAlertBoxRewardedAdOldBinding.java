package com.rocks.music.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.R;

/* JADX INFO: loaded from: classes5.dex */
public final class RoundedCornerAlertBoxRewardedAdOldBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f62875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f62876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f62877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f62878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f62879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f62880f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f62881g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinearLayout f62882h;

    private RoundedCornerAlertBoxRewardedAdOldBinding(LinearLayout r3, LinearLayout r4, TextView r5, TextView r6, ImageView r7, ImageView r8, TextView r9, LinearLayout r10) {
        this.f62875a = r3;
        this.f62876b = r4;
        this.f62877c = r5;
        this.f62878d = r6;
        this.f62879e = r7;
        this.f62880f = r8;
        this.f62881g = r9;
        this.f62882h = r10;
    }

    public static RoundedCornerAlertBoxRewardedAdOldBinding a(View r9) {
        LinearLayout r3 = (LinearLayout) r9;
        int r4 = R.id.alert_message;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r9, r4);
        if (r5 == null) goto L17;
        r4 = R.id.alert_message_text;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r9, r4);
        if (r6 == null) goto L17;
        r4 = R.id.dismiss_button;
        ImageView r7 = (ImageView) ViewBindings.findChildViewById(r9, r4);
        if (r7 == null) goto L17;
        r4 = R.id.image;
        ImageView r8 = (ImageView) ViewBindings.findChildViewById(r9, r4);
        if (r8 == null) goto L17;
        r4 = R.id.unlock_all;
        TextView r10 = (TextView) ViewBindings.findChildViewById(r9, r4);
        if (r10 == null) goto L17;
        r4 = R.id.watch_ad;
        LinearLayout r11 = (LinearLayout) ViewBindings.findChildViewById(r9, r4);
        if (r11 == null) goto L17;
        return new RoundedCornerAlertBoxRewardedAdOldBinding(r3, r3, r5, r6, r7, r8, r10, r11);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r4)));
    }

    public static RoundedCornerAlertBoxRewardedAdOldBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static RoundedCornerAlertBoxRewardedAdOldBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.rounded_corner_alert_box_rewarded_ad_old, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f62875a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
