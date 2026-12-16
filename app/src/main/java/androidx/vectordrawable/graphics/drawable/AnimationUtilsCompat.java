package androidx.vectordrawable.graphics.drawable;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.CycleInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import androidx.annotation.RestrictTo;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class AnimationUtilsCompat {
    private AnimationUtilsCompat() {
    }

    private static Interpolator createInterpolatorFromXml(Context r3, Resources r4, Resources.Theme r5, XmlPullParser r6) throws XmlPullParserException, IOException {
        int r7 = r6.getDepth();
        Interpolator r8 = null;
    L3:
        int r9 = r6.next();
        if (r9 != 3) goto L8;
        if (r6.getDepth() > r7) goto L8;
    L45:
        return r8;
    L8:
        if (r9 == 1) goto L45;
        if (r9 != 2) goto L3;
        AttributeSet r10 = Xml.asAttributeSet(r6);
        String r11 = r6.getName();
        if (r11.equals("linearInterpolator") == true) goto L14;
        if (r11.equals("accelerateInterpolator") == true) goto L17;
        if (r11.equals("decelerateInterpolator") == true) goto L21;
        if (r11.equals("accelerateDecelerateInterpolator") == false) goto L26;
        r8 = new AccelerateDecelerateInterpolator();
        goto L3
    L26:
        if (r11.equals("cycleInterpolator") == true) goto L27;
        if (r11.equals("anticipateInterpolator") == true) goto L30;
        if (r11.equals("overshootInterpolator") == true) goto L33;
        if (r11.equals("anticipateOvershootInterpolator") == true) goto L36;
        if (r11.equals("bounceInterpolator") == false) goto L41;
        r8 = new BounceInterpolator();
        goto L3
    L41:
        if (r11.equals("pathInterpolator") == false) goto L44;
        Interpolator r12 = new PathInterpolatorCompat(r3, r10, r6);
    L18:
        r8 = r12;
        goto L3
    L44:
        throw new RuntimeException("Unknown interpolator name: " + r6.getName());
    L36:
        r12 = new AnticipateOvershootInterpolator(r3, r10);
        goto L18
    L33:
        r12 = new OvershootInterpolator(r3, r10);
        goto L18
    L30:
        r12 = new AnticipateInterpolator(r3, r10);
        goto L18
    L27:
        r12 = new CycleInterpolator(r3, r10);
        goto L18
    L21:
        r12 = new DecelerateInterpolator(r3, r10);
        goto L18
    L17:
        r12 = new AccelerateInterpolator(r3, r10);
        goto L18
    L14:
        r8 = new LinearInterpolator();
        goto L3
    }

    public static Interpolator loadInterpolator(Context r3, int r4) throws Resources.NotFoundException {
        return AnimationUtils.loadInterpolator(r3, r4);
    }
}
