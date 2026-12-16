package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.r2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2454r2 extends LinearLayout {
    public static int A00;
    public static int A01;

    public abstract void A09();

    public abstract void A0A();

    public abstract void A0B();

    public abstract void A0C(float r3, int r4);

    public abstract void A0D(C1746fN r3, boolean r4);

    public abstract boolean A0E();

    public abstract int getToolbarActionMode();

    public abstract int getToolbarHeight();

    public abstract InterfaceC2453r1 getToolbarListener();

    public abstract void setAdReportingVisible(boolean r3);

    public abstract void setCTAClickListener(View.OnClickListener r3);

    public abstract void setCTAClickListener(ViewOnClickListenerC0878Ef r3);

    public abstract void setFullscreen(boolean r3);

    public abstract void setPageDetails(C1758fZ r3, String r4, int r5, C1767fi r6);

    public abstract void setPageDetailsVisible(boolean r3);

    public abstract void setProgress(float r3);

    public abstract void setProgressClickListener(View.OnClickListener r3);

    public abstract void setProgressImage(EnumC2439qn r3);

    public abstract void setProgressImmediate(float r3);

    public abstract void setProgressSpinnerInvisible(boolean r3);

    public abstract void setToolbarActionMessage(String r3);

    public abstract void setToolbarActionMode(int r3);

    public abstract void setToolbarListener(InterfaceC2453r1 r3);

    static {
        A00 = (int) (AbstractC2388px.A02 * 56.0f);
        A01 = (int) (AbstractC2388px.A02 * 56.0f);
    }

    public AbstractC2454r2(Context r3) {
        super(r3);
    }

    public void A08() {
    }

    public Rect getRequestedMargins() {
        return null;
    }

    public void setSkipIconSuppressed(boolean r3) {
    }
}
