package com.mbridge.msdk.nativex.view.mbfullview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.tools.i0;

/* JADX INFO: loaded from: classes5.dex */
public class MBridgeTopFullView extends BaseView {
    public static final String INTERFACE_RESULT = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected ImageView f55143j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected TextView f55144k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected TextView f55145l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected StarLevelLayoutView f55146m;

    static {
        INTERFACE_RESULT = MBridgeTopFullView.class.getName() + "WithResault";
    }

    public MBridgeTopFullView(Context r4) {
        super(r4);
        int r5 = i0.a(getContext(), "mbridge_nativex_fullscreen_top", "layout");
        View r6 = LayoutInflater.from(getContext()).inflate(r5, this.f55139i);
        if (r6 == null) goto L6;
        this.f55143j = (ImageView) r6.findViewById(i0.a(getContext(), "mbridge_full_tv_display_icon", "id"));
        this.f55144k = (TextView) r6.findViewById(i0.a(getContext(), "mbridge_full_tv_display_title", "id"));
        this.f55145l = (TextView) r6.findViewById(i0.a(getContext(), "mbridge_full_tv_display_description", "id"));
        this.f55146m = (StarLevelLayoutView) r6.findViewById(i0.a(getContext(), "mbridge_full_tv_feeds_star", "id"));
        this.f55145l.setTextColor(-7829368);
        r6.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        updateLayoutParams();
        return;
    }

    public TextView getMBridgeFullViewDisplayDscription() {
        return this.f55145l;
    }

    public ImageView getMBridgeFullViewDisplayIcon() {
        return this.f55143j;
    }

    public TextView getMBridgeFullViewDisplayTitle() {
        return this.f55144k;
    }

    public StarLevelLayoutView getStarLevelLayoutView() {
        return this.f55146m;
    }

    public void updateLayoutParams() {
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -1);
        r3.addRule(10);
        this.f55131a.setLayoutParams(r3);
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-1, -2);
        r4.addRule(10);
        this.f55132b.setLayoutParams(r4);
    }
}
