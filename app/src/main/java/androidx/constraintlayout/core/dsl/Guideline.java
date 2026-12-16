package androidx.constraintlayout.core.dsl;

/* JADX INFO: loaded from: classes.dex */
public abstract class Guideline extends Helper {
    private int mEnd;
    private float mPercent;
    private int mStart;

    Guideline(String r3) {
        super(r3, new Helper.HelperType(""));
        this.mStart = Integer.MIN_VALUE;
        this.mEnd = Integer.MIN_VALUE;
        this.mPercent = Float.NaN;
    }

    public int getEnd() {
        return this.mEnd;
    }

    public float getPercent() {
        return this.mPercent;
    }

    public int getStart() {
        return this.mStart;
    }

    public void setEnd(int r3) {
        this.mEnd = r3;
        this.configMap.put("end", String.valueOf(r3));
    }

    public void setPercent(float r3) {
        this.mPercent = r3;
        this.configMap.put("percent", String.valueOf(r3));
    }

    public void setStart(int r3) {
        this.mStart = r3;
        this.configMap.put("start", String.valueOf(r3));
    }
}
