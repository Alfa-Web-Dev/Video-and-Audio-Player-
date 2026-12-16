package androidx.transition;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.PathParser;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes2.dex */
public class PatternPathMotion extends PathMotion {
    private Path mOriginalPatternPath;

    @NonNull
    private final Path mPatternPath;
    private final Matrix mTempMatrix;

    public PatternPathMotion() {
        Path r3 = new Path();
        this.mPatternPath = r3;
        this.mTempMatrix = new Matrix();
        r3.lineTo(1.0f, 0.0f);
        this.mOriginalPatternPath = r3;
    }

    private static float distance(float r3, float r4) {
        return (float) Math.sqrt((r3 * r3) + (r4 * r4));
    }

    @Override // androidx.transition.PathMotion
    @NonNull
    public Path getPath(float r4, float r5, float r6, float r7) {
        float r8 = r6 - r4;
        float r9 = r7 - r5;
        float r3 = distance(r8, r9);
        double r10 = Math.atan2(r9, r8);
        this.mTempMatrix.setScale(r3, r3);
        this.mTempMatrix.postRotate((float) Math.toDegrees(r10));
        this.mTempMatrix.postTranslate(r4, r5);
        Path r11 = new Path();
        this.mPatternPath.transform(this.mTempMatrix, r11);
        return r11;
    }

    @NonNull
    public Path getPatternPath() {
        return this.mOriginalPatternPath;
    }

    public void setPatternPath(@NonNull Path r9) {
        PathMeasure r3 = new PathMeasure(r9, false);
        float[] r4 = new float[2];
        r3.getPosTan(r3.getLength(), r4, null);
        float r5 = r4[0];
        float r6 = r4[1];
        r3.getPosTan(0.0f, r4, null);
        float r7 = r4[0];
        float r8 = r4[1];
        if (r7 == r5) goto L5;
    L9:
        this.mTempMatrix.setTranslate(-r7, -r8);
        float r10 = r5 - r7;
        float r11 = r6 - r8;
        float r12 = 1.0f / distance(r10, r11);
        this.mTempMatrix.postScale(r12, r12);
        this.mTempMatrix.postRotate((float) Math.toDegrees(-Math.atan2(r11, r10)));
        r9.transform(this.mTempMatrix, this.mPatternPath);
        this.mOriginalPatternPath = r9;
        return;
    L5:
        if (r8 != r6) goto L9;
        throw new IllegalArgumentException("pattern must not end at the starting point");
    }

    public PatternPathMotion(@NonNull Context r3, @NonNull AttributeSet r4) {
        this.mPatternPath = new Path();
        this.mTempMatrix = new Matrix();
        TypedArray r5 = r3.obtainStyledAttributes(r4, Styleable.PATTERN_PATH_MOTION);
        String r6 = TypedArrayUtils.getNamedString(r5, (XmlPullParser) r4, "patternPathData", 0);     // Catch: Throwable -> L8
        if (r6 == null) goto L11;
        setPatternPath(PathParser.createPathFromPathData(r6));     // Catch: Throwable -> L8
        r5.recycle();
        return;
    L11:
        throw new RuntimeException("pathData must be supplied for patternPathMotion");     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        r5.recycle();
        throw th;
    }

    public PatternPathMotion(@NonNull Path r3) {
        this.mPatternPath = new Path();
        this.mTempMatrix = new Matrix();
        setPatternPath(r3);
    }
}
