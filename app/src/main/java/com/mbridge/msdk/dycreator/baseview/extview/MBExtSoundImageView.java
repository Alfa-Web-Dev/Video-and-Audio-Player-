package com.mbridge.msdk.dycreator.baseview.extview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.dycreator.baseview.GradientOrientationUtils;
import com.mbridge.msdk.dycreator.baseview.cusview.SoundImageView;
import com.mbridge.msdk.dycreator.engine.b;
import com.mbridge.msdk.dycreator.engine.c;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class MBExtSoundImageView extends SoundImageView {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f53092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f53094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f53095e;

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.baseview.extview.MBExtSoundImageView$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f53096a = null;

        static {
            int[] r3 = new int[c.values().length];
            f53096a = r3;
            r3[c.f53259a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L20
        L56:
            f53096a[c.T.ordinal()] = 2;     // Catch: NoSuchFieldError -> L21
        L40:
            f53096a[c.Q.ordinal()] = 3;     // Catch: NoSuchFieldError -> L22
        L52:
            f53096a[c.W.ordinal()] = 4;     // Catch: NoSuchFieldError -> L23
        L58:
            f53096a[c.Y.ordinal()] = 5;     // Catch: NoSuchFieldError -> L24
        L42:
            f53096a[c.P.ordinal()] = 6;     // Catch: NoSuchFieldError -> L25
        L46:
            f53096a[c.X.ordinal()] = 7;     // Catch: NoSuchFieldError -> L26
        L66:
            f53096a[c.f53274h0.ordinal()] = 8;     // Catch: NoSuchFieldError -> L27
        L36:
            f53096a[c.f53276i0.ordinal()] = 9;     // Catch: NoSuchFieldError -> L28
        L60:
            f53096a[c.f53278j0.ordinal()] = 10;     // Catch: NoSuchFieldError -> L29
        L62:
            f53096a[c.f53280k0.ordinal()] = 11;     // Catch: NoSuchFieldError -> L30
        L48:
            f53096a[c.f53282l0.ordinal()] = 12;     // Catch: NoSuchFieldError -> L31
        L54:
            f53096a[c.f53261b.ordinal()] = 13;     // Catch: NoSuchFieldError -> L32
        L38:
            f53096a[c.f53263c.ordinal()] = 14;     // Catch: NoSuchFieldError -> L33
        L44:
            f53096a[c.U.ordinal()] = 15;     // Catch: NoSuchFieldError -> L34
        L64:
            f53096a[c.f53291r.ordinal()] = 16;     // Catch: NoSuchFieldError -> L35
            return;
        }
    }

    public MBExtSoundImageView(Context r3) {
        super(r3);
    }

    public ViewGroup.LayoutParams generateLayoutParams(Context r11, AttributeSet r12) {
        RelativeLayout.LayoutParams r13 = new RelativeLayout.LayoutParams(-1, -1);
        HashMap<String, c> r3 = b.a().c();
        int r4 = r12.getAttributeCount();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L43;
        c r6 = r3.get(r12.getAttributeName(r5));
        if (r6 == null) goto L42;
        int r7 = AnonymousClass1.f53096a[r6.ordinal()];
        if (r7 != 6) goto L10;
        String r8 = r12.getAttributeValue(r5);
        if (TextUtils.isEmpty(r8) == true) goto L42;
        if (r8.equals("invisible") == false) goto L40;
        setVisibility(4);
        goto L42
    L40:
        if (r8.equalsIgnoreCase("gone") == false) goto L42;
        setVisibility(8);
        goto L42
    L10:
        if (r7 != 13) goto L12;
        String r9 = r12.getAttributeValue(r5);
        if (r9.startsWith("f") == false) goto L27;
    L33:
        r13.width = -1;
        goto L42
    L27:
        if (r9.startsWith(CmcdData.OBJECT_TYPE_MANIFEST) == true) goto L33;
        if (r9.startsWith("wrap") == false) goto L32;
        r13.width = -2;
        goto L42
    L32:
        r13.width = b.a().a(r9);
        goto L42
    L12:
        if (r7 != 14) goto L42;
        String r10 = r12.getAttributeValue(r5);
        if (r10.startsWith("f") == false) goto L17;
    L23:
        r13.height = -1;
        goto L42
    L17:
        if (r10.startsWith(CmcdData.OBJECT_TYPE_MANIFEST) == true) goto L23;
        if (r10.startsWith("wrap") == false) goto L22;
        r13.height = -2;
        goto L42
    L22:
        r13.height = b.a().a(r10);
    L42:
        r5 = r5 + 1;
        goto L3
    L43:
        return r13;
    }

    public void setAttributeSet(AttributeSet r9) {
        HashMap<String, c> r3 = b.a().c();
        int r4 = r9.getAttributeCount();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L72;
        c r6 = r3.get(r9.getAttributeName(r5));
        if (r6 == null) goto L71;
        switch(AnonymousClass1.f53096a[r6.ordinal()]) {
            case 1: goto L68;
            case 2: goto L67;
            case 3: goto L46;
            case 4: goto L41;
            case 5: goto L34;
            case 6: goto L26;
            case 7: goto L15;
            case 8: goto L14;
            case 9: goto L13;
            case 10: goto L12;
            case 11: goto L11;
            case 12: goto L10;
            default: goto L71;
        };
    L10:
        int r7 = b.a().a(r9.getAttributeValue(r5));
        this.f53094d = r7;
        setPadding(this.f53092b, this.f53093c, r7, this.f53095e);
        goto L71
    L11:
        int r8 = b.a().a(r9.getAttributeValue(r5));
        this.f53092b = r8;
        setPadding(r8, this.f53093c, this.f53094d, this.f53095e);
        goto L71
    L12:
        int r10 = b.a().a(r9.getAttributeValue(r5));
        this.f53095e = r10;
        setPadding(this.f53092b, this.f53093c, this.f53094d, r10);
        goto L71
    L13:
        int r11 = b.a().a(r9.getAttributeValue(r5));
        this.f53093c = r11;
        setPadding(this.f53092b, r11, this.f53094d, this.f53095e);
        goto L71
    L14:
        int r12 = b.a().a(r9.getAttributeValue(r5));
        this.f53095e = r12;
        this.f53094d = r12;
        this.f53093c = r12;
        this.f53092b = r12;
        setPadding(r12, r12, r12, r12);
        goto L71
    L15:
        String r13 = r9.getAttributeValue(r5);
        if (TextUtils.isEmpty(r13) == true) goto L71;
        if (r13.equals("fitXY") == false) goto L21;
        setScaleType(ImageView.ScaleType.FIT_XY);
        goto L71
    L21:
        if (r13.equals("centerInside") == false) goto L24;
        setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        goto L71
    L24:
        if (r13.equals("centerCrop") == false) goto L71;
        setScaleType(ImageView.ScaleType.CENTER_CROP);
        goto L71
    L26:
        String r14 = r9.getAttributeValue(r5);
        if (TextUtils.isEmpty(r14) == true) goto L71;
        if (r14.equals("invisible") == false) goto L32;
        setVisibility(4);
        goto L71
    L32:
        if (r14.equalsIgnoreCase("gone") == false) goto L71;
        setVisibility(8);
        goto L71
    L34:
        String r15 = r9.getAttributeValue(r5);
        if (TextUtils.isEmpty(r15) == true) goto L71;
        String r16 = com.mbridge.msdk.dycreator.utils.b.f53322a.get(r15.substring(8));
        if (TextUtils.isEmpty(r16) == true) goto L71;
        setTag(r16);
        goto L71
    L41:
        String r17 = r9.getAttributeValue(r5);
        if (TextUtils.isEmpty(r17) == true) goto L71;
        CharSequence r18 = (String) com.mbridge.msdk.dycreator.utils.b.f53322a.get(r17.substring(8));
        if (TextUtils.isEmpty(r18) == true) goto L71;
        setContentDescription(r18);
        goto L71
    L46:
        String r19 = r9.getAttributeValue(r5);
        if (r19.startsWith("#") == false) goto L64;
        String[] r20 = r19.split("-");     // Catch: Exception -> L50
    L52:
        if (r20 != null) goto L54;
    L56:
        if (r20 != null) goto L58;
    L62:
        setBackgroundColor(b.a().d(r9.getAttributeValue(r5)));
        goto L71
    L58:
        if (r20.length != 3) goto L62;
        GradientDrawable r21 = new GradientDrawable(GradientOrientationUtils.getOrientation(r20[2]), new int[]{Color.parseColor(r20[0]), Color.parseColor(r20[1])});     // Catch: Exception -> L61
        r21.setGradientType(0);     // Catch: Exception -> L61
        setBackground(r21);     // Catch: Exception -> L61
    L61:
        setBackgroundColor(b.a().d(r9.getAttributeValue(r5)));
        goto L71
    L54:
        if (r20.length > 2) goto L56;
        setBackgroundColor(b.a().d(r9.getAttributeValue(r5)));
    L50:
        r20 = null;
        goto L52
    L64:
        if (r19.startsWith("@drawable/") == false) goto L66;
        r19 = r19.substring(10);
    L66:
        setBackgroundResource(getResources().getIdentifier(r19, "drawable", getContext().getPackageName()));
        goto L71
    L67:
        b.a().a(r9.getAttributeValue(r5), this);
        goto L71
    L68:
        String r22 = r9.getAttributeValue(r5);
        if (r22.startsWith("@+id/") == false) goto L71;
        setId(r22.substring(5).hashCode());
    L71:
        r5 = r5 + 1;
        goto L3
    }

    public MBExtSoundImageView(Context r3, AttributeSet r4) {
        super(r3);
        setAttributeSet(r4);     // Catch: Exception -> L5
        setLayoutParams(generateLayoutParams(r3, r4));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        q0.b("MBExtSoundImageView", e.getMessage());
    }

    public MBExtSoundImageView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
    }
}
