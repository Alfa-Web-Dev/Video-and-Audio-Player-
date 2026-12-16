package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes7.dex */
public class MutablePropertyReference0Impl extends MutablePropertyReference0 {
    public MutablePropertyReference0Impl(Object r3, Class r4, String r5, String r6, int r7) {
        super(r3, r4, r5, r6, r7);
    }

    public Object get() {
        return getGetter().call(new Object[0]);
    }

    public void set(Object r3) {
        getSetter().call(new Object[]{r3});
    }
}
