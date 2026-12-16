package com.rocks.videostudio.engine;

import android.net.Uri;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003JG\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0017\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0010¨\u0006$"}, d2 = {"Lcom/rocks/videostudio/engine/MediaInput;", "", "uri", "Landroid/net/Uri;", "isImage", "", "mimeType", "", "durationMs", "", "startMs", "endMs", "<init>", "(Landroid/net/Uri;ZLjava/lang/String;JJJ)V", "getUri", "()Landroid/net/Uri;", "()Z", "getMimeType", "()Ljava/lang/String;", "getDurationMs", "()J", "getStartMs", "getEndMs", "isTrimmed", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaInput {
    private final long durationMs;
    private final long endMs;
    private final boolean isImage;

    @Nullable
    private final String mimeType;
    private final long startMs;

    @NotNull
    private final Uri uri;

    public MediaInput(@NotNull Uri r3, boolean r4, @Nullable String r5, long r6, long r7, long r9) {
        Intrinsics.h(r3, "uri");
        this.uri = r3;
        this.isImage = r4;
        this.mimeType = r5;
        this.durationMs = r6;
        this.startMs = r7;
        this.endMs = r9;
    }

    public static /* synthetic */ MediaInput copy$default(MediaInput r3, Uri r4, boolean r5, String r6, long r7, long r8, long r9, int r10, Object r11) {
        if ((r10 & 1) == 0) goto L6;
        r4 = r3.uri;
    L6:
        if ((r10 & 2) == 0) goto L9;
        r5 = r3.isImage;
    L9:
        if ((r10 & 4) == 0) goto L12;
        r6 = r3.mimeType;
    L12:
        if ((r10 & 8) == 0) goto L15;
        r7 = r3.durationMs;
    L15:
        if ((r10 & 16) == 0) goto L18;
        r8 = r3.startMs;
    L18:
        if ((r10 & 32) == 0) goto L20;
        r9 = r3.endMs;
    L20:
        long r12 = r9;
        long r13 = r8;
        long r14 = r7;
        String r15 = r6;
        Uri r16 = r4;
        return r3.copy(r16, r5, r15, r14, r13, r12);
    }

    @NotNull
    public final Uri component1() {
        return this.uri;
    }

    public final boolean component2() {
        return this.isImage;
    }

    @Nullable
    public final String component3() {
        return this.mimeType;
    }

    public final long component4() {
        return this.durationMs;
    }

    public final long component5() {
        return this.startMs;
    }

    public final long component6() {
        return this.endMs;
    }

    @NotNull
    public final MediaInput copy(@NotNull Uri r12, boolean r13, @Nullable String r14, long r15, long r17, long r19) {
        Intrinsics.h(r12, "uri");
        return new MediaInput(r12, r13, r14, r15, r17, r19);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof MediaInput) == true) goto L8;
        return false;
    L8:
        MediaInput r9 = (MediaInput) r8;
        if (Intrinsics.c(this.uri, r9.uri) == true) goto L12;
        return false;
    L12:
        if (this.isImage == r9.isImage) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.mimeType, r9.mimeType) == true) goto L18;
        return false;
    L18:
        if (this.durationMs == r9.durationMs) goto L21;
        return false;
    L21:
        if (this.startMs == r9.startMs) goto L24;
        return false;
    L24:
        if (this.endMs == r9.endMs) goto L26;
        return false;
    L26:
        return true;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final long getEndMs() {
        return this.endMs;
    }

    @Nullable
    public final String getMimeType() {
        return this.mimeType;
    }

    public final long getStartMs() {
        return this.startMs;
    }

    @NotNull
    public final Uri getUri() {
        return this.uri;
    }

    public int hashCode() {
        int r3 = ((this.uri.hashCode() * 31) + Boolean.hashCode(this.isImage)) * 31;
        String r4 = this.mimeType;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return ((((((r3 + r5) * 31) + Long.hashCode(this.durationMs)) * 31) + Long.hashCode(this.startMs)) * 31) + Long.hashCode(this.endMs);
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public final boolean isImage() {
        return this.isImage;
    }

    public final boolean isTrimmed() {
        if (this.isImage == false) goto L5;
        return false;
    L5:
        if (this.endMs <= this.startMs) goto L10;
        return true;
    L10:
        return false;
    }

    @NotNull
    public String toString() {
        return "MediaInput(uri=" + this.uri + ", isImage=" + this.isImage + ", mimeType=" + this.mimeType + ", durationMs=" + this.durationMs + ", startMs=" + this.startMs + ", endMs=" + this.endMs + ")";
    }

    public /* synthetic */ MediaInput(Uri r3, boolean r4, String r5, long r6, long r8, long r10, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 16) == 0) goto L6;
        r8 = 0;
    L6:
        if ((r12 & 32) == 0) goto L9;
        long r11 = 0;
    L10:
        this(r3, r4, r5, r6, r8, r11);
        return;
    L9:
        r11 = r10;
        goto L10
    }
}
