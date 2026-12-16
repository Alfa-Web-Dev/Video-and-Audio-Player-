package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.util.Log;
import androidx.constraintlayout.core.Metrics;
import cz.msebera.android.httpclient.message.TokenParser;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayoutStatistics {
    public static final int DURATION_OF_CHILD_MEASURES = 5;
    public static final int DURATION_OF_LAYOUT = 7;
    public static final int DURATION_OF_MEASURES = 6;
    private static int MAX_WORD = 25;
    public static final int NUMBER_OF_CHILD_MEASURES = 4;
    public static final int NUMBER_OF_CHILD_VIEWS = 3;
    public static final int NUMBER_OF_EQUATIONS = 9;
    public static final int NUMBER_OF_LAYOUTS = 1;
    public static final int NUMBER_OF_ON_MEASURES = 2;
    public static final int NUMBER_OF_SIMPLE_EQUATIONS = 10;
    public static final int NUMBER_OF_VARIABLES = 8;
    private static final String WORD_PAD = null;
    ConstraintLayout mConstraintLayout;
    private final Metrics mMetrics;

    static {
        WORD_PAD = new String(new char[25]).replace(0, TokenParser.SP);
    }

    public ConstraintLayoutStatistics(ConstraintLayout r3) {
        this.mMetrics = new Metrics();
        attach(r3);
    }

    private String compare(DecimalFormat r7, ConstraintLayoutStatistics r8, int r9) {
        String r10 = fmt(r7, getValue(r9) * 1.0E-6f, 7) + " -> " + fmt(r7, r8.getValue(r9) * 1.0E-6f, 7) + "ms";
        String r11 = WORD_PAD + geName(r9);
        return "CL Perf: " + (r11.substring(r11.length() - MAX_WORD) + " = ") + r10;
    }

    private String fmt(DecimalFormat r5, float r6, int r7) {
        String r8 = new String(new char[r7]).replace(0, TokenParser.SP) + r5.format(r6);
        return r8.substring(r8.length() - r7);
    }

    @SuppressLint({"LogConditional"})
    private void log(String r5) {
        StackTraceElement r3 = new Throwable().getStackTrace()[2];
        Log.v(r5, "CL Perf: --------  Performance .(" + r3.getFileName() + ":" + r3.getLineNumber() + ")  ------ ");
        DecimalFormat r4 = new DecimalFormat("###.000");
        Log.v(r5, log(r4, 5));
        Log.v(r5, log(r4, 7));
        Log.v(r5, log(r4, 6));
        Log.v(r5, log(1));
        Log.v(r5, log(2));
        Log.v(r5, log(3));
        Log.v(r5, log(4));
        Log.v(r5, log(8));
        Log.v(r5, log(9));
        Log.v(r5, log(10));
    }

    public void attach(ConstraintLayout r3) {
        r3.fillMetrics(this.mMetrics);
        this.mConstraintLayout = r3;
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m42clone() throws CloneNotSupportedException {
        return clone();
    }

    public void detach() {
        ConstraintLayout r3 = this.mConstraintLayout;
        if (r3 == null) goto L6;
        r3.fillMetrics(null);
        return;
    }

    String geName(int r3) {
        switch(r3) {
            case 1: goto L23;
            case 2: goto L21;
            case 3: goto L19;
            case 4: goto L17;
            case 5: goto L15;
            case 6: goto L13;
            case 7: goto L11;
            case 8: goto L9;
            case 9: goto L7;
            case 10: goto L5;
            default: goto L3;
        };
    L3:
        return "";
    L5:
        return "SimpleEquations";
    L7:
        return "SolverEquations";
    L9:
        return "SolverVariables";
    L11:
        return "MeasuresLayoutDuration";
    L13:
        return "MeasureDuration";
    L15:
        return "MeasuresWidgetsDuration ";
    L17:
        return "ChildrenMeasures";
    L19:
        return "ChildCount";
    L21:
        return "MeasureCalls";
    L23:
        return "NumberOfLayouts";
    }

    public long getValue(int r3) {
        switch(r3) {
            case 1: goto L24;
            case 2: goto L22;
            case 3: goto L20;
            case 4: goto L18;
            case 5: goto L16;
            case 6: goto L14;
            case 7: goto L12;
            case 8: goto L10;
            case 9: goto L8;
            case 10: goto L6;
            default: goto L3;
        };
    L3:
        return 0;
    L6:
        return this.mMetrics.mSimpleEquations;
    L8:
        return this.mMetrics.mEquations;
    L10:
        return this.mMetrics.mVariables;
    L12:
        return this.mMetrics.measuresLayoutDuration;
    L14:
        return this.mMetrics.mMeasureDuration;
    L16:
        return this.mMetrics.measuresWidgetsDuration;
    L18:
        return this.mMetrics.mNumberOfMeasures;
    L20:
        return this.mMetrics.mChildCount;
    L22:
        return this.mMetrics.mMeasureCalls;
    L24:
        return this.mMetrics.mNumberOfLayouts;
    }

    public void logSummary(String r3) {
        log(r3);
    }

    public void reset() {
        this.mMetrics.reset();
    }

    public ConstraintLayoutStatistics clone() {
        return new ConstraintLayoutStatistics(this);
    }

    @SuppressLint({"LogConditional"})
    public void logSummary(String r6, ConstraintLayoutStatistics r7) {
        if (r7 != null) goto L5;
        log(r6);
        return;
    L5:
        DecimalFormat r3 = new DecimalFormat("###.000");
        StackTraceElement r4 = new Throwable().getStackTrace()[1];
        Log.v(r6, "CL Perf: -=  Performance .(" + r4.getFileName() + ":" + r4.getLineNumber() + ")  =- ");
        Log.v(r6, compare(r3, r7, 5));
        Log.v(r6, compare(r3, r7, 7));
        Log.v(r6, compare(r3, r7, 6));
        Log.v(r6, compare(r7, 1));
        Log.v(r6, compare(r7, 2));
        Log.v(r6, compare(r7, 3));
        Log.v(r6, compare(r7, 4));
        Log.v(r6, compare(r7, 8));
        Log.v(r6, compare(r7, 9));
        Log.v(r6, compare(r7, 10));
    }

    public ConstraintLayoutStatistics(ConstraintLayoutStatistics r3) {
        Metrics r4 = new Metrics();
        this.mMetrics = r4;
        r4.copy(r3.mMetrics);
    }

    private String compare(ConstraintLayoutStatistics r4, int r5) {
        String r6 = getValue(r5) + " -> " + r4.getValue(r5);
        String r7 = WORD_PAD + geName(r5);
        return "CL Perf: " + (r7.substring(r7.length() - MAX_WORD) + " = ") + r6;
    }

    private String log(DecimalFormat r3, int r4) {
        String r5 = fmt(r3, getValue(r4) * 1.0E-6f, 7);
        String r6 = WORD_PAD + geName(r4);
        return "CL Perf: " + (r6.substring(r6.length() - MAX_WORD) + " = ") + r5;
    }

    private String log(int r4) {
        String r3 = Long.toString(getValue(r4));
        String r5 = WORD_PAD + geName(r4);
        return "CL Perf: " + (r5.substring(r5.length() - MAX_WORD) + " = ") + r3;
    }
}
