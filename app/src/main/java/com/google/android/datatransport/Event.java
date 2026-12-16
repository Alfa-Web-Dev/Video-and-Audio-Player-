package com.google.android.datatransport;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class Event<T> {
    public Event() {
    }

    public static Event f(int r6, Object r7) {
        return new AutoValue_Event(Integer.valueOf(r6), r7, Priority.f32813a, null, null);
    }

    public static Event g(Object r6) {
        return new AutoValue_Event(null, r6, Priority.f32813a, null, null);
    }

    public static Event h(Object r6, ProductData r7) {
        return new AutoValue_Event(null, r6, Priority.f32813a, r7, null);
    }

    public static Event i(int r6, Object r7) {
        return new AutoValue_Event(Integer.valueOf(r6), r7, Priority.f32814b, null, null);
    }

    public static Event j(Object r6) {
        return new AutoValue_Event(null, r6, Priority.f32814b, null, null);
    }

    public static Event k(Object r6) {
        return new AutoValue_Event(null, r6, Priority.f32815c, null, null);
    }

    public abstract Integer a();

    public abstract EventContext b();

    public abstract Object c();

    public abstract Priority d();

    public abstract ProductData e();
}
