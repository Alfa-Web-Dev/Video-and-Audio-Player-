package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;
import com.rocks.themelibrary.CustomRelativeLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class ForYouNotificationItemviewBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f69930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f69931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f69932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f69933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CardView f69934e;

    private ForYouNotificationItemviewBinding(CustomRelativeLayout r3, TextView r4, ImageView r5, TextView r6, CardView r7) {
        this.f69930a = r3;
        this.f69931b = r4;
        this.f69932c = r5;
        this.f69933d = r6;
        this.f69934e = r7;
    }

    public static ForYouNotificationItemviewBinding a(View r8) {
        int r3 = R.id.new_tag;
        TextView r4 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r4 == null) goto L13;
        r3 = R.id.noti_image;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r8, r3);
        if (r5 == null) goto L13;
        r3 = R.id.noti_title;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r6 == null) goto L13;
        r3 = R.id.relativeLayout;
        CardView r7 = (CardView) ViewBindings.findChildViewById(r8, r3);
        if (r7 == null) goto L13;
        return new ForYouNotificationItemviewBinding((CustomRelativeLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r3)));
    }

    public static ForYouNotificationItemviewBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.for_you_notification_itemview, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public CustomRelativeLayout b() {
        return this.f69930a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
