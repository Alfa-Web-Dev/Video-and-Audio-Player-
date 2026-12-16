package com.bytedance.adsdk.nf.jdl;

import android.graphics.Color;
import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class bb {

    /* JADX INFO: renamed from: com.bytedance.adsdk.nf.jdl.bb$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] qam = null;

        static {
            int[] r3 = new int[JsonToken.values().length];
            qam = r3;
            r3[JsonToken.NUMBER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            qam[JsonToken.BEGIN_ARRAY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            qam[JsonToken.BEGIN_OBJECT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    private static PointF jdl(JsonReader r4, float r5) throws IOException {
        r4.beginObject();
        float r3 = 0.0f;
        float r6 = 0.0f;
    L4:
        if (r4.hasNext() == false) goto L12;
        String r7 = r4.nextName();
        r7.getClass();
        if (r7.equals("x") == false) goto L8;
        r3 = nf(r4);
        goto L4
    L8:
        if (r7.equals("y") == false) goto L9;
        r6 = nf(r4);
        goto L4
    L9:
        r4.skipValue();
        goto L4
    L12:
        r4.endObject();
        return new PointF(r3 * r5, r6 * r5);
    }

    private static PointF lej(JsonReader r3, float r4) throws IOException {
        float r5 = (float) r3.nextDouble();
        float r6 = (float) r3.nextDouble();
    L4:
        if (r3.hasNext() == false) goto L7;
        r3.skipValue();
        goto L4
    L7:
        return new PointF(r5 * r4, r6 * r4);
    }

    static PointF nf(JsonReader r3, float r4) throws IOException {
        int r5 = AnonymousClass1.qam[r3.peek().ordinal()];
        if (r5 == 1) goto L15;
        if (r5 == 2) goto L13;
        if (r5 != 3) goto L11;
        return jdl(r3, r4);
    L11:
        throw new IllegalArgumentException("Unknown point starts with " + r3.peek());
    L13:
        return sh(r3, r4);
    L15:
        return lej(r3, r4);
    }

    static int qam(JsonReader r6) throws IOException {
        r6.beginArray();
        int r3 = (int) (r6.nextDouble() * 255.0d);
        int r4 = (int) (r6.nextDouble() * 255.0d);
        int r5 = (int) (r6.nextDouble() * 255.0d);
    L4:
        if (r6.hasNext() == false) goto L6;
        r6.skipValue();
        goto L4
    L6:
        r6.endArray();
        return Color.argb(255, r3, r4, r5);
    }

    private static PointF sh(JsonReader r4, float r5) throws IOException {
        r4.beginArray();
        float r3 = (float) r4.nextDouble();
        float r6 = (float) r4.nextDouble();
    L4:
        if (r4.peek() == JsonToken.END_ARRAY) goto L6;
        r4.skipValue();
        goto L4
    L6:
        r4.endArray();
        return new PointF(r3 * r5, r6 * r5);
    }

    static float nf(JsonReader r3) throws IOException {
        JsonToken r4 = r3.peek();
        int r5 = AnonymousClass1.qam[r4.ordinal()];
        if (r5 == 1) goto L15;
        if (r5 != 2) goto L13;
        r3.beginArray();
        float r6 = (float) r3.nextDouble();
    L8:
        if (r3.hasNext() == false) goto L10;
        r3.skipValue();
        goto L8
    L10:
        r3.endArray();
        return r6;
    L13:
        throw new IllegalArgumentException("Unknown value for token of type ".concat(String.valueOf(r4)));
    L15:
        return (float) r3.nextDouble();
    }

    static List<PointF> qam(JsonReader r3, float r4) throws IOException {
        ArrayList r5 = new ArrayList();
        r3.beginArray();
    L4:
        if (r3.peek() != JsonToken.BEGIN_ARRAY) goto L6;
        r3.beginArray();
        r5.add(nf(r3, r4));
        r3.endArray();
        goto L4
    L6:
        r3.endArray();
        return r5;
    }
}
