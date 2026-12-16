package androidx.dynamicanimation.animation;

/* JADX INFO: loaded from: classes.dex */
public final class FloatValueHolder {
    private float mValue;

    public FloatValueHolder() {
        this.mValue = 0.0f;
    }

    public float getValue() {
        return this.mValue;
    }

    public void setValue(float r3) {
        this.mValue = r3;
    }

    public FloatValueHolder(float r3) {
        this.mValue = 0.0f;
        setValue(r3);
    }
}
