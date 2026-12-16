package androidx.media3.muxer;

import java.util.AbstractMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ Map.Entry a(Object r3, Object r4) {
        Objects.requireNonNull(r3);
        Objects.requireNonNull(r4);
        return new AbstractMap.SimpleImmutableEntry(r3, r4);
    }
}
