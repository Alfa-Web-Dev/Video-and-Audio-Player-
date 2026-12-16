package androidx.media3.exoplayer.dash.manifest;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class BaseUrl {
    public static final int DEFAULT_DVB_PRIORITY = 1;
    public static final int DEFAULT_WEIGHT = 1;
    public static final int PRIORITY_UNSET = Integer.MIN_VALUE;
    public final int priority;
    public final String serviceLocation;
    public final String url;
    public final int weight;

    public BaseUrl(String r3) {
        this(r3, r3, Integer.MIN_VALUE, 1);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof BaseUrl) == true) goto L8;
        return false;
    L8:
        BaseUrl r6 = (BaseUrl) r5;
        if (this.priority == r6.priority) goto L11;
    L17:
        return false;
    L11:
        if (this.weight != r6.weight) goto L17;
        if (Objects.equals(this.url, r6.url) == false) goto L17;
        if (Objects.equals(this.serviceLocation, r6.serviceLocation) == false) goto L17;
        return true;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.url, this.serviceLocation, Integer.valueOf(this.priority), Integer.valueOf(this.weight)});
    }

    public BaseUrl(String r3, String r4, int r5, int r6) {
        this.url = r3;
        this.serviceLocation = r4;
        this.priority = r5;
        this.weight = r6;
    }
}
