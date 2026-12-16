package com.inmobi.media.videoPlayer.model;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/inmobi/media/videoPlayer/model/HtmlOmidTracker;", "", "<init>", "()V", "vendor", "", "getVendor", "()Ljava/lang/String;", "setVendor", "(Ljava/lang/String;)V", "verificationParams", "getVerificationParams", "setVerificationParams", "url", "getUrl", "setUrl", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HtmlOmidTracker {

    @NotNull
    private String url;

    @NotNull
    private String vendor;

    @Nullable
    private String verificationParams;

    public HtmlOmidTracker() {
        this.vendor = "";
        this.url = "";
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final String getVendor() {
        return this.vendor;
    }

    @Nullable
    public final String getVerificationParams() {
        return this.verificationParams;
    }

    public final void setUrl(@NotNull String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.url = r3;
    }

    public final void setVendor(@NotNull String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.vendor = r3;
    }

    public final void setVerificationParams(@Nullable String r3) {
        this.verificationParams = r3;
    }
}
