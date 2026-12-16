package ads_mobile_sdk;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.widget.TextView;
import com.google.android.libraries.ads.mobile.sdk.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class gy3 extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f5861a = 0;

    public gy3(Context r3) {
        Intrinsics.h(r3, "context");
        super(r3);
        CharSequence r4 = r3.getResources().getString(R.string.test_ad);     // Catch: Resources.NotFoundException -> L5
    L6:
        setText(r4);
        setTextSize(15.0f);
        setTextColor(-1);
        setPadding(5, 0, 5, 0);
        GradientDrawable r5 = new GradientDrawable();
        r5.setShape(0);
        r5.setColor(-12303292);
        r5.setCornerRadius(8.0f);
        setBackground(r5);
        return;
    L5:
        r4 = "Test Ad";
        goto L6
    }
}
