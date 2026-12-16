package androidx.constraintlayout.motion.utils;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.Debug;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class CustomSupport {
    private static final boolean DEBUG = false;
    private static final String TAG = "CustomSupport";

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.utils.CustomSupport$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType = null;

        static {
            int[] r3 = new int[ConstraintAttribute.AttributeType.values().length];
            $SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType = r3;
            r3[ConstraintAttribute.AttributeType.INT_TYPE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            $SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[ConstraintAttribute.AttributeType.FLOAT_TYPE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            $SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[ConstraintAttribute.AttributeType.COLOR_DRAWABLE_TYPE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            $SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[ConstraintAttribute.AttributeType.COLOR_TYPE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            $SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[ConstraintAttribute.AttributeType.STRING_TYPE.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            $SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[ConstraintAttribute.AttributeType.BOOLEAN_TYPE.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            $SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[ConstraintAttribute.AttributeType.DIMENSION_TYPE.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public CustomSupport() {
    }

    private static int clamp(int r3) {
        int r4 = (r3 & (~(r3 >> 31))) - 255;
        return (r4 & (r4 >> 31)) + 255;
    }

    public static void setInterpolatedValue(ConstraintAttribute r16, View r17, float[] r18) {
        Class<?> r3 = r17.getClass();
        String r5 = "set" + r16.getName();
        int r6 = AnonymousClass1.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[r16.getType().ordinal()];     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13
        Class r9 = Integer.TYPE;
        Class r10 = Float.TYPE;
        boolean r11 = true;
        switch(r6) {
            case 1: goto L29;
            case 2: goto L27;
            case 3: goto L25;
            case 4: goto L23;
            case 5: goto L22;
            case 6: goto L15;
            case 7: goto L7;
            default: goto L38;
        };
    L7:
        r3.getMethod(r5, new Class[]{r10}).invoke(r17, new Object[]{Float.valueOf(r18[0])});     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13
        return;
    L15:
        Method r4 = r3.getMethod(r5, new Class[]{Boolean.TYPE});     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13
        if (r18[0] > 0.5f) goto L19;
        r11 = false;
    L19:
        r4.invoke(r17, new Object[]{Boolean.valueOf(r11)});     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13
        return;
    L23:
        Method r7 = r3.getMethod(r5, new Class[]{r9});     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13
        int r8 = clamp((int) (((float) Math.pow(r18[0], 0.45454545454545453d)) * 255.0f));     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13
        int r12 = clamp((int) (((float) Math.pow(r18[1], 0.45454545454545453d)) * 255.0f));     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13
        r7.invoke(r17, new Object[]{Integer.valueOf((((r8 << 16) | (clamp((int) (r18[3] * 255.0f)) << 24)) | (r12 << 8)) | clamp((int) (((float) Math.pow(r18[2], 0.45454545454545453d)) * 255.0f)))});     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13
        return;
    L25:
        Method r13 = r3.getMethod(r5, new Class[]{Drawable.class});     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13
        int r14 = clamp((int) (((float) Math.pow(r18[0], 0.45454545454545453d)) * 255.0f));     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13
        int r15 = clamp((int) (((float) Math.pow(r18[1], 0.45454545454545453d)) * 255.0f));     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13
        int r19 = (((r14 << 16) | (clamp((int) (r18[3] * 255.0f)) << 24)) | (r15 << 8)) | clamp((int) (((float) Math.pow(r18[2], 0.45454545454545453d)) * 255.0f));     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13
        ColorDrawable r20 = new ColorDrawable();     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13
        r20.setColor(r19);     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13
        r13.invoke(r17, new Object[]{r20});     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13
        return;
    L27:
        r3.getMethod(r5, new Class[]{r10}).invoke(r17, new Object[]{Float.valueOf(r18[0])});     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13
        return;
    L29:
        r3.getMethod(r5, new Class[]{r9}).invoke(r17, new Object[]{Integer.valueOf((int) r18[0])});     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13
        return;
    L38:
        return;
    L22:
        throw new RuntimeException("unable to interpolate strings " + r16.getName());     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13
    L11:
        e = move-exception;
        Log.e(TAG, "Cannot access method " + r5 + " on View \"" + Debug.getName(r17) + "\"", e);
        return;
    L13:
        e = move-exception;
        Log.e(TAG, "No method " + r5 + " on View \"" + Debug.getName(r17) + "\"", e);
        return;
    L9:
        e = move-exception;
        Log.e(TAG, "Cannot invoke method " + r5 + " on View \"" + Debug.getName(r17) + "\"", e);
    }
}
