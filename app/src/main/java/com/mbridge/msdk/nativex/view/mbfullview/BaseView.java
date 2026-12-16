package com.mbridge.msdk.nativex.view.mbfullview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.tools.i0;

/* JADX INFO: loaded from: classes5.dex */
public class BaseView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected RelativeLayout f55131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected RelativeLayout f55132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected RelativeLayout f55133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected ImageView f55134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected TextView f55135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected ProgressBar f55136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected FrameLayout f55137g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected LinearLayout f55138h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected RelativeLayout f55139i;
    public a style;

    public static final enum a extends Enum<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f55140a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f55141b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ a[] f55142c = null;

        static {
            f55140a = new a("FULL_TOP_VIEW", 0);
            f55141b = new a("FULL_MIDDLE_VIEW", 1);
            f55142c = d();
        }

        private a(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ a[] d() {
            return new a[]{f55140a, f55141b};
        }

        public static a valueOf(String r3) {
            return (a) Enum.valueOf(a.class, r3);
        }

        public static a[] values() {
            return (a[]) f55142c.clone();
        }
    }

    public BaseView(Context r4) {
        super(r4);
        int r5 = i0.a(getContext(), "mbridge_nativex_fullbasescreen", "layout");
        View r6 = LayoutInflater.from(getContext()).inflate(r5, this);
        this.f55139i = (RelativeLayout) r6;
        if (r6 == null) goto L6;
        this.f55131a = (RelativeLayout) r6.findViewById(i0.a(getContext(), "mbridge_full_rl_playcontainer", "id"));
        this.f55132b = (RelativeLayout) r6.findViewById(i0.a(getContext(), "mbridge_full_player_parent", "id"));
        this.f55133c = (RelativeLayout) r6.findViewById(i0.a(getContext(), "mbridge_full_rl_close", "id"));
        this.f55134d = (ImageView) r6.findViewById(i0.a(getContext(), "mbridge_full_iv_close", "id"));
        this.f55135e = (TextView) r6.findViewById(i0.a(getContext(), "mbridge_full_tv_install", "id"));
        this.f55136f = (ProgressBar) r6.findViewById(i0.a(getContext(), "mbridge_full_pb_loading", "id"));
        this.f55137g = (FrameLayout) r6.findViewById(i0.a(getContext(), "mbridge_full_animation_content", "id"));
        this.f55138h = (LinearLayout) r6.findViewById(i0.a(getContext(), "mbridge_full_animation_player", "id"));
        r6.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        return;
    }

    public RelativeLayout getMBridgeFullClose() {
        return this.f55133c;
    }

    public ImageView getMBridgeFullIvClose() {
        return this.f55134d;
    }

    public ProgressBar getMBridgeFullPb() {
        return this.f55136f;
    }

    public RelativeLayout getMBridgeFullPlayContainer() {
        return this.f55131a;
    }

    public RelativeLayout getMBridgeFullPlayerParent() {
        return this.f55132b;
    }

    public TextView getMBridgeFullTvInstall() {
        return this.f55135e;
    }

    public a getStytle() {
        return this.style;
    }

    public FrameLayout getmAnimationContent() {
        return this.f55137g;
    }

    public LinearLayout getmAnimationPlayer() {
        return this.f55138h;
    }

    public void setStytle(a r3) {
        this.style = r3;
    }
}
