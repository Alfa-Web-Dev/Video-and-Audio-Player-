package androidx.constraintlayout.core.motion;

import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
public class CustomAttribute {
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

    public CustomAttribute(String r3, AttributeType r4) {
        this.mMethod = false;
        this.mName = r3;
        this.mType = r4;
    }

    private static int clamp(int r3) {
        int r4 = (r3 & (~(r3 >> 31))) - 255;
        return (r4 & (r4 >> 31)) + 255;
    }

    public static int hsvToRgb(float r5, float r6, float r7) {
        float r8 = r5 * 6.0f;
        int r3 = (int) r8;
        float r9 = r8 - r3;
        float r10 = r7 * 255.0f;
        int r4 = (int) (((1.0f - r6) * r10) + 0.5f);
        int r11 = (int) (((1.0f - (r9 * r6)) * r10) + 0.5f);
        int r12 = (int) (((1.0f - ((1.0f - r9) * r6)) * r10) + 0.5f);
        int r13 = (int) (r10 + 0.5f);
        if (r3 == 0) goto L27;
        if (r3 == 1) goto L25;
        if (r3 == 2) goto L23;
        if (r3 == 3) goto L21;
        if (r3 == 4) goto L19;
        if (r3 == 5) goto L17;
        return 0;
    L17:
        return (((r13 << 16) + (r4 << 8)) + r11) | ViewCompat.MEASURED_STATE_MASK;
    L19:
        return (((r12 << 16) + (r4 << 8)) + r13) | ViewCompat.MEASURED_STATE_MASK;
    L21:
        return (((r4 << 16) + (r11 << 8)) + r13) | ViewCompat.MEASURED_STATE_MASK;
    L23:
        return (((r4 << 16) + (r13 << 8)) + r12) | ViewCompat.MEASURED_STATE_MASK;
    L25:
        return (((r11 << 16) + (r13 << 8)) + r4) | ViewCompat.MEASURED_STATE_MASK;
    L27:
        return (((r13 << 16) + (r12 << 8)) + r4) | ViewCompat.MEASURED_STATE_MASK;
    }

    public boolean diff(CustomAttribute r4) {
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

    public AttributeType getType() {
        return this.mType;
    }

    public float getValueToInterpolate() {
        switch(this.mType.ordinal()) {
            case 0: goto L21;
            case 1: goto L19;
            case 2: goto L17;
            case 3: goto L17;
            case 4: goto L15;
            case 5: goto L9;
            case 6: goto L7;
            default: goto L4;
        };
    L4:
        return Float.NaN;
    L7:
        return this.mFloatValue;
    L9:
        if (this.mBooleanValue == false) goto L12;
        return 1.0f;
    L12:
        return 0.0f;
    L15:
        throw new RuntimeException("Cannot interpolate String");
    L17:
        throw new RuntimeException("Color does not have a single color to interpolate");
    L19:
        return this.mFloatValue;
    L21:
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

    public void setValue(float[] r8) {
        boolean r3 = true;
        switch(this.mType.ordinal()) {
            case 0: goto L19;
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L15;
            case 4: goto L14;
            case 5: goto L8;
            case 6: goto L5;
            case 7: goto L19;
            default: goto L4;
        };
    L4:
        return;
    L5:
        this.mFloatValue = r8[0];
        return;
    L15:
        int r4 = hsvToRgb(r8[0], r8[1], r8[2]);
        this.mColorValue = r4;
        this.mColorValue = (clamp((int) (r8[3] * 255.0f)) << 24) | (r4 & ViewCompat.MEASURED_SIZE_MASK);
        return;
    L17:
        this.mFloatValue = r8[0];
        return;
    L19:
        this.mIntegerValue = (int) r8[0];
        return;
    L8:
        if (r8[0] > 0.5d) goto L11;
        r3 = false;
    L11:
        this.mBooleanValue = r3;
        return;
    L14:
        throw new RuntimeException("Color does not have a single color to interpolate");
    }

    public CustomAttribute(String r3, AttributeType r4, Object r5, boolean r6) {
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

    public CustomAttribute(CustomAttribute r3, Object r4) {
        this.mMethod = false;
        this.mName = r3.mName;
        this.mType = r3.mType;
        setValue(r4);
    }
}
