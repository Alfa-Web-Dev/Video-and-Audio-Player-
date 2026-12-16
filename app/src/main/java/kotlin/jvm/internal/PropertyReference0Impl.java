package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes7.dex */
public class PropertyReference0Impl extends PropertyReference0 {
    public PropertyReference0Impl(Object r3, Class r4, String r5, String r6, int r7) {
        super(r3, r4, r5, r6, r7);
    }

    @Override // kotlin.reflect.KProperty0
    public Object get() {
        return getGetter().call(new Object[0]);
    }
}
