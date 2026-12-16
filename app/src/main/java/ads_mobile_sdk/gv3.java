package ads_mobile_sdk;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.google.android.libraries.ads.mobile.sdk.R;
import com.google.android.material.timepicker.TimeModel;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes.dex */
public final class gv3 extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageButton f5825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f5826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrameLayout f5827c;

    public gv3(Context r9, int r10) {
        Intrinsics.h(r9, "context");
        super(r9);
        ImageButton r3 = new ImageButton(r9);
        r3.setBackground(null);
        r3.setPadding(0, 0, 0, 0);
        r3.setScaleType(ImageView.ScaleType.FIT_CENTER);
        r3.setImageResource(R.drawable.admob_close_button_white_circle_black_cross);
        r3.setContentDescription(r9.getString(R.string.close_button));
        r3.setVisibility(8);
        r3.setEnabled(false);
        this.f5825a = r3;
        TextView r4 = new TextView(r9);
        r4.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        r4.setIncludeFontPadding(false);
        r4.setTypeface(Typeface.DEFAULT_BOLD);
        r4.setGravity(17);
        r4.setTextSize(0, r10 * 0.6f);
        this.f5826b = r4;
        FrameLayout r5 = new FrameLayout(r9);
        GradientDrawable r11 = new GradientDrawable();
        r11.setCornerRadius(1000.0f);
        r11.setColor(Color.argb(204, 255, 255, 255));
        r5.setBackground(r11);
        r5.addView(r4, new FrameLayout.LayoutParams(-2, -2, 17));
        r5.setVisibility(8);
        this.f5827c = r5;
        setMinimumWidth(r10);
        setMinimumHeight(r10);
        addView(r5, new FrameLayout.LayoutParams(r10, r10, 17));
        addView(r3, new FrameLayout.LayoutParams(r10, r10, 17));
        setOnClickListener(new uh4(this));
        setClickable(false);
        setVisibility(8);
    }

    public static final void a(gv3 r3, View r4) {
        Intrinsics.h(r3, "this$0");
        if (r3.f5825a.isEnabled() == false) goto L6;
        r3.f5825a.performClick();
        return;
    }

    public final void a(final ju3 r3) {
        Intrinsics.h(r3, "onClose");
        this.f5825a.setOnClickListener(new th4(r3));
        this.f5827c.setVisibility(8);
        this.f5825a.setVisibility(0);
        this.f5825a.setClickable(true);
        this.f5825a.setEnabled(true);
        setClickable(true);
        setVisibility(0);
    }

    public static final void a(Function0 r3, View r4) {
        Intrinsics.h(r3, "$onClose");
        r3.invoke();
    }

    public final void a(int r5) {
        this.f5825a.setVisibility(8);
        this.f5825a.setClickable(false);
        this.f5825a.setEnabled(false);
        setClickable(false);
        TextView r3 = this.f5826b;
        StringCompanionObject r4 = StringCompanionObject.f86636a;
        String r6 = String.format(Locale.getDefault(), TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(r5)}, 1));
        Intrinsics.g(r6, "format(...)");
        r3.setText(r6);
        this.f5827c.setVisibility(0);
        setVisibility(0);
    }
}
