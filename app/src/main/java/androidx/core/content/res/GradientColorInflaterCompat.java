package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
final class GradientColorInflaterCompat {
    private static final int TILE_MODE_CLAMP = 0;
    private static final int TILE_MODE_MIRROR = 2;
    private static final int TILE_MODE_REPEAT = 1;

    static final class ColorStops {
        final int[] mColors;
        final float[] mOffsets;

        ColorStops(@NonNull List<Integer> r5, @NonNull List<Float> r6) {
            int r3 = r5.size();
            this.mColors = new int[r3];
            this.mOffsets = new float[r3];
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L5;
            this.mColors[r4] = r5.get(r4).intValue();
            this.mOffsets[r4] = r6.get(r4).floatValue();
            r4 = r4 + 1;
            goto L3
        }

        ColorStops(@ColorInt int r3, @ColorInt int r4) {
            this.mColors = new int[]{r3, r4};
            this.mOffsets = new float[]{0.0f, 1.0f};
        }

        ColorStops(@ColorInt int r3, @ColorInt int r4, @ColorInt int r5) {
            this.mColors = new int[]{r3, r4, r5};
            this.mOffsets = new float[]{0.0f, 0.5f, 1.0f};
        }
    }

    private GradientColorInflaterCompat() {
    }

    private static ColorStops checkColors(@Nullable ColorStops r3, @ColorInt int r4, @ColorInt int r5, boolean r6, @ColorInt int r7) {
        if (r3 == null) goto L4;
        return r3;
    L4:
        if (r6 == false) goto L8;
        return new ColorStops(r4, r7, r5);
    L8:
        return new ColorStops(r4, r5);
    }

    static Shader createFromXml(@NonNull Resources r4, @NonNull XmlPullParser r5, @Nullable Resources.Theme r6) throws XmlPullParserException, IOException {
        AttributeSet r3 = Xml.asAttributeSet(r5);
    L3:
        int r7 = r5.next();
        if (r7 == 2) goto L8;
        if (r7 != 1) goto L3;
    L8:
        if (r7 != 2) goto L12;
        return createFromXmlInner(r4, r5, r3, r6);
    L12:
        throw new XmlPullParserException("No start tag found");
    }

    static Shader createFromXmlInner(@NonNull Resources r20, @NonNull XmlPullParser r21, @NonNull AttributeSet r22, @Nullable Resources.Theme r23) throws IOException, XmlPullParserException {
        String r3 = r21.getName();
        if (r3.equals("gradient") == false) goto L19;
        TypedArray r4 = TypedArrayUtils.obtainAttributes(r20, r23, r22, R.styleable.GradientColor);
        float r9 = TypedArrayUtils.getNamedFloat(r4, r21, "startX", R.styleable.GradientColor_android_startX, 0.0f);
        float r10 = TypedArrayUtils.getNamedFloat(r4, r21, "startY", R.styleable.GradientColor_android_startY, 0.0f);
        float r11 = TypedArrayUtils.getNamedFloat(r4, r21, "endX", R.styleable.GradientColor_android_endX, 0.0f);
        float r12 = TypedArrayUtils.getNamedFloat(r4, r21, "endY", R.styleable.GradientColor_android_endY, 0.0f);
        float r14 = TypedArrayUtils.getNamedFloat(r4, r21, "centerX", R.styleable.GradientColor_android_centerX, 0.0f);
        float r15 = TypedArrayUtils.getNamedFloat(r4, r21, "centerY", R.styleable.GradientColor_android_centerY, 0.0f);
        int r5 = TypedArrayUtils.getNamedInt(r4, r21, "type", R.styleable.GradientColor_android_type, 0);
        int r6 = TypedArrayUtils.getNamedColor(r4, r21, "startColor", R.styleable.GradientColor_android_startColor, 0);
        boolean r7 = TypedArrayUtils.hasAttribute(r21, "centerColor");
        int r8 = TypedArrayUtils.getNamedColor(r4, r21, "centerColor", R.styleable.GradientColor_android_centerColor, 0);
        int r13 = TypedArrayUtils.getNamedColor(r4, r21, "endColor", R.styleable.GradientColor_android_endColor, 0);
        int r16 = TypedArrayUtils.getNamedInt(r4, r21, "tileMode", R.styleable.GradientColor_android_tileMode, 0);
        float r17 = TypedArrayUtils.getNamedFloat(r4, r21, "gradientRadius", R.styleable.GradientColor_android_gradientRadius, 0.0f);
        r4.recycle();
        ColorStops r18 = checkColors(inflateChildElements(r20, r21, r22, r23), r6, r13, r7, r8);
        if (r5 == 1) goto L13;
        if (r5 == 2) goto L11;
        return new LinearGradient(r9, r10, r11, r12, r18.mColors, r18.mOffsets, parseTileMode(r16));
    L11:
        return new SweepGradient(r14, r15, r18.mColors, r18.mOffsets);
    L13:
        if (r17 <= 0.0f) goto L17;
        return new RadialGradient(r14, r15, r17, r18.mColors, r18.mOffsets, parseTileMode(r16));
    L17:
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    L19:
        throw new XmlPullParserException(r21.getPositionDescription() + ": invalid gradient color tag " + r3);
    }

    private static ColorStops inflateChildElements(@NonNull Resources r8, @NonNull XmlPullParser r9, @NonNull AttributeSet r10, @Nullable Resources.Theme r11) throws XmlPullParserException, IOException {
        int r3 = r9.getDepth() + 1;
        ArrayList r4 = new ArrayList(20);
        ArrayList r5 = new ArrayList(20);
    L3:
        int r6 = r9.next();
        if (r6 == 1) goto L23;
        int r7 = r9.getDepth();
        if (r7 >= r3) goto L10;
        if (r6 == 3) goto L23;
    L10:
        if (r6 != 2) goto L3;
        if (r7 > r3) goto L3;
        if (r9.getName().equals("item") == false) goto L3;
        TypedArray r12 = TypedArrayUtils.obtainAttributes(r8, r11, r10, R.styleable.GradientColorItem);
        boolean r13 = r12.hasValue(R.styleable.GradientColorItem_android_color);
        boolean r14 = r12.hasValue(R.styleable.GradientColorItem_android_offset);
        if (r13 == false) goto L21;
        if (r14 == false) goto L21;
        int r15 = r12.getColor(R.styleable.GradientColorItem_android_color, 0);
        float r16 = r12.getFloat(R.styleable.GradientColorItem_android_offset, 0.0f);
        r12.recycle();
        r5.add(Integer.valueOf(r15));
        r4.add(Float.valueOf(r16));
    L21:
        throw new XmlPullParserException(r9.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
    L23:
        if (r5.size() > 0) goto L25;
        return null;
    L25:
        return new ColorStops(r5, r4);
    }

    private static Shader.TileMode parseTileMode(int r3) {
        if (r3 == 1) goto L11;
        if (r3 == 2) goto L9;
        return Shader.TileMode.CLAMP;
    L9:
        return Shader.TileMode.MIRROR;
    L11:
        return Shader.TileMode.REPEAT;
    }
}
