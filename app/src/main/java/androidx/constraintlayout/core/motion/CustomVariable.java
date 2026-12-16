package androidx.constraintlayout.core.motion;

import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
public class CustomVariable {
    private static final String TAG = "TransitionLayout";
    boolean mBooleanValue;
    private float mFloatValue;
    private int mIntegerValue;
    String mName;
    private String mStringValue;
    private int mType;

    public CustomVariable(CustomVariable r3) {
        this.mIntegerValue = Integer.MIN_VALUE;
        this.mFloatValue = Float.NaN;
        this.mStringValue = null;
        this.mName = r3.mName;
        this.mType = r3.mType;
        this.mIntegerValue = r3.mIntegerValue;
        this.mFloatValue = r3.mFloatValue;
        this.mStringValue = r3.mStringValue;
        this.mBooleanValue = r3.mBooleanValue;
    }

    private static int clamp(int r3) {
        int r4 = (r3 & (~(r3 >> 31))) - 255;
        return (r4 & (r4 >> 31)) + 255;
    }

    public static String colorString(int r3) {
        String r4 = "00000000" + Integer.toHexString(r3);
        return "#" + r4.substring(r4.length() - 8);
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

    public static int rgbaTocColor(float r3, float r4, float r5, float r6) {
        int r7 = clamp((int) (r3 * 255.0f));
        int r8 = clamp((int) (r4 * 255.0f));
        int r9 = clamp((int) (r5 * 255.0f));
        int r10 = r7 << 16;
        return ((r10 | (clamp((int) (r6 * 255.0f)) << 24)) | (r8 << 8)) | r9;
    }

    public void applyToWidget(MotionWidget r4) {
        int r3 = this.mType;
        switch(r3) {
            case 900: goto L11;
            case 901: goto L9;
            case 902: goto L11;
            case 903: goto L7;
            case 904: goto L5;
            case 905: goto L9;
            case 906: goto L11;
            default: goto L4;
        };
    L4:
        return;
    L5:
        r4.setCustomAttribute(this.mName, r3, this.mBooleanValue);
        return;
    L7:
        r4.setCustomAttribute(this.mName, r3, this.mStringValue);
        return;
    L9:
        r4.setCustomAttribute(this.mName, r3, this.mFloatValue);
        return;
    L11:
        r4.setCustomAttribute(this.mName, r3, this.mIntegerValue);
    }

    public CustomVariable copy() {
        return new CustomVariable(this);
    }

    public boolean diff(CustomVariable r4) {
        if (r4 == null) goto L33;
        int r3 = this.mType;
        if (r3 != r4.mType) goto L33;
        switch(r3) {
            case 900: goto L31;
            case 901: goto L27;
            case 902: goto L23;
            case 903: goto L19;
            case 904: goto L15;
            case 905: goto L11;
            case 906: goto L31;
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
        if (this.mIntegerValue != r4.mIntegerValue) goto L25;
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

    public boolean getBooleanValue() {
        return this.mBooleanValue;
    }

    public int getColorValue() {
        return this.mIntegerValue;
    }

    public float getFloatValue() {
        return this.mFloatValue;
    }

    public int getIntegerValue() {
        return this.mIntegerValue;
    }

    public int getInterpolatedColor(float[] r8) {
        int r3 = clamp((int) (((float) Math.pow(r8[0], 0.45454545454545453d)) * 255.0f));
        int r4 = clamp((int) (((float) Math.pow(r8[1], 0.45454545454545453d)) * 255.0f));
        return (((clamp((int) (r8[3] * 255.0f)) << 24) | (r3 << 16)) | (r4 << 8)) | clamp((int) (((float) Math.pow(r8[2], 0.45454545454545453d)) * 255.0f));
    }

    public String getName() {
        return this.mName;
    }

    public String getStringValue() {
        return this.mStringValue;
    }

    public int getType() {
        return this.mType;
    }

    public float getValueToInterpolate() {
        switch(this.mType) {
            case 900: goto L21;
            case 901: goto L19;
            case 902: goto L17;
            case 903: goto L15;
            case 904: goto L9;
            case 905: goto L7;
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
        switch(this.mType) {
            case 900: goto L19;
            case 901: goto L17;
            case 902: goto L15;
            case 903: goto L14;
            case 904: goto L8;
            case 905: goto L5;
            default: goto L4;
        };
    L4:
        return;
    L5:
        r11[0] = this.mFloatValue;
        return;
    L15:
        int r3 = this.mIntegerValue;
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
        throw new RuntimeException("Cannot interpolate String");
    }

    public boolean isContinuous() {
        int r3 = this.mType;
        if (r3 != 903) goto L5;
        return false;
    L5:
        if (r3 != 904) goto L7;
        return false;
    L7:
        if (r3 == 906) goto L13;
        return true;
    L13:
        return false;
    }

    public int numberOfInterpolatedValues() {
        if (this.mType == 902) goto L6;
        return 1;
    L6:
        return 4;
    }

    public void setBooleanValue(boolean r3) {
        this.mBooleanValue = r3;
    }

    public void setFloatValue(float r3) {
        this.mFloatValue = r3;
    }

    public void setIntValue(int r3) {
        this.mIntegerValue = r3;
    }

    public void setInterpolatedValue(MotionWidget r9, float[] r10) {
        int r3 = this.mType;
        boolean r4 = true;
        switch(r3) {
            case 900: goto L17;
            case 901: goto L15;
            case 902: goto L13;
            case 903: goto L12;
            case 904: goto L5;
            case 905: goto L15;
            case 906: goto L12;
            default: goto L4;
        };
    L4:
        return;
    L5:
        String r5 = this.mName;
        if (r10[0] > 0.5f) goto L9;
        r4 = false;
    L9:
        r9.setCustomAttribute(r5, r3, r4);
        return;
    L13:
        int r6 = clamp((int) (((float) Math.pow(r10[0], 0.45454545454545453d)) * 255.0f));
        int r7 = clamp((int) (((float) Math.pow(r10[1], 0.45454545454545453d)) * 255.0f));
        r9.setCustomAttribute(this.mName, this.mType, (((clamp((int) (r10[3] * 255.0f)) << 24) | (r6 << 16)) | (r7 << 8)) | clamp((int) (((float) Math.pow(r10[2], 0.45454545454545453d)) * 255.0f)));
        return;
    L15:
        r9.setCustomAttribute(this.mName, r3, r10[0]);
        return;
    L17:
        r9.setCustomAttribute(this.mName, r3, (int) r10[0]);
        return;
    L12:
        throw new RuntimeException("unable to interpolate " + this.mName);
    }

    public void setStringValue(String r3) {
        this.mStringValue = r3;
    }

    public void setValue(float[] r9) {
        boolean r3 = true;
        switch(this.mType) {
            case 900: goto L17;
            case 901: goto L15;
            case 902: goto L13;
            case 903: goto L12;
            case 904: goto L6;
            case 905: goto L15;
            case 906: goto L17;
            default: goto L4;
        };
    L4:
        return;
    L13:
        float r4 = r9[0];
        float r5 = r9[1];
        float r6 = r9[2];
        int r7 = Math.round(((float) Math.pow(r4, 0.5d)) * 255.0f) & 255;
        int r8 = Math.round(((float) Math.pow(r5, 0.5d)) * 255.0f) & 255;
        this.mIntegerValue = ((((Math.round(r9[3] * 255.0f) & 255) << 24) | (r7 << 16)) | (r8 << 8)) | (Math.round(((float) Math.pow(r6, 0.5d)) * 255.0f) & 255);
        return;
    L15:
        this.mFloatValue = r9[0];
        return;
    L17:
        this.mIntegerValue = (int) r9[0];
        return;
    L6:
        if (r9[0] > 0.5d) goto L9;
        r3 = false;
    L9:
        this.mBooleanValue = r3;
        return;
    L12:
        throw new RuntimeException("Cannot interpolate String");
    }

    public String toString() {
        String r3 = this.mName + ':';
        switch(this.mType) {
            case 900: goto L17;
            case 901: goto L15;
            case 902: goto L13;
            case 903: goto L11;
            case 904: goto L9;
            case 905: goto L7;
            default: goto L5;
        };
    L5:
        return r3 + "????";
    L7:
        return r3 + this.mFloatValue;
    L9:
        return r3 + Boolean.valueOf(this.mBooleanValue);
    L11:
        return r3 + this.mStringValue;
    L13:
        return r3 + colorString(this.mIntegerValue);
    L15:
        return r3 + this.mFloatValue;
    L17:
        return r3 + this.mIntegerValue;
    }

    public CustomVariable(String r3, int r4, String r5) {
        this.mIntegerValue = Integer.MIN_VALUE;
        this.mFloatValue = Float.NaN;
        this.mName = r3;
        this.mType = r4;
        this.mStringValue = r5;
    }

    public void setValue(Object r3) {
        switch(this.mType) {
            case 900: goto L15;
            case 901: goto L13;
            case 902: goto L11;
            case 903: goto L9;
            case 904: goto L7;
            case 905: goto L5;
            case 906: goto L15;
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
        this.mIntegerValue = ((Integer) r3).intValue();
        return;
    L13:
        this.mFloatValue = ((Float) r3).floatValue();
        return;
    L15:
        this.mIntegerValue = ((Integer) r3).intValue();
    }

    public CustomVariable(String r3, int r4, int r5) {
        this.mIntegerValue = Integer.MIN_VALUE;
        this.mFloatValue = Float.NaN;
        this.mStringValue = null;
        this.mName = r3;
        this.mType = r4;
        if (r4 != 901) goto L6;
        this.mFloatValue = r5;
        return;
    L6:
        this.mIntegerValue = r5;
    }

    public CustomVariable(String r3, int r4, float r5) {
        this.mIntegerValue = Integer.MIN_VALUE;
        this.mStringValue = null;
        this.mName = r3;
        this.mType = r4;
        this.mFloatValue = r5;
    }

    public CustomVariable(String r3, int r4, boolean r5) {
        this.mIntegerValue = Integer.MIN_VALUE;
        this.mFloatValue = Float.NaN;
        this.mStringValue = null;
        this.mName = r3;
        this.mType = r4;
        this.mBooleanValue = r5;
    }

    public CustomVariable(String r3, int r4) {
        this.mIntegerValue = Integer.MIN_VALUE;
        this.mFloatValue = Float.NaN;
        this.mStringValue = null;
        this.mName = r3;
        this.mType = r4;
    }

    public CustomVariable(String r3, int r4, Object r5) {
        this.mIntegerValue = Integer.MIN_VALUE;
        this.mFloatValue = Float.NaN;
        this.mStringValue = null;
        this.mName = r3;
        this.mType = r4;
        setValue(r5);
    }

    public CustomVariable(CustomVariable r3, Object r4) {
        this.mIntegerValue = Integer.MIN_VALUE;
        this.mFloatValue = Float.NaN;
        this.mStringValue = null;
        this.mName = r3.mName;
        this.mType = r3.mType;
        setValue(r4);
    }
}
