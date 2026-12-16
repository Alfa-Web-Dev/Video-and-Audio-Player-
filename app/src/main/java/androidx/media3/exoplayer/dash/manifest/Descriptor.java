package androidx.media3.exoplayer.dash.manifest;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class Descriptor {

    @Nullable
    public final String id;
    public final String schemeIdUri;

    @Nullable
    public final String value;

    public Descriptor(String r3, @Nullable String r4, @Nullable String r5) {
        this.schemeIdUri = r3;
        this.value = r4;
        this.id = r5;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (Descriptor.class != r5.getClass()) goto L17;
        Descriptor r6 = (Descriptor) r5;
        if (Objects.equals(this.schemeIdUri, r6.schemeIdUri) == false) goto L17;
        if (Objects.equals(this.value, r6.value) == false) goto L17;
        if (Objects.equals(this.id, r6.id) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r3 = this.schemeIdUri.hashCode() * 31;
        String r4 = this.value;
        int r5 = 0;
        if (r4 == null) goto L5;
        int r6 = r4.hashCode();
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.id;
        if (r8 == null) goto L10;
        r5 = r8.hashCode();
    L10:
        return r7 + r5;
    L5:
        r6 = 0;
        goto L6
    }
}
