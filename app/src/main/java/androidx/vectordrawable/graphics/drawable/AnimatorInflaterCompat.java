package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import androidx.annotation.AnimatorRes;
import androidx.annotation.RestrictTo;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.PathParser;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class AnimatorInflaterCompat {
    private static final boolean DBG_ANIMATOR_INFLATER = false;
    private static final int MAX_NUM_POINTS = 100;
    private static final String TAG = "AnimatorInflater";
    private static final int TOGETHER = 0;
    private static final int VALUE_TYPE_COLOR = 3;
    private static final int VALUE_TYPE_FLOAT = 0;
    private static final int VALUE_TYPE_INT = 1;
    private static final int VALUE_TYPE_PATH = 2;
    private static final int VALUE_TYPE_UNDEFINED = 4;

    private static class PathDataEvaluator implements TypeEvaluator<PathParser.PathDataNode[]> {
        private PathParser.PathDataNode[] mNodeArray;

        PathDataEvaluator() {
        }

        @Override // android.animation.TypeEvaluator
        public /* bridge */ /* synthetic */ PathParser.PathDataNode[] evaluate(float r3, PathParser.PathDataNode[] r4, PathParser.PathDataNode[] r5) {
            return evaluate2(r3, r4, r5);
        }

        PathDataEvaluator(PathParser.PathDataNode[] r3) {
            this.mNodeArray = r3;
        }

        /* JADX INFO: renamed from: evaluate, reason: avoid collision after fix types in other method */
        public PathParser.PathDataNode[] evaluate2(float r5, PathParser.PathDataNode[] r6, PathParser.PathDataNode[] r7) {
            if (PathParser.canMorph(r6, r7) == false) goto L14;
            if (PathParser.canMorph(this.mNodeArray, r6) == true) goto L7;
            this.mNodeArray = PathParser.deepCopyNodes(r6);
        L7:
            int r3 = 0;
        L9:
            if (r3 >= r6.length) goto L12;
            this.mNodeArray[r3].interpolatePathDataNode(r6[r3], r7[r3], r5);
            r3 = r3 + 1;
            goto L9
        L12:
            return this.mNodeArray;
        L14:
            throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
        }
    }

    private AnimatorInflaterCompat() {
    }

    private static Animator createAnimatorFromXml(Context r8, Resources r9, Resources.Theme r10, XmlPullParser r11, float r12) throws XmlPullParserException, IOException {
        return createAnimatorFromXml(r8, r9, r10, r11, Xml.asAttributeSet(r11), null, 0, r12);
    }

    private static Keyframe createNewKeyframe(Keyframe r3, float r4) {
        if (r3.getType() != Float.TYPE) goto L7;
        return Keyframe.ofFloat(r4);
    L7:
        if (r3.getType() != Integer.TYPE) goto L11;
        return Keyframe.ofInt(r4);
    L11:
        return Keyframe.ofObject(r4);
    }

    private static void distributeKeyframes(Keyframe[] r3, float r4, int r5, int r6) {
        float r7 = r4 / ((r6 - r5) + 2);
    L3:
        if (r5 > r6) goto L5;
        r3[r5].setFraction(r3[r5 - 1].getFraction() + r7);
        r5 = r5 + 1;
        goto L3
    }

    private static void dumpKeyframes(Object[] r6, String r7) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.length == 0) goto L20;
        Log.d(TAG, r7);
        int r8 = r6.length;
        int r3 = 0;
    L7:
        if (r3 >= r8) goto L21;
        Keyframe r4 = (Keyframe) r6[r3];
        StringBuilder r5 = new StringBuilder();
        r5.append("Keyframe ");
        r5.append(r3);
        r5.append(": fraction ");
        Object r9 = "null";
        if (r4.getFraction() >= 0.0f) goto L11;
        Object r10 = "null";
    L12:
        r5.append(r10);
        r5.append(", , value : ");
        if (r4.hasValue() == false) goto L15;
        r9 = r4.getValue();
    L15:
        r5.append(r9);
        Log.d(TAG, r5.toString());
        r3 = r3 + 1;
        goto L7
    L11:
        r10 = Float.valueOf(r4.getFraction());
        goto L12
    L21:
        return;
    }

    private static PropertyValuesHolder getPVH(TypedArray r11, int r12, int r13, int r14, String r15) {
        TypedValue r3 = r11.peekValue(r13);
        if (r3 == null) goto L5;
        boolean r4 = true;
    L6:
        if (r4 == false) goto L8;
        int r5 = r3.type;
    L9:
        TypedValue r6 = r11.peekValue(r14);
        if (r6 == null) goto L12;
        boolean r7 = true;
    L13:
        if (r7 == false) goto L15;
        int r8 = r6.type;
    L17:
        if (r12 != 4) goto L26;
        if (r4 == true) goto L20;
    L21:
        if (r7 == true) goto L23;
    L25:
        r12 = 0;
        goto L26
    L23:
        if (isColorType(r8) == false) goto L25;
    L24:
        r12 = 3;
        goto L26
    L20:
        if (isColorType(r5) == true) goto L24;
    L26:
        if (r12 != 0) goto L28;
        boolean r9 = true;
    L29:
        PropertyValuesHolder r10 = null;
        if (r12 != 2) goto L49;
        String r16 = r11.getString(r13);
        String r17 = r11.getString(r14);
        PathParser.PathDataNode[] r18 = PathParser.createNodesFromPathData(r16);
        PathParser.PathDataNode[] r19 = PathParser.createNodesFromPathData(r17);
        if (r18 != null) goto L34;
        if (r19 != null) goto L34;
    L48:
        return null;
    L34:
        if (r18 == null) goto L45;
        PathDataEvaluator r20 = new PathDataEvaluator();
        if (r19 == null) goto L44;
        if (PathParser.canMorph(r18, r19) == false) goto L42;
        return PropertyValuesHolder.ofObject(r15, r20, new Object[]{r18, r19});
    L42:
        throw new InflateException(" Can't morph from " + r16 + " to " + r17);
    L44:
        return PropertyValuesHolder.ofObject(r15, r20, new Object[]{r18});
    L45:
        if (r19 == null) goto L48;
        return PropertyValuesHolder.ofObject(r15, new PathDataEvaluator(), new Object[]{r19});
    L49:
        if (r12 != 3) goto L51;
        ArgbEvaluator r110 = ArgbEvaluator.getInstance();
    L53:
        if (r9 == false) goto L69;
        if (r4 == false) goto L65;
        if (r5 != 5) goto L57;
        float r111 = r11.getDimension(r13, 0.0f);
    L58:
        if (r7 == false) goto L64;
        if (r8 != 5) goto L61;
        float r112 = r11.getDimension(r14, 0.0f);
    L62:
        PropertyValuesHolder r113 = PropertyValuesHolder.ofFloat(r15, new float[]{r111, r112});
    L63:
        r10 = r113;
    L93:
        if (r10 == null) goto L96;
        if (r110 == null) goto L96;
        r10.setEvaluator(r110);
    L96:
        return r10;
    L61:
        r112 = r11.getFloat(r14, 0.0f);
        goto L62
    L64:
        r113 = PropertyValuesHolder.ofFloat(r15, new float[]{r111});
        goto L63
    L57:
        r111 = r11.getFloat(r13, 0.0f);
        goto L58
    L65:
        if (r8 != 5) goto L67;
        float r114 = r11.getDimension(r14, 0.0f);
    L68:
        r113 = PropertyValuesHolder.ofFloat(r15, new float[]{r114});
        goto L63
    L67:
        r114 = r11.getFloat(r14, 0.0f);
        goto L68
    L69:
        if (r4 == false) goto L85;
        if (r5 != 5) goto L73;
        int r115 = (int) r11.getDimension(r13, 0.0f);
    L76:
        if (r7 == false) goto L84;
        if (r8 != 5) goto L80;
        int r116 = (int) r11.getDimension(r14, 0.0f);
    L83:
        r10 = PropertyValuesHolder.ofInt(r15, new int[]{r115, r116});
        goto L93
    L80:
        if (isColorType(r8) == false) goto L82;
        r116 = r11.getColor(r14, 0);
        goto L83
    L82:
        r116 = r11.getInt(r14, 0);
        goto L83
    L84:
        r10 = PropertyValuesHolder.ofInt(r15, new int[]{r115});
        goto L93
    L73:
        if (isColorType(r5) == false) goto L75;
        r115 = r11.getColor(r13, 0);
        goto L76
    L75:
        r115 = r11.getInt(r13, 0);
        goto L76
    L85:
        if (r7 == false) goto L93;
        if (r8 != 5) goto L89;
        int r117 = (int) r11.getDimension(r14, 0.0f);
    L92:
        r10 = PropertyValuesHolder.ofInt(r15, new int[]{r117});
        goto L93
    L89:
        if (isColorType(r8) == false) goto L91;
        r117 = r11.getColor(r14, 0);
        goto L92
    L91:
        r117 = r11.getInt(r14, 0);
        goto L92
    L51:
        r110 = null;
        goto L53
    L28:
        r9 = false;
        goto L29
    L15:
        r8 = 0;
        goto L17
    L12:
        r7 = false;
        goto L13
    L8:
        r5 = 0;
        goto L9
    L5:
        r4 = false;
        goto L6
    }

    private static int inferValueTypeFromValues(TypedArray r3, int r4, int r5) {
        TypedValue r6 = r3.peekValue(r4);
        boolean r7 = true;
        if (r6 == null) goto L5;
        boolean r8 = true;
    L6:
        if (r8 == false) goto L8;
        int r9 = r6.type;
    L9:
        TypedValue r10 = r3.peekValue(r5);
        if (r10 != null) goto L13;
        r7 = false;
    L13:
        if (r7 == false) goto L15;
        int r11 = r10.type;
    L16:
        if (r8 == true) goto L18;
    L19:
        if (r7 == true) goto L21;
    L24:
        return 0;
    L21:
        if (isColorType(r11) == false) goto L24;
        return 3;
    L18:
        if (isColorType(r9) == false) goto L19;
        return 3;
    L15:
        r11 = 0;
        goto L16
    L8:
        r9 = 0;
        goto L9
    L5:
        r8 = false;
        goto L6
    }

    private static int inferValueTypeOfKeyframe(Resources r3, Resources.Theme r4, AttributeSet r5, XmlPullParser r6) {
        TypedArray r7 = TypedArrayUtils.obtainAttributes(r3, r4, r5, AndroidResources.STYLEABLE_KEYFRAME);
        int r8 = 0;
        TypedValue r9 = TypedArrayUtils.peekNamedValue(r7, r6, "value", 0);
        if (r9 != null) goto L5;
    L7:
        r7.recycle();
        return r8;
    L5:
        if (isColorType(r9.type) == false) goto L7;
        r8 = 3;
        goto L7
    }

    private static boolean isColorType(int r3) {
        if (r3 >= 28) goto L5;
        return false;
    L5:
        if (r3 > 31) goto L10;
        return true;
    L10:
        return false;
    }

    public static Animator loadAnimator(Context r3, @AnimatorRes int r4) throws Resources.NotFoundException {
        return AnimatorInflater.loadAnimator(r3, r4);
    }

    private static Keyframe loadKeyframe(Context r6, Resources r7, Resources.Theme r8, AttributeSet r9, int r10, XmlPullParser r11) throws XmlPullParserException, IOException {
        TypedArray r12 = TypedArrayUtils.obtainAttributes(r7, r8, r9, AndroidResources.STYLEABLE_KEYFRAME);
        float r13 = TypedArrayUtils.getNamedFloat(r12, r11, "fraction", 3, -1.0f);
        TypedValue r3 = TypedArrayUtils.peekNamedValue(r12, r11, "value", 0);
        if (r3 == null) goto L5;
        boolean r4 = true;
    L7:
        if (r10 != 4) goto L13;
        if (r4 == true) goto L10;
    L12:
        r10 = 0;
        goto L13
    L10:
        if (isColorType(r3.type) == false) goto L12;
        r10 = 3;
    L13:
        if (r4 == false) goto L20;
        if (r10 == 0) goto L19;
        if (r10 == 1) goto L18;
        if (r10 == 3) goto L18;
        Keyframe r14 = null;
    L23:
        int r15 = TypedArrayUtils.getNamedResourceId(r12, r11, "interpolator", 1, 0);
        if (r15 <= 0) goto L26;
        r14.setInterpolator(AnimationUtilsCompat.loadInterpolator(r6, r15));
    L26:
        r12.recycle();
        return r14;
    L18:
        r14 = Keyframe.ofInt(r13, TypedArrayUtils.getNamedInt(r12, r11, "value", 0, 0));
        goto L23
    L19:
        r14 = Keyframe.ofFloat(r13, TypedArrayUtils.getNamedFloat(r12, r11, "value", 0, 0.0f));
        goto L23
    L20:
        if (r10 != 0) goto L22;
        r14 = Keyframe.ofFloat(r13);
        goto L23
    L22:
        r14 = Keyframe.ofInt(r13);
        goto L23
    L5:
        r4 = false;
        goto L7
    }

    private static ObjectAnimator loadObjectAnimator(Context r7, Resources r8, Resources.Theme r9, AttributeSet r10, float r11, XmlPullParser r12) throws Resources.NotFoundException {
        ObjectAnimator r4 = new ObjectAnimator();
        loadAnimator(r7, r8, r9, r10, r4, r11, r12);
        return r4;
    }

    private static PropertyValuesHolder loadPvh(Context r9, Resources r10, Resources.Theme r11, XmlPullParser r12, String r13, int r14) throws XmlPullParserException, IOException {
        ArrayList r3 = null;
    L3:
        int r4 = r12.next();
        if (r4 == 3) goto L20;
        if (r4 == 1) goto L20;
        if (r12.getName().equals("keyframe") == true) goto L10;
        Context r5 = r9;
        Resources.Theme r6 = r11;
        XmlPullParser r7 = r12;
    L19:
        r9 = r5;
        r11 = r6;
        r12 = r7;
        goto L3
    L10:
        if (r14 != 4) goto L12;
        r14 = inferValueTypeOfKeyframe(r10, r11, Xml.asAttributeSet(r12), r12);
    L12:
        int r8 = r14;
        r5 = r9;
        r6 = r11;
        r7 = r12;
        Keyframe r15 = loadKeyframe(r5, r10, r6, Xml.asAttributeSet(r12), r8, r7);
        if (r15 == null) goto L17;
        if (r3 != null) goto L16;
        r3 = new ArrayList();
    L16:
        r3.add(r15);
    L17:
        r7.next();
        r14 = r8;
    L20:
        if (r3 == null) goto L56;
        int r16 = r3.size();
        if (r16 <= 0) goto L56;
        int r17 = 0;
        Keyframe r18 = (Keyframe) r3.get(0);
        Keyframe r19 = (Keyframe) r3.get(r16 - 1);
        float r20 = r19.getFraction();
        if (r20 < 1.0f) goto L26;
    L29:
        float r110 = r18.getFraction();
        if (r110 != 0.0f) goto L32;
    L35:
        Keyframe[] r111 = new Keyframe[r16];
        r3.toArray(r111);
    L36:
        if (r17 >= r16) goto L52;
        Keyframe r112 = r111[r17];
        if (r112.getFraction() >= 0.0f) goto L51;
        if (r17 != 0) goto L41;
        r112.setFraction(0.0f);
        goto L51
    L41:
        int r21 = r16 - 1;
        if (r17 != r21) goto L44;
        r112.setFraction(1.0f);
        goto L51
    L44:
        int r113 = r17 + 1;
        int r22 = r17;
    L45:
        if (r113 >= r21) goto L50;
        if (r111[r113].getFraction() >= 0.0f) goto L50;
        r22 = r113;
        r113 = r113 + 1;
    L50:
        distributeKeyframes(r111, r111[r22 + 1].getFraction() - r111[r17 - 1].getFraction(), r17, r22);
    L51:
        r17 = r17 + 1;
        goto L36
    L52:
        PropertyValuesHolder r23 = PropertyValuesHolder.ofKeyframe(r13, r111);
        if (r14 != 3) goto L55;
        r23.setEvaluator(ArgbEvaluator.getInstance());
    L55:
        return r23;
    L32:
        if (r110 >= 0.0f) goto L34;
        r18.setFraction(0.0f);
        goto L35
    L34:
        r3.add(0, createNewKeyframe(r18, 0.0f));
        r16 = r16 + 1;
        goto L35
    L26:
        if (r20 >= 0.0f) goto L28;
        r19.setFraction(1.0f);
        goto L29
    L28:
        r3.add(r3.size(), createNewKeyframe(r19, 1.0f));
        r16 = r16 + 1;
    L56:
        return null;
    }

    private static PropertyValuesHolder[] loadValues(Context r13, Resources r14, Resources.Theme r15, XmlPullParser r16, AttributeSet r17) throws XmlPullParserException, IOException {
        XmlPullParser r3 = r16;
        ArrayList r7 = null;
    L3:
        int r4 = r3.getEventType();
        int r8 = 0;
        if (r4 == 3) goto L22;
        if (r4 == 1) goto L22;
        if (r4 != 2) goto L9;
        if (r3.getName().equals("propertyValuesHolder") == false) goto L21;
        TypedArray r11 = TypedArrayUtils.obtainAttributes(r14, r15, r17, AndroidResources.STYLEABLE_PROPERTY_VALUES_HOLDER);
        String r5 = TypedArrayUtils.getNamedString(r11, r3, "propertyName", 3);
        int r6 = TypedArrayUtils.getNamedInt(r11, r3, "valueType", 2, 4);
        PropertyValuesHolder r12 = loadPvh(r13, r14, r15, r3, r5, r6);
        if (r12 != null) goto L15;
        r12 = getPVH(r11, r6, 0, 1, r5);
    L15:
        if (r12 == null) goto L19;
        if (r7 != null) goto L18;
        r7 = new ArrayList();
    L18:
        r7.add(r12);
    L19:
        r11.recycle();
    L21:
        r16.next();
        r3 = r16;
        goto L3
    L9:
        r3.next();
    L22:
        if (r7 == null) goto L27;
        int r18 = r7.size();
        PropertyValuesHolder[] r19 = new PropertyValuesHolder[r18];
    L24:
        if (r8 >= r18) goto L26;
        r19[r8] = (PropertyValuesHolder) r7.get(r8);
        r8 = r8 + 1;
        goto L24
    L26:
        return r19;
    L27:
        return null;
    }

    private static void parseAnimatorFromTypeArray(ValueAnimator r11, TypedArray r12, TypedArray r13, float r14, XmlPullParser r15) {
        long r3 = TypedArrayUtils.getNamedInt(r12, r15, TypedValues.TransitionType.S_DURATION, 1, 300);
        long r4 = TypedArrayUtils.getNamedInt(r12, r15, "startOffset", 2, 0);
        int r6 = TypedArrayUtils.getNamedInt(r12, r15, "valueType", 7, 4);
        if (TypedArrayUtils.hasAttribute(r15, "valueFrom") == true) goto L5;
    L12:
        r11.setDuration(r3);
        r11.setStartDelay(r4);
        r11.setRepeatCount(TypedArrayUtils.getNamedInt(r12, r15, "repeatCount", 3, 0));
        r11.setRepeatMode(TypedArrayUtils.getNamedInt(r12, r15, "repeatMode", 4, 1));
        if (r13 == null) goto L16;
        setupObjectAnimator(r11, r13, r6, r14, r15);
        return;
    L16:
        return;
    L5:
        if (TypedArrayUtils.hasAttribute(r15, "valueTo") == false) goto L12;
        if (r6 != 4) goto L9;
        r6 = inferValueTypeFromValues(r12, 5, 6);
    L9:
        PropertyValuesHolder r7 = getPVH(r12, r6, 5, 6, "");
        if (r7 == null) goto L12;
        r11.setValues(new PropertyValuesHolder[]{r7});
        goto L12
    }

    private static void setupObjectAnimator(ValueAnimator r5, TypedArray r6, int r7, float r8, XmlPullParser r9) {
        ObjectAnimator r10 = (ObjectAnimator) r5;
        String r3 = TypedArrayUtils.getNamedString(r6, r9, "pathData", 1);
        if (r3 == null) goto L14;
        String r4 = TypedArrayUtils.getNamedString(r6, r9, "propertyXName", 2);
        String r11 = TypedArrayUtils.getNamedString(r6, r9, "propertyYName", 3);
        if (r7 != 2) goto L7;
    L7:
        if (r4 != null) goto L12;
        if (r11 != null) goto L12;
        throw new InflateException(r6.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
    L12:
        setupPathMotion(PathParser.createPathFromPathData(r3), r10, r8 * 0.5f, r4, r11);
        return;
    L14:
        r10.setPropertyName(TypedArrayUtils.getNamedString(r6, r9, "propertyName", 0));
    }

    private static void setupPathMotion(Path r18, ObjectAnimator r19, float r20, String r21, String r22) {
        char r5 = 0;
        PathMeasure r4 = new PathMeasure(r18, false);
        ArrayList r6 = new ArrayList();
        float r7 = 0.0f;
        r6.add(Float.valueOf(0.0f));
        float r8 = 0.0f;
    L3:
        r8 = r8 + r4.getLength();
        r6.add(Float.valueOf(r8));
        if (r4.nextContour() == true) goto L3;
        PathMeasure r9 = new PathMeasure(r18, false);
        int r3 = Math.min(100, ((int) (r8 / r20)) + 1);
        float[] r10 = new float[r3];
        float[] r11 = new float[r3];
        float[] r12 = new float[2];
        float r13 = r8 / (r3 - 1);
        int r14 = 0;
        int r15 = 0;
    L6:
        PropertyValuesHolder r16 = null;
        if (r14 >= r3) goto L14;
        char r17 = r5;
        r9.getPosTan(r7 - ((Float) r6.get(r15)).floatValue(), r12, null);
        r10[r14] = r12[r17];
        r11[r14] = r12[1];
        r7 = r7 + r13;
        int r23 = r15 + 1;
        if (r23 >= r6.size()) goto L13;
        if (r7 <= ((Float) r6.get(r23)).floatValue()) goto L13;
        r9.nextContour();
        r15 = r23;
    L13:
        r14 = r14 + 1;
        r5 = r17;
        goto L6
    L14:
        if (r21 == null) goto L16;
        PropertyValuesHolder r24 = PropertyValuesHolder.ofFloat(r21, r10);
    L17:
        if (r22 == null) goto L19;
        r16 = PropertyValuesHolder.ofFloat(r22, r11);
    L19:
        if (r24 != null) goto L22;
        r19.setValues(new PropertyValuesHolder[]{r16});
        return;
    L22:
        if (r16 != null) goto L25;
        r19.setValues(new PropertyValuesHolder[]{r24});
        return;
    L25:
        r19.setValues(new PropertyValuesHolder[]{r24, r16});
        return;
    L16:
        r24 = null;
        goto L17
    }

    private static Animator createAnimatorFromXml(Context r13, Resources r14, Resources.Theme r15, XmlPullParser r16, AttributeSet r17, AnimatorSet r18, int r19, float r20) throws XmlPullParserException, IOException {
        int r9 = r16.getDepth();
        Animator r6 = null;
        ArrayList r10 = null;
    L3:
        int r3 = r16.next();
        int r11 = 0;
        if (r3 != 3) goto L8;
        if (r16.getDepth() > r9) goto L8;
    L36:
        if (r18 == null) goto L46;
        if (r10 == null) goto L46;
        Animator[] r110 = new Animator[r10.size()];
        Iterator r111 = r10.iterator();
    L40:
        if (r111.hasNext() == false) goto L42;
        r110[r11] = (Animator) r111.next();
        r11 = r11 + 1;
        goto L40
    L42:
        if (r19 != 0) goto L45;
        r18.playTogether(r110);
        return r6;
    L45:
        r18.playSequentially(r110);
    L46:
        return r6;
    L8:
        if (r3 == 1) goto L36;
        if (r3 != 2) goto L3;
        String r12 = r16.getName();
        if (r12.equals("objectAnimator") == false) goto L16;
        r6 = loadObjectAnimator(r13, r14, r15, r17, r20, r16);
    L29:
        if (r18 == null) goto L3;
        if (r11 != 0) goto L3;
        if (r10 != null) goto L33;
        r10 = new ArrayList();
    L33:
        r10.add(r6);
        goto L3
    L16:
        if (r12.equals("animator") == false) goto L19;
        r6 = loadAnimator(r13, r14, r15, r17, null, r20, r16);
        goto L29
    L19:
        if (r12.equals("set") == false) goto L22;
        AnimatorSet r5 = new AnimatorSet();
        TypedArray r112 = TypedArrayUtils.obtainAttributes(r14, r15, r17, AndroidResources.STYLEABLE_ANIMATOR_SET);
        createAnimatorFromXml(r13, r14, r15, r16, r17, r5, TypedArrayUtils.getNamedInt(r112, r16, "ordering", 0, 0), r20);
        r112.recycle();
        r6 = r5;
        goto L29
    L22:
        if (r12.equals("propertyValuesHolder") == false) goto L35;
        PropertyValuesHolder[] r4 = loadValues(r13, r14, r15, r16, Xml.asAttributeSet(r16));
        if (r4 != null) goto L26;
    L28:
        r11 = 1;
        goto L29
    L26:
        if ((r6 instanceof ValueAnimator) == false) goto L28;
        ((ValueAnimator) r6).setValues(r4);
        goto L28
    L35:
        throw new RuntimeException("Unknown animator name: " + r16.getName());
    }

    public static Animator loadAnimator(Context r3, Resources r4, Resources.Theme r5, @AnimatorRes int r6) throws Resources.NotFoundException {
        return loadAnimator(r3, r4, r5, r6, 1.0f);
    }

    public static Animator loadAnimator(Context r3, Resources r4, Resources.Theme r5, @AnimatorRes int r6, float r7) throws Resources.NotFoundException {
        XmlResourceParser r8 = null;
        r8 = r4.getAnimation(r6);     // Catch: Throwable -> L7 IOException -> L9 XmlPullParserException -> L11
        Animator r9 = createAnimatorFromXml(r3, r4, r5, r8, r7);     // Catch: Throwable -> L7 IOException -> L9 XmlPullParserException -> L11
        if (r8 == null) goto L6;
        r8.close();
    L6:
        return r9;
    L7:
        th = move-exception;
        if (r8 == null) goto L19;
        r8.close();
    L19:
        throw th;
    L9:
        e = move-exception;
        Resources.NotFoundException r10 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(r6));     // Catch: Throwable -> L7
        r10.initCause(e);     // Catch: Throwable -> L7
        throw r10;     // Catch: Throwable -> L7
    L11:
        e = move-exception;
        Resources.NotFoundException r11 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(r6));     // Catch: Throwable -> L7
        r11.initCause(e);     // Catch: Throwable -> L7
        throw r11;     // Catch: Throwable -> L7
    }

    private static ValueAnimator loadAnimator(Context r3, Resources r4, Resources.Theme r5, AttributeSet r6, ValueAnimator r7, float r8, XmlPullParser r9) throws Resources.NotFoundException {
        TypedArray r10 = TypedArrayUtils.obtainAttributes(r4, r5, r6, AndroidResources.STYLEABLE_ANIMATOR);
        TypedArray r11 = TypedArrayUtils.obtainAttributes(r4, r5, r6, AndroidResources.STYLEABLE_PROPERTY_ANIMATOR);
        if (r7 != null) goto L5;
        r7 = new ValueAnimator();
    L5:
        parseAnimatorFromTypeArray(r7, r10, r11, r8, r9);
        int r12 = TypedArrayUtils.getNamedResourceId(r10, r9, "interpolator", 0, 0);
        if (r12 <= 0) goto L8;
        r7.setInterpolator(AnimationUtilsCompat.loadInterpolator(r3, r12));
    L8:
        r10.recycle();
        if (r11 == null) goto L11;
        r11.recycle();
    L11:
        return r7;
    }
}
