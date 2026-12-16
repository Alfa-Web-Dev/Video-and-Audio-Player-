package androidx.constraintlayout.core.dsl;

/* JADX INFO: loaded from: classes.dex */
public class Transition {
    private final int DEFAULT_DURATION;
    private final float DEFAULT_STAGGER;
    final int UNSET;
    private String mConstraintSetEnd;
    private String mConstraintSetStart;
    private int mDefaultInterpolator;
    private int mDefaultInterpolatorID;
    private String mDefaultInterpolatorString;
    private int mDuration;
    private String mId;
    private KeyFrames mKeyFrames;
    private OnSwipe mOnSwipe;
    private float mStagger;

    public Transition(String r6, String r7) {
        this.mOnSwipe = null;
        this.UNSET = -1;
        this.DEFAULT_DURATION = 400;
        this.DEFAULT_STAGGER = 0.0f;
        this.mId = null;
        this.mConstraintSetEnd = null;
        this.mConstraintSetStart = null;
        this.mDefaultInterpolator = 0;
        this.mDefaultInterpolatorString = null;
        this.mDefaultInterpolatorID = -1;
        this.mDuration = 400;
        this.mStagger = 0.0f;
        this.mKeyFrames = new KeyFrames();
        this.mId = "default";
        this.mConstraintSetStart = r6;
        this.mConstraintSetEnd = r7;
    }

    public String getId() {
        return this.mId;
    }

    public void setDuration(int r3) {
        this.mDuration = r3;
    }

    public void setFrom(String r3) {
        this.mConstraintSetStart = r3;
    }

    public void setId(String r3) {
        this.mId = r3;
    }

    public void setKeyFrames(Keys r3) {
        this.mKeyFrames.add(r3);
    }

    public void setOnSwipe(OnSwipe r3) {
        this.mOnSwipe = r3;
    }

    public void setStagger(float r3) {
        this.mStagger = r3;
    }

    public void setTo(String r3) {
        this.mConstraintSetEnd = r3;
    }

    String toJson() {
        return toString();
    }

    public String toString() {
        String r3 = this.mId + ":{\nfrom:'" + this.mConstraintSetStart + "',\nto:'" + this.mConstraintSetEnd + "',\n";
        if (this.mDuration == 400) goto L6;
        r3 = r3 + "duration:" + this.mDuration + ",\n";
    L6:
        if (this.mStagger == 0.0f) goto L9;
        r3 = r3 + "stagger:" + this.mStagger + ",\n";
    L9:
        if (this.mOnSwipe == null) goto L12;
        r3 = r3 + this.mOnSwipe.toString();
    L12:
        return (r3 + this.mKeyFrames.toString()) + "},\n";
    }

    public Transition(String r6, String r7, String r8) {
        this.mOnSwipe = null;
        this.UNSET = -1;
        this.DEFAULT_DURATION = 400;
        this.DEFAULT_STAGGER = 0.0f;
        this.mId = null;
        this.mConstraintSetEnd = null;
        this.mConstraintSetStart = null;
        this.mDefaultInterpolator = 0;
        this.mDefaultInterpolatorString = null;
        this.mDefaultInterpolatorID = -1;
        this.mDuration = 400;
        this.mStagger = 0.0f;
        this.mKeyFrames = new KeyFrames();
        this.mId = r6;
        this.mConstraintSetStart = r7;
        this.mConstraintSetEnd = r8;
    }
}
