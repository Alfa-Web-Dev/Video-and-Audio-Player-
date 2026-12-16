package com.inmobi.media.ads.network.common.model;

import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/inmobi/media/ads/network/common/model/TrackersV2;", "", "<init>", "()V", "type", "", "getType$annotations", "getType", "()Ljava/lang/String;", "url", "", "getUrl", "()Ljava/util/List;", "imExts", "getImExts", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TrackersV2 {

    @NotNull
    private final List<String> imExts;

    @Nullable
    private final String type;

    @NotNull
    private final List<String> url;

    public TrackersV2() {
        this.url = new ArrayList();
        this.imExts = new ArrayList();
    }

    public static /* synthetic */ void getType$annotations() {
    }

    @NotNull
    public final List<String> getImExts() {
        return this.imExts;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final List<String> getUrl() {
        return this.url;
    }
}
