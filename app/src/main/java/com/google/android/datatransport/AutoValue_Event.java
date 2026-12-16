package com.google.android.datatransport;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_Event<T> extends Event<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f32803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f32804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Priority f32805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ProductData f32806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final EventContext f32807e;

    AutoValue_Event(Integer r3, Object r4, Priority r5, ProductData r6, EventContext r7) {
        this.f32803a = r3;
        if (r4 == null) goto L11;
        this.f32804b = r4;
        if (r5 == null) goto L9;
        this.f32805c = r5;
        this.f32806d = r6;
        this.f32807e = r7;
        return;
    L9:
        throw new NullPointerException("Null priority");
    L11:
        throw new NullPointerException("Null payload");
    }

    @Override // com.google.android.datatransport.Event
    public Integer a() {
        return this.f32803a;
    }

    @Override // com.google.android.datatransport.Event
    public EventContext b() {
        return this.f32807e;
    }

    @Override // com.google.android.datatransport.Event
    public Object c() {
        return this.f32804b;
    }

    @Override // com.google.android.datatransport.Event
    public Priority d() {
        return this.f32805c;
    }

    @Override // com.google.android.datatransport.Event
    public ProductData e() {
        return this.f32806d;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Event) == false) goto L33;
        Event r6 = (Event) r5;
        Integer r3 = this.f32803a;
        if (r3 != null) goto L13;
        if (r6.a() != null) goto L33;
    L15:
        if (this.f32804b.equals(r6.c()) == false) goto L33;
        if (this.f32805c.equals(r6.d()) == false) goto L33;
        ProductData r4 = this.f32806d;
        if (r4 != null) goto L24;
        if (r6.e() != null) goto L33;
    L25:
        EventContext r7 = this.f32807e;
        if (r7 != null) goto L31;
        if (r6.b() != null) goto L33;
    L32:
        return true;
    L31:
        if (r7.equals(r6.b()) == false) goto L33;
    L24:
        if (r4.equals(r6.e()) == false) goto L33;
    L13:
        if (r3.equals(r6.a()) == true) goto L15;
    L33:
        return false;
    }

    public int hashCode() {
        Integer r3 = this.f32803a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = (((((r5 ^ 1000003) * 1000003) ^ this.f32804b.hashCode()) * 1000003) ^ this.f32805c.hashCode()) * 1000003;
        ProductData r7 = this.f32806d;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 ^ r8) * 1000003;
        EventContext r10 = this.f32807e;
        if (r10 == null) goto L15;
        r4 = r10.hashCode();
    L15:
        return r9 ^ r4;
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public String toString() {
        return "Event{code=" + this.f32803a + ", payload=" + this.f32804b + ", priority=" + this.f32805c + ", productData=" + this.f32806d + ", eventContext=" + this.f32807e + "}";
    }
}
