package com.rocks.videostudio.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/rocks/videostudio/engine/Track;", "", "times", "", "values", "eases", "", "Lcom/rocks/videostudio/engine/Ease;", "<init>", "([F[F[Lcom/rocks/videostudio/engine/Ease;)V", "[Lcom/rocks/videostudio/engine/Ease;", "eval", "", "t", "Companion", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Track {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private final Ease[] eases;

    @NotNull
    private final float[] times;

    @NotNull
    private final float[] values;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/rocks/videostudio/engine/Track$Companion;", "", "<init>", "()V", "parse", "Lcom/rocks/videostudio/engine/Track;", "arr", "Lorg/json/JSONArray;", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        @NotNull
        public final Track parse(@NotNull JSONArray r11) {
            Intrinsics.h(r11, "arr");
            int r3 = r11.length();
            float[] r4 = new float[r3];
            float[] r5 = new float[r3];
            Ease[] r6 = new Ease[r3];
            int r7 = 0;
        L3:
            if (r7 >= r3) goto L5;
            r6[r7] = Ease.LINEAR;
            r7 = r7 + 1;
            goto L3
        L5:
            int r8 = 0;
        L6:
            if (r8 >= r3) goto L13;
            JSONArray r9 = r11.getJSONArray(r8);
            r4[r8] = (float) r9.getDouble(0);
            r5[r8] = (float) r9.getDouble(1);
            Ease.Companion r10 = Ease.Companion;
            if (r9.length() <= 2) goto L10;
            String r12 = r9.getString(2);
        L11:
            r6[r8] = r10.parse(r12);
            r8 = r8 + 1;
            goto L6
        L10:
            r12 = null;
            goto L11
        L13:
            return new Track(r4, r5, r6);
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public Track(@NotNull float[] r3, @NotNull float[] r4, @NotNull Ease[] r5) {
        Intrinsics.h(r3, "times");
        Intrinsics.h(r4, "values");
        Intrinsics.h(r5, "eases");
        this.times = r3;
        this.values = r4;
        this.eases = r5;
    }

    public final float eval(float r7) {
        float[] r3 = this.times;
        int r4 = r3.length;
        if (r4 != 0) goto L5;
        return 0.0f;
    L5:
        int r5 = 0;
        if (r7 <= r3[0]) goto L8;
        int r6 = 0;
    L10:
        if (r5 >= r4) goto L16;
        if (this.times[r5] > r7) goto L14;
        r6 = r5;
    L14:
        r5 = r5 + 1;
        goto L10
    L16:
        if (r6 == (r4 - 1)) goto L18;
        int r8 = r6 + 1;
        Ease r9 = this.eases[r8];
        if (r9 == Ease.STEP) goto L22;
        float[] r10 = this.times;
        float r11 = r10[r8];
        float r12 = r10[r6];
        float r13 = r11 - r12;
        if (r13 <= 0.0f) goto L26;
        float[] r14 = this.values;
        float r15 = r14[r6];
        return r15 + ((r14[r8] - r15) * r9.apply((r7 - r12) / r13));
    L26:
        return this.values[r8];
    L22:
        return this.values[r6];
    L18:
        return this.values[r6];
    L8:
        return this.values[0];
    }
}
