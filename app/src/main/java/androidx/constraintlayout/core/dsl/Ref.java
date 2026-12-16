package androidx.constraintlayout.core.dsl;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Ref {
    private String mId;
    private float mPostMargin;
    private float mPreMargin;
    private float mWeight;

    Ref(String r3) {
        this.mWeight = Float.NaN;
        this.mPreMargin = Float.NaN;
        this.mPostMargin = Float.NaN;
        this.mId = r3;
    }

    public static void addStringToReferences(String r11, ArrayList<Ref> r12) {
        if (r11 != null) goto L4;
        return;
    L4:
        if (r11.length() == 0) goto L44;
        Object[] r3 = new Object[4];
        StringBuilder r4 = new StringBuilder();
        int r5 = 0;
        int r6 = 0;
        int r7 = 0;
    L8:
        if (r5 >= r11.length()) goto L45;
        char r8 = r11.charAt(r5);
        if (r8 == ' ') goto L32;
        if (r8 == '\'') goto L32;
        if (r8 != ',') goto L16;
        if (r6 >= 3) goto L28;
        r3[r6] = r4.toString();
        r4.setLength(0);
        r6 = r6 + 1;
    L28:
        if (r7 != 1) goto L32;
        Object r9 = r3[0];
        if (r9 == null) goto L32;
        r12.add(new Ref(r9.toString()));
        r3[0] = null;
    L24:
        r6 = 0;
        goto L32
    L16:
        if (r8 != '[') goto L18;
        r7 = r7 + 1;
        goto L32
    L18:
        if (r8 == ']') goto L20;
        r4.append(r8);
        goto L32
    L20:
        if (r7 <= 0) goto L32;
        r7 = r7 - 1;
        r3[r6] = r4.toString();
        r4.setLength(0);
        Object r10 = r3[0];
        if (r10 == null) goto L32;
        r12.add(new Ref(r10.toString(), parseFloat(r3[1]), parseFloat(r3[2]), parseFloat(r3[3])));
        Arrays.fill(r3, null);
    L32:
        r5 = r5 + 1;
        goto L8
    L45:
        return;
    }

    public static float parseFloat(Object r3) {
        return Float.parseFloat(r3.toString());
    L4:
        return Float.NaN;
    }

    public static Ref parseStringToRef(String r6) {
        String[] r7 = r6.replaceAll("[\\[\\]\\']", "").split(",");
        if (r7.length != 0) goto L6;
        return null;
    L6:
        Object[] r3 = new Object[4];
        int r4 = 0;
    L8:
        if (r4 >= r7.length) goto L13;
        if (r4 >= 4) goto L13;
        r3[r4] = r7[r4];
        r4 = r4 + 1;
    L13:
        return new Ref(r3[0].toString().replace("'", ""), parseFloat(r3[1]), parseFloat(r3[2]), parseFloat(r3[3]));
    }

    public String getId() {
        return this.mId;
    }

    public float getPostMargin() {
        return this.mPostMargin;
    }

    public float getPreMargin() {
        return this.mPreMargin;
    }

    public float getWeight() {
        return this.mWeight;
    }

    public void setId(String r3) {
        this.mId = r3;
    }

    public void setPostMargin(float r3) {
        this.mPostMargin = r3;
    }

    public void setPreMargin(float r3) {
        this.mPreMargin = r3;
    }

    public void setWeight(float r3) {
        this.mWeight = r3;
    }

    public String toString() {
        String r3 = this.mId;
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.length() == 0) goto L43;
        StringBuilder r4 = new StringBuilder();
        if (Float.isNaN(this.mWeight) == true) goto L10;
    L15:
        boolean r5 = true;
    L16:
        if (r5 == false) goto L18;
        r4.append("[");
    L18:
        r4.append("'");
        r4.append(this.mId);
        r4.append("'");
        float r6 = 0.0f;
        if (Float.isNaN(this.mPostMargin) == true) goto L29;
        r4.append(",");
        if (Float.isNaN(this.mWeight) == true) goto L23;
        float r7 = this.mWeight;
    L24:
        r4.append(r7);
        r4.append(",");
        if (Float.isNaN(this.mPreMargin) == true) goto L27;
        r6 = this.mPreMargin;
    L27:
        r4.append(r6);
        r4.append(",");
        r4.append(this.mPostMargin);
    L37:
        if (r5 == false) goto L39;
        r4.append("]");
    L39:
        r4.append(",");
        return r4.toString();
    L23:
        r7 = 0.0f;
        goto L24
    L29:
        if (Float.isNaN(this.mPreMargin) == true) goto L35;
        r4.append(",");
        if (Float.isNaN(this.mWeight) == true) goto L33;
        r6 = this.mWeight;
    L33:
        r4.append(r6);
        r4.append(",");
        r4.append(this.mPreMargin);
        goto L37
    L35:
        if (Float.isNaN(this.mWeight) == true) goto L37;
        r4.append(",");
        r4.append(this.mWeight);
        goto L37
    L10:
        if (Float.isNaN(this.mPreMargin) == false) goto L15;
        if (Float.isNaN(this.mPostMargin) == false) goto L15;
        r5 = false;
        goto L16
    L43:
        return "";
    }

    Ref(String r3, float r4) {
        this.mPreMargin = Float.NaN;
        this.mPostMargin = Float.NaN;
        this.mId = r3;
        this.mWeight = r4;
    }

    Ref(String r3, float r4, float r5) {
        this.mPostMargin = Float.NaN;
        this.mId = r3;
        this.mWeight = r4;
        this.mPreMargin = r5;
    }

    Ref(String r3, float r4, float r5, float r6) {
        this.mId = r3;
        this.mWeight = r4;
        this.mPreMargin = r5;
        this.mPostMargin = r6;
    }
}
