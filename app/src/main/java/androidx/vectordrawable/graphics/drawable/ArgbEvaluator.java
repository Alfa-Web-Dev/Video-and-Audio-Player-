package androidx.vectordrawable.graphics.drawable;

import android.animation.TypeEvaluator;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class ArgbEvaluator implements TypeEvaluator {
    private static final ArgbEvaluator sInstance = null;

    static {
        sInstance = new ArgbEvaluator();
    }

    public ArgbEvaluator() {
    }

    public static ArgbEvaluator getInstance() {
        return sInstance;
    }

    @Override // android.animation.TypeEvaluator
    public Object evaluate(float r12, Object r13, Object r14) {
        int r15 = ((Integer) r13).intValue();
        float r3 = ((r15 >> 24) & 255) / 255.0f;
        int r16 = ((Integer) r14).intValue();
        float r4 = (float) Math.pow(((r15 >> 16) & 255) / 255.0f, 2.2d);
        float r5 = (float) Math.pow(((r15 >> 8) & 255) / 255.0f, 2.2d);
        float r17 = (float) Math.pow((r15 & 255) / 255.0f, 2.2d);
        float r6 = (float) Math.pow(((r16 >> 16) & 255) / 255.0f, 2.2d);
        float r7 = r3 + (((((r16 >> 24) & 255) / 255.0f) - r3) * r12);
        float r8 = r5 + ((((float) Math.pow(((r16 >> 8) & 255) / 255.0f, 2.2d)) - r5) * r12);
        float r18 = r17 + (r12 * (((float) Math.pow((r16 & 255) / 255.0f, 2.2d)) - r17));
        float r19 = ((float) Math.pow(r4 + ((r6 - r4) * r12), 0.45454545454545453d)) * 255.0f;
        float r110 = ((float) Math.pow(r8, 0.45454545454545453d)) * 255.0f;
        float r111 = ((float) Math.pow(r18, 0.45454545454545453d)) * 255.0f;
        return Integer.valueOf((((Math.round(r19) << 16) | (Math.round(r7 * 255.0f) << 24)) | (Math.round(r110) << 8)) | Math.round(r111));
    }
}
