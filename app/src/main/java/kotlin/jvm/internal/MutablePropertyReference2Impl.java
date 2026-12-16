package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes7.dex */
public class MutablePropertyReference2Impl extends MutablePropertyReference2 {
    @Override // kotlin.reflect.KProperty2
    public Object w(Object r3, Object r4) {
        return getGetter().call(new Object[]{r3, r4});
    }
}
