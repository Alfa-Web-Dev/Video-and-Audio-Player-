package com.unity3d.ads.core.data.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003JS\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\fHÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/unity3d/ads/core/data/model/CachedFile;", "", "url", "", "name", "file", "Ljava/io/File;", "extension", "contentLength", "", "protocol", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;Ljava/lang/String;JLjava/lang/String;I)V", "getUrl", "()Ljava/lang/String;", "getName", "getFile", "()Ljava/io/File;", "getExtension", "getContentLength", "()J", "getProtocol", "getPriority", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CachedFile {
    private final long contentLength;

    @Nullable
    private final String extension;

    @Nullable
    private final File file;

    @NotNull
    private final String name;
    private final int priority;

    @NotNull
    private final String protocol;

    @NotNull
    private final String url;

    public CachedFile(@NotNull String r3, @NotNull String r4, @Nullable File r5, @Nullable String r6, long r7, @NotNull String r8, int r9) {
        Intrinsics.h(r3, "url");
        Intrinsics.h(r4, "name");
        Intrinsics.h(r8, "protocol");
        this.url = r3;
        this.name = r4;
        this.file = r5;
        this.extension = r6;
        this.contentLength = r7;
        this.protocol = r8;
        this.priority = r9;
    }

    public static /* synthetic */ CachedFile copy$default(CachedFile r3, String r4, String r5, File r6, String r7, long r8, String r9, int r10, int r11, Object r12) {
        if ((r11 & 1) == 0) goto L6;
        r4 = r3.url;
    L6:
        if ((r11 & 2) == 0) goto L9;
        r5 = r3.name;
    L9:
        if ((r11 & 4) == 0) goto L12;
        r6 = r3.file;
    L12:
        if ((r11 & 8) == 0) goto L15;
        r7 = r3.extension;
    L15:
        if ((r11 & 16) == 0) goto L18;
        r8 = r3.contentLength;
    L18:
        if ((r11 & 32) == 0) goto L21;
        r9 = r3.protocol;
    L21:
        if ((r11 & 64) == 0) goto L23;
        r10 = r3.priority;
    L23:
        long r13 = r8;
        File r14 = r6;
        String r15 = r7;
        String r16 = r4;
        String r17 = r5;
        return r3.copy(r16, r17, r14, r15, r13, r9, r10);
    }

    @NotNull
    public final String component1() {
        return this.url;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @Nullable
    public final File component3() {
        return this.file;
    }

    @Nullable
    public final String component4() {
        return this.extension;
    }

    public final long component5() {
        return this.contentLength;
    }

    @NotNull
    public final String component6() {
        return this.protocol;
    }

    public final int component7() {
        return this.priority;
    }

    @NotNull
    public final CachedFile copy(@NotNull String r11, @NotNull String r12, @Nullable File r13, @Nullable String r14, long r15, @NotNull String r17, int r18) {
        Intrinsics.h(r11, "url");
        Intrinsics.h(r12, "name");
        Intrinsics.h(r17, "protocol");
        return new CachedFile(r11, r12, r13, r14, r15, r17, r18);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof CachedFile) == true) goto L8;
        return false;
    L8:
        CachedFile r9 = (CachedFile) r8;
        if (Intrinsics.c(this.url, r9.url) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.name, r9.name) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.file, r9.file) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.extension, r9.extension) == true) goto L21;
        return false;
    L21:
        if (this.contentLength == r9.contentLength) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.protocol, r9.protocol) == true) goto L27;
        return false;
    L27:
        if (this.priority == r9.priority) goto L29;
        return false;
    L29:
        return true;
    }

    public final long getContentLength() {
        return this.contentLength;
    }

    @Nullable
    public final String getExtension() {
        return this.extension;
    }

    @Nullable
    public final File getFile() {
        return this.file;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getPriority() {
        return this.priority;
    }

    @NotNull
    public final String getProtocol() {
        return this.protocol;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int r3 = ((this.url.hashCode() * 31) + this.name.hashCode()) * 31;
        File r4 = this.file;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.extension;
        if (r8 == null) goto L11;
        r5 = r8.hashCode();
    L11:
        return ((((((r7 + r5) * 31) + Long.hashCode(this.contentLength)) * 31) + this.protocol.hashCode()) * 31) + Integer.hashCode(this.priority);
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "CachedFile(url=" + this.url + ", name=" + this.name + ", file=" + this.file + ", extension=" + this.extension + ", contentLength=" + this.contentLength + ", protocol=" + this.protocol + ", priority=" + this.priority + ')';
    }

    public /* synthetic */ CachedFile(String r10, String r11, File r12, String r13, long r14, String r16, int r17, int r18, DefaultConstructorMarker r19) {
        if ((r18 & 4) == 0) goto L5;
        r12 = null;
    L5:
        File r3 = r12;
        if ((r18 & 8) == 0) goto L8;
        String r4 = "";
    L10:
        if ((r18 & 16) == 0) goto L12;
        long r5 = -1;
    L14:
        if ((r18 & 32) == 0) goto L16;
        String r7 = "";
    L18:
        if ((r18 & 64) == 0) goto L21;
        int r8 = Integer.MAX_VALUE;
    L22:
        this(r10, r11, r3, r4, r5, r7, r8);
        return;
    L21:
        r8 = r17;
        goto L22
    L16:
        r7 = r16;
        goto L18
    L12:
        r5 = r14;
        goto L14
    L8:
        r4 = r13;
        goto L10
    }
}
