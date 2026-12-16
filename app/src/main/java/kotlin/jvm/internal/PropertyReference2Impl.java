package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes7.dex */
public class PropertyReference2Impl extends PropertyReference2 {
    public PropertyReference2Impl(Class r3, String r4, String r5, int r6) {
        super(r3, r4, r5, r6);
    }

    @Override // kotlin.reflect.KProperty2
    public Object w(Object r3, Object r4) {
        return getGetter().call(new Object[]{r3, r4});
    }
}
