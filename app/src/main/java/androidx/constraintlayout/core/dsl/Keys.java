package androidx.constraintlayout.core.dsl;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Keys {
    public Keys() {
    }

    protected void append(StringBuilder r3, String r4, int r5) {
        if (r5 == Integer.MIN_VALUE) goto L6;
        r3.append(r4);
        r3.append(":'");
        r3.append(r5);
        r3.append("',\n");
        return;
    }

    protected String unpack(String[] r5) {
        StringBuilder r3 = new StringBuilder("[");
        int r4 = 0;
    L4:
        if (r4 >= r5.length) goto L10;
        if (r4 != 0) goto L8;
        String r6 = "'";
    L9:
        r3.append(r6);
        r3.append(r5[r4]);
        r3.append("'");
        r4 = r4 + 1;
        goto L4
    L8:
        r6 = ",'";
        goto L9
    L10:
        r3.append("]");
        return r3.toString();
    }

    protected void append(StringBuilder r3, String r4, String r5) {
        if (r5 == null) goto L5;
        r3.append(r4);
        r3.append(":'");
        r3.append(r5);
        r3.append("',\n");
        return;
    }

    protected void append(StringBuilder r3, String r4, float r5) {
        if (Float.isNaN(r5) == false) goto L5;
        return;
    L5:
        r3.append(r4);
        r3.append(":");
        r3.append(r5);
        r3.append(",\n");
    }

    protected void append(StringBuilder r3, String r4, String[] r5) {
        if (r5 == null) goto L5;
        r3.append(r4);
        r3.append(":");
        r3.append(unpack(r5));
        r3.append(",\n");
        return;
    }

    protected void append(StringBuilder r3, String r4, float[] r5) {
        if (r5 == null) goto L5;
        r3.append(r4);
        r3.append("percentWidth:");
        r3.append(Arrays.toString(r5));
        r3.append(",\n");
        return;
    }
}
