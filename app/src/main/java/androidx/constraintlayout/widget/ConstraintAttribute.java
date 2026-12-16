package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import androidx.core.view.ViewCompat;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintAttribute {
    private static final boolean DEBUG = false;
    private static final String TAG = "TransitionLayout";
    boolean mBooleanValue;
    private int mColorValue;
    private float mFloatValue;
    private int mIntegerValue;
    private boolean mMethod;
    String mName;
    private String mStringValue;
    private AttributeType mType;

    public static final enum AttributeType extends Enum<AttributeType> {
        private static final /* synthetic */ AttributeType[] $VALUES = null;
        public static final AttributeType BOOLEAN_TYPE = null;
        public static final AttributeType COLOR_DRAWABLE_TYPE = null;
        public static final AttributeType COLOR_TYPE = null;
        public static final AttributeType DIMENSION_TYPE = null;
        public static final AttributeType FLOAT_TYPE = null;
        public static final AttributeType INT_TYPE = null;
        public static final AttributeType REFERENCE_TYPE = null;
        public static final AttributeType STRING_TYPE = null;

        private static /* synthetic */ AttributeType[] $values() {
            return new AttributeType[]{INT_TYPE, FLOAT_TYPE, COLOR_TYPE, COLOR_DRAWABLE_TYPE, STRING_TYPE, BOOLEAN_TYPE, DIMENSION_TYPE, REFERENCE_TYPE};
        }

        static {
            INT_TYPE = new AttributeType("INT_TYPE", 0);
            FLOAT_TYPE = new AttributeType("FLOAT_TYPE", 1);
            COLOR_TYPE = new AttributeType("COLOR_TYPE", 2);
            COLOR_DRAWABLE_TYPE = new AttributeType("COLOR_DRAWABLE_TYPE", 3);
            STRING_TYPE = new AttributeType("STRING_TYPE", 4);
            BOOLEAN_TYPE = new AttributeType("BOOLEAN_TYPE", 5);
            DIMENSION_TYPE = new AttributeType("DIMENSION_TYPE", 6);
            REFERENCE_TYPE = new AttributeType("REFERENCE_TYPE", 7);
            $VALUES = $values();
        }

        private AttributeType(String r3, int r4) {
            super(r3, r4);
        }

        public static AttributeType valueOf(String r3) {
            return (AttributeType) Enum.valueOf(AttributeType.class, r3);
        }

        public static AttributeType[] values() {
            return (AttributeType[]) $VALUES.clone();
        }
    }

    public ConstraintAttribute(String r3, AttributeType r4) {
        this.mMethod = false;
        this.mName = r3;
        this.mType = r4;
    }

    private static int clamp(int r3) {
        int r4 = (r3 & (~(r3 >> 31))) - 255;
        return (r4 & (r4 >> 31)) + 255;
    }

    public static HashMap<String, ConstraintAttribute> extractAttributes(HashMap<String, ConstraintAttribute> r10, View r11) {
        HashMap<String, ConstraintAttribute> r3 = new HashMap();
        Class<?> r4 = r11.getClass();
        Iterator<String> r5 = r10.keySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L20;
        String r6 = r5.next();
        ConstraintAttribute r7 = r10.get(r6);
    L7:
        if (r6.equals("BackgroundColor") == true) goto L8;
        r3.put(r6, new ConstraintAttribute(r7, r4.getMethod("getMap" + r6, null).invoke(r11, null)));     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13
        goto L4
    L8:
        r3.put(r6, new ConstraintAttribute(r7, Integer.valueOf(((ColorDrawable) r11.getBackground()).getColor())));     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13
    L11:
        e = move-exception;
        Log.e(TAG, " Custom Attribute \"" + r6 + "\" not found on " + r4.getName(), e);
    L13:
        e = move-exception;
        Log.e(TAG, r4.getName() + " must have a method " + r6, e);
    L9:
        e = move-exception;
        Log.e(TAG, " Custom Attribute \"" + r6 + "\" not found on " + r4.getName(), e);
        goto L4
    L20:
        return r3;
    }

    public static void parse(Context r12, XmlPullParser r13, HashMap<String, ConstraintAttribute> r14) {
        TypedArray r15 = r12.obtainStyledAttributes(Xml.asAttributeSet(r13), R.styleable.CustomAttribute);
        int r3 = r15.getIndexCount();
        String r4 = null;
        Object r5 = null;
        AttributeType r6 = null;
        int r7 = 0;
        boolean r8 = false;
    L3:
        if (r7 >= r3) goto L46;
        int r9 = r15.getIndex(r7);
        if (r9 != R.styleable.CustomAttribute_attributeName) goto L12;
        r4 = r15.getString(r9);
        if (r4 == null) goto L45;
        if (r4.length() <= 0) goto L45;
        r4 = Character.toUpperCase(r4.charAt(0)) + r4.substring(1);
    L45:
        r7 = r7 + 1;
        goto L3
    L12:
        if (r9 != R.styleable.CustomAttribute_methodName) goto L15;
        r4 = r15.getString(r9);
        r8 = true;
        goto L45
    L15:
        if (r9 != R.styleable.CustomAttribute_customBoolean) goto L18;
        r5 = Boolean.valueOf(r15.getBoolean(r9, false));
        r6 = AttributeType.BOOLEAN_TYPE;
        goto L45
    L18:
        if (r9 != R.styleable.CustomAttribute_customColorValue) goto L22;
        AttributeType r10 = AttributeType.COLOR_TYPE;
        Object r11 = Integer.valueOf(r15.getColor(r9, 0));
    L20:
        Object r16 = r11;
        r6 = r10;
        r5 = r16;
        goto L45
    L22:
        if (r9 != R.styleable.CustomAttribute_customColorDrawableValue) goto L25;
        r10 = AttributeType.COLOR_DRAWABLE_TYPE;
        r11 = Integer.valueOf(r15.getColor(r9, 0));
        goto L20
    L25:
        if (r9 != R.styleable.CustomAttribute_customPixelDimension) goto L28;
        r10 = AttributeType.DIMENSION_TYPE;
        r11 = Float.valueOf(TypedValue.applyDimension(1, r15.getDimension(r9, 0.0f), r12.getResources().getDisplayMetrics()));
        goto L20
    L28:
        if (r9 != R.styleable.CustomAttribute_customDimension) goto L31;
        r10 = AttributeType.DIMENSION_TYPE;
        r11 = Float.valueOf(r15.getDimension(r9, 0.0f));
        goto L20
    L31:
        if (r9 != R.styleable.CustomAttribute_customFloatValue) goto L34;
        r10 = AttributeType.FLOAT_TYPE;
        r11 = Float.valueOf(r15.getFloat(r9, Float.NaN));
        goto L20
    L34:
        if (r9 != R.styleable.CustomAttribute_customIntegerValue) goto L37;
        r10 = AttributeType.INT_TYPE;
        r11 = Integer.valueOf(r15.getInteger(r9, -1));
        goto L20
    L37:
        if (r9 != R.styleable.CustomAttribute_customStringValue) goto L40;
        r10 = AttributeType.STRING_TYPE;
        r11 = r15.getString(r9);
        goto L20
    L40:
        if (r9 != R.styleable.CustomAttribute_customReference) goto L45;
        r10 = AttributeType.REFERENCE_TYPE;
        int r17 = r15.getResourceId(r9, -1);
        if (r17 != (-1)) goto L44;
        r17 = r15.getInt(r9, -1);
    L44:
        r11 = Integer.valueOf(r17);
        goto L20
    L46:
        if (r4 == null) goto L49;
        if (r5 == null) goto L49;
        r14.put(r4, new ConstraintAttribute(r4, r6, r5, r8));
    L49:
        r15.recycle();
    }

    public static void setAttributes(View r11, HashMap<String, ConstraintAttribute> r12) {
        Class<?> r3 = r11.getClass();
        Iterator<String> r4 = r12.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L31;
        String r5 = r4.next();
        ConstraintAttribute r6 = r12.get(r5);
        if (r6.mMethod == true) goto L8;
        String r7 = "set" + r5;
    L32:
        int r8 = r6.mType.ordinal();     // Catch: InvocationTargetException -> L14 IllegalAccessException -> L16 NoSuchMethodException -> L18
    L10:
        Class r9 = Float.TYPE;
        Class r10 = Integer.TYPE;
        switch(r8) {
            case 0: goto L26;
            case 1: goto L25;
            case 2: goto L24;
            case 3: goto L23;
            case 4: goto L22;
            case 5: goto L21;
            case 6: goto L20;
            case 7: goto L13;
            default: goto L4;
        };
    L13:
        r3.getMethod(r7, new Class[]{r10}).invoke(r11, new Object[]{Integer.valueOf(r6.mIntegerValue)});     // Catch: InvocationTargetException -> L14 IllegalAccessException -> L16 NoSuchMethodException -> L18
        goto L4
    L20:
        r3.getMethod(r7, new Class[]{r9}).invoke(r11, new Object[]{Float.valueOf(r6.mFloatValue)});     // Catch: InvocationTargetException -> L14 IllegalAccessException -> L16 NoSuchMethodException -> L18
        goto L4
    L21:
        r3.getMethod(r7, new Class[]{Boolean.TYPE}).invoke(r11, new Object[]{Boolean.valueOf(r6.mBooleanValue)});     // Catch: InvocationTargetException -> L14 IllegalAccessException -> L16 NoSuchMethodException -> L18
        goto L4
    L22:
        r3.getMethod(r7, new Class[]{CharSequence.class}).invoke(r11, new Object[]{r6.mStringValue});     // Catch: InvocationTargetException -> L14 IllegalAccessException -> L16 NoSuchMethodException -> L18
        goto L4
    L23:
        Method r13 = r3.getMethod(r7, new Class[]{Drawable.class});     // Catch: InvocationTargetException -> L14 IllegalAccessException -> L16 NoSuchMethodException -> L18
        ColorDrawable r14 = new ColorDrawable();     // Catch: InvocationTargetException -> L14 IllegalAccessException -> L16 NoSuchMethodException -> L18
        r14.setColor(r6.mColorValue);     // Catch: InvocationTargetException -> L14 IllegalAccessException -> L16 NoSuchMethodException -> L18
        r13.invoke(r11, new Object[]{r14});     // Catch: InvocationTargetException -> L14 IllegalAccessException -> L16 NoSuchMethodException -> L18
        goto L4
    L24:
        r3.getMethod(r7, new Class[]{r10}).invoke(r11, new Object[]{Integer.valueOf(r6.mColorValue)});     // Catch: InvocationTargetException -> L14 IllegalAccessException -> L16 NoSuchMethodException -> L18
        goto L4
    L25:
        r3.getMethod(r7, new Class[]{r9}).invoke(r11, new Object[]{Float.valueOf(r6.mFloatValue)});     // Catch: InvocationTargetException -> L14 IllegalAccessException -> L16 NoSuchMethodException -> L18
        goto L4
    L26:
        r3.getMethod(r7, new Class[]{r10}).invoke(r11, new Object[]{Integer.valueOf(r6.mIntegerValue)});     // Catch: InvocationTargetException -> L14 IllegalAccessException -> L16 NoSuchMethodException -> L18
    L16:
        e = move-exception;
        Log.e(TAG, " Custom Attribute \"" + r5 + "\" not found on " + r3.getName(), e);
    L18:
        e = move-exception;
        Log.e(TAG, r3.getName() + " must have a method " + r7, e);
    L14:
        e = move-exception;
        Log.e(TAG, " Custom Attribute \"" + r5 + "\" not found on " + r3.getName(), e);
        goto L4
    L8:
        r7 = r5;
        goto L32
    }

    public void applyCustom(View r10) {
        Class<?> r3 = r10.getClass();
        String r4 = this.mName;
        if (this.mMethod == true) goto L5;
        String r5 = "set" + r4;
    L34:
        int r6 = this.mType.ordinal();     // Catch: InvocationTargetException -> L12 IllegalAccessException -> L14 NoSuchMethodException -> L16
        Class r7 = Integer.TYPE;
        Class r8 = Float.TYPE;
        switch(r6) {
            case 0: goto L28;
            case 1: goto L26;
            case 2: goto L24;
            case 3: goto L22;
            case 4: goto L20;
            case 5: goto L18;
            case 6: goto L10;
            case 7: goto L28;
            default: goto L37;
        };
    L10:
        r3.getMethod(r5, new Class[]{r8}).invoke(r10, new Object[]{Float.valueOf(this.mFloatValue)});     // Catch: InvocationTargetException -> L12 IllegalAccessException -> L14 NoSuchMethodException -> L16
        return;
    L18:
        r3.getMethod(r5, new Class[]{Boolean.TYPE}).invoke(r10, new Object[]{Boolean.valueOf(this.mBooleanValue)});     // Catch: InvocationTargetException -> L12 IllegalAccessException -> L14 NoSuchMethodException -> L16
        return;
    L20:
        r3.getMethod(r5, new Class[]{CharSequence.class}).invoke(r10, new Object[]{this.mStringValue});     // Catch: InvocationTargetException -> L12 IllegalAccessException -> L14 NoSuchMethodException -> L16
        return;
    L22:
        Method r9 = r3.getMethod(r5, new Class[]{Drawable.class});     // Catch: InvocationTargetException -> L12 IllegalAccessException -> L14 NoSuchMethodException -> L16
        ColorDrawable r11 = new ColorDrawable();     // Catch: InvocationTargetException -> L12 IllegalAccessException -> L14 NoSuchMethodException -> L16
        r11.setColor(this.mColorValue);     // Catch: InvocationTargetException -> L12 IllegalAccessException -> L14 NoSuchMethodException -> L16
        r9.invoke(r10, new Object[]{r11});     // Catch: InvocationTargetException -> L12 IllegalAccessException -> L14 NoSuchMethodException -> L16
        return;
    L24:
        r3.getMethod(r5, new Class[]{r7}).invoke(r10, new Object[]{Integer.valueOf(this.mColorValue)});     // Catch: InvocationTargetException -> L12 IllegalAccessException -> L14 NoSuchMethodException -> L16
        return;
    L26:
        r3.getMethod(r5, new Class[]{r8}).invoke(r10, new Object[]{Float.valueOf(this.mFloatValue)});     // Catch: InvocationTargetException -> L12 IllegalAccessException -> L14 NoSuchMethodException -> L16
        return;
    L28:
        r3.getMethod(r5, new Class[]{r7}).invoke(r10, new Object[]{Integer.valueOf(this.mIntegerValue)});     // Catch: InvocationTargetException -> L12 IllegalAccessException -> L14 NoSuchMethodException -> L16
        return;
    L37:
        return;
    L14:
        e = move-exception;
        Log.e(TAG, " Custom Attribute \"" + r4 + "\" not found on " + r3.getName(), e);
        return;
    L16:
        e = move-exception;
        Log.e(TAG, r3.getName() + " must have a method " + r5, e);
        return;
    L12:
        e = move-exception;
        Log.e(TAG, " Custom Attribute \"" + r4 + "\" not found on " + r3.getName(), e);
        return;
    L5:
        r5 = r4;
        goto L34
    }

    public boolean diff(ConstraintAttribute r4) {
        if (r4 == null) goto L33;
        AttributeType r3 = this.mType;
        if (r3 != r4.mType) goto L33;
        switch(r3.ordinal()) {
            case 0: goto L31;
            case 1: goto L27;
            case 2: goto L23;
            case 3: goto L23;
            case 4: goto L19;
            case 5: goto L15;
            case 6: goto L11;
            case 7: goto L31;
            default: goto L9;
        };
    L9:
        return false;
    L11:
        if (this.mFloatValue != r4.mFloatValue) goto L13;
        return true;
    L13:
        return false;
    L15:
        if (this.mBooleanValue != r4.mBooleanValue) goto L17;
        return true;
    L17:
        return false;
    L19:
        if (this.mIntegerValue != r4.mIntegerValue) goto L21;
        return true;
    L21:
        return false;
    L23:
        if (this.mColorValue != r4.mColorValue) goto L25;
        return true;
    L25:
        return false;
    L27:
        if (this.mFloatValue != r4.mFloatValue) goto L29;
        return true;
    L29:
        return false;
    L31:
        if (this.mIntegerValue != r4.mIntegerValue) goto L33;
        return true;
    L33:
        return false;
    }

    public int getColorValue() {
        return this.mColorValue;
    }

    public float getFloatValue() {
        return this.mFloatValue;
    }

    public int getIntegerValue() {
        return this.mIntegerValue;
    }

    public String getName() {
        return this.mName;
    }

    public String getStringValue() {
        return this.mStringValue;
    }

    public AttributeType getType() {
        return this.mType;
    }

    public float getValueToInterpolate() {
        switch(this.mType.ordinal()) {
            case 0: goto L19;
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L15;
            case 4: goto L13;
            case 5: goto L7;
            case 6: goto L17;
            default: goto L4;
        };
    L4:
        return Float.NaN;
    L7:
        if (this.mBooleanValue == false) goto L10;
        return 1.0f;
    L10:
        return 0.0f;
    L13:
        throw new RuntimeException("Cannot interpolate String");
    L15:
        throw new RuntimeException("Color does not have a single color to interpolate");
    L17:
        return this.mFloatValue;
    L19:
        return this.mIntegerValue;
    }

    public void getValuesToInterpolate(float[] r11) {
        switch(this.mType.ordinal()) {
            case 0: goto L19;
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L15;
            case 4: goto L14;
            case 5: goto L8;
            case 6: goto L5;
            default: goto L4;
        };
    L4:
        return;
    L5:
        r11[0] = this.mFloatValue;
        return;
    L15:
        int r3 = this.mColorValue;
        int r4 = (r3 >> 24) & 255;
        float r5 = (float) Math.pow(((r3 >> 16) & 255) / 255.0f, 2.2d);
        float r6 = (float) Math.pow(((r3 >> 8) & 255) / 255.0f, 2.2d);
        float r7 = (float) Math.pow((r3 & 255) / 255.0f, 2.2d);
        r11[0] = r5;
        r11[1] = r6;
        r11[2] = r7;
        r11[3] = r4 / 255.0f;
        return;
    L17:
        r11[0] = this.mFloatValue;
        return;
    L19:
        r11[0] = this.mIntegerValue;
        return;
    L8:
        if (this.mBooleanValue == false) goto L10;
        float r8 = 1.0f;
    L11:
        r11[0] = r8;
        return;
    L10:
        r8 = 0.0f;
        goto L11
    L14:
        throw new RuntimeException("Color does not have a single color to interpolate");
    }

    public boolean isBooleanValue() {
        return this.mBooleanValue;
    }

    public boolean isContinuous() {
        int r3 = this.mType.ordinal();
        if (r3 != 4) goto L5;
        return false;
    L5:
        if (r3 != 5) goto L7;
        return false;
    L7:
        if (r3 == 7) goto L13;
        return true;
    L13:
        return false;
    }

    public boolean isMethod() {
        return this.mMethod;
    }

    public int numberOfInterpolatedValues() {
        int r3 = this.mType.ordinal();
        if (r3 != 2) goto L5;
        return 4;
    L5:
        if (r3 == 3) goto L10;
        return 1;
    L10:
        return 4;
    }

    public void setColorValue(int r3) {
        this.mColorValue = r3;
    }

    public void setFloatValue(float r3) {
        this.mFloatValue = r3;
    }

    public void setIntValue(int r3) {
        this.mIntegerValue = r3;
    }

    public void setStringValue(String r3) {
        this.mStringValue = r3;
    }

    public void setValue(float[] r7) {
        boolean r3 = false;
        switch(this.mType.ordinal()) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L14;
            case 4: goto L13;
            case 5: goto L8;
            case 6: goto L5;
            case 7: goto L18;
            default: goto L4;
        };
    L4:
        return;
    L5:
        this.mFloatValue = r7[0];
        return;
    L14:
        int r4 = Color.HSVToColor(r7);
        this.mColorValue = r4;
        this.mColorValue = (clamp((int) (r7[3] * 255.0f)) << 24) | (r4 & ViewCompat.MEASURED_SIZE_MASK);
        return;
    L16:
        this.mFloatValue = r7[0];
        return;
    L18:
        this.mIntegerValue = (int) r7[0];
        return;
    L8:
        if (r7[0] <= 0.5d) goto L10;
        r3 = true;
    L10:
        this.mBooleanValue = r3;
        return;
    L13:
        throw new RuntimeException("Color does not have a single color to interpolate");
    }

    public ConstraintAttribute(String r3, AttributeType r4, Object r5, boolean r6) {
        this.mName = r3;
        this.mType = r4;
        this.mMethod = r6;
        setValue(r5);
    }

    public void setValue(Object r3) {
        switch(this.mType.ordinal()) {
            case 0: goto L15;
            case 1: goto L13;
            case 2: goto L11;
            case 3: goto L11;
            case 4: goto L9;
            case 5: goto L7;
            case 6: goto L5;
            case 7: goto L15;
            default: goto L4;
        };
    L4:
        return;
    L5:
        this.mFloatValue = ((Float) r3).floatValue();
        return;
    L7:
        this.mBooleanValue = ((Boolean) r3).booleanValue();
        return;
    L9:
        this.mStringValue = (String) r3;
        return;
    L11:
        this.mColorValue = ((Integer) r3).intValue();
        return;
    L13:
        this.mFloatValue = ((Float) r3).floatValue();
        return;
    L15:
        this.mIntegerValue = ((Integer) r3).intValue();
    }

    public ConstraintAttribute(ConstraintAttribute r3, Object r4) {
        this.mMethod = false;
        this.mName = r3.mName;
        this.mType = r3.mType;
        setValue(r4);
    }
}
