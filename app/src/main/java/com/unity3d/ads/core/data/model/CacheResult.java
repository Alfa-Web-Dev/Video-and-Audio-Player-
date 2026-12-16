package com.unity3d.ads.core.data.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.inmobi.unification.sdk.InitializationStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/unity3d/ads/core/data/model/CacheResult;", "", "<init>", "()V", InitializationStatus.SUCCESS, "Failure", "Lcom/unity3d/ads/core/data/model/CacheResult$Failure;", "Lcom/unity3d/ads/core/data/model/CacheResult$Success;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class CacheResult {

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/unity3d/ads/core/data/model/CacheResult$Failure;", "Lcom/unity3d/ads/core/data/model/CacheResult;", "error", "Lcom/unity3d/ads/core/data/model/CacheError;", "source", "Lcom/unity3d/ads/core/data/model/CacheSource;", "reason", "", "<init>", "(Lcom/unity3d/ads/core/data/model/CacheError;Lcom/unity3d/ads/core/data/model/CacheSource;Ljava/lang/Throwable;)V", "getError", "()Lcom/unity3d/ads/core/data/model/CacheError;", "getSource", "()Lcom/unity3d/ads/core/data/model/CacheSource;", "getReason", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Failure extends CacheResult {

        @NotNull
        private final CacheError error;

        @Nullable
        private final Throwable reason;

        @NotNull
        private final CacheSource source;

        public Failure(@NotNull CacheError r3, @NotNull CacheSource r4, @Nullable Throwable r5) {
            Intrinsics.h(r3, "error");
            Intrinsics.h(r4, "source");
            super(null);
            this.error = r3;
            this.source = r4;
            this.reason = r5;
        }

        public static /* synthetic */ Failure copy$default(Failure r3, CacheError r4, CacheSource r5, Throwable r6, int r7, Object r8) {
            if ((r7 & 1) == 0) goto L6;
            r4 = r3.error;
        L6:
            if ((r7 & 2) == 0) goto L9;
            r5 = r3.source;
        L9:
            if ((r7 & 4) == 0) goto L12;
            r6 = r3.reason;
        L12:
            return r3.copy(r4, r5, r6);
        }

        @NotNull
        public final CacheError component1() {
            return this.error;
        }

        @NotNull
        public final CacheSource component2() {
            return this.source;
        }

        @Nullable
        public final Throwable component3() {
            return this.reason;
        }

        @NotNull
        public final Failure copy(@NotNull CacheError r3, @NotNull CacheSource r4, @Nullable Throwable r5) {
            Intrinsics.h(r3, "error");
            Intrinsics.h(r4, "source");
            return new Failure(r3, r4, r5);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof Failure) == true) goto L8;
            return false;
        L8:
            Failure r6 = (Failure) r5;
            if (this.error == r6.error) goto L12;
            return false;
        L12:
            if (this.source == r6.source) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.reason, r6.reason) == true) goto L17;
            return false;
        L17:
            return true;
        }

        @NotNull
        public final CacheError getError() {
            return this.error;
        }

        @Nullable
        public final Throwable getReason() {
            return this.reason;
        }

        @NotNull
        public final CacheSource getSource() {
            return this.source;
        }

        public int hashCode() {
            int r3 = ((this.error.hashCode() * 31) + this.source.hashCode()) * 31;
            Throwable r4 = this.reason;
            if (r4 != null) goto L5;
            int r5 = 0;
        L7:
            return r3 + r5;
        L5:
            r5 = r4.hashCode();
            goto L7
        }

        @NotNull
        public String toString() {
            return "Failure(error=" + this.error + ", source=" + this.source + ", reason=" + this.reason + ')';
        }

        public /* synthetic */ Failure(CacheError r3, CacheSource r4, Throwable r5, int r6, DefaultConstructorMarker r7) {
            if ((r6 & 2) == 0) goto L6;
            r4 = CacheSource.LOCAL;
        L6:
            if ((r6 & 4) == 0) goto L8;
            r5 = null;
        L8:
            this(r3, r4, r5);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/unity3d/ads/core/data/model/CacheResult$Success;", "Lcom/unity3d/ads/core/data/model/CacheResult;", "cachedFile", "Lcom/unity3d/ads/core/data/model/CachedFile;", "source", "Lcom/unity3d/ads/core/data/model/CacheSource;", "<init>", "(Lcom/unity3d/ads/core/data/model/CachedFile;Lcom/unity3d/ads/core/data/model/CacheSource;)V", "getCachedFile", "()Lcom/unity3d/ads/core/data/model/CachedFile;", "getSource", "()Lcom/unity3d/ads/core/data/model/CacheSource;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Success extends CacheResult {

        @NotNull
        private final CachedFile cachedFile;

        @NotNull
        private final CacheSource source;

        public Success(@NotNull CachedFile r3, @NotNull CacheSource r4) {
            Intrinsics.h(r3, "cachedFile");
            Intrinsics.h(r4, "source");
            super(null);
            this.cachedFile = r3;
            this.source = r4;
        }

        public static /* synthetic */ Success copy$default(Success r3, CachedFile r4, CacheSource r5, int r6, Object r7) {
            if ((r6 & 1) == 0) goto L6;
            r4 = r3.cachedFile;
        L6:
            if ((r6 & 2) == 0) goto L9;
            r5 = r3.source;
        L9:
            return r3.copy(r4, r5);
        }

        @NotNull
        public final CachedFile component1() {
            return this.cachedFile;
        }

        @NotNull
        public final CacheSource component2() {
            return this.source;
        }

        @NotNull
        public final Success copy(@NotNull CachedFile r3, @NotNull CacheSource r4) {
            Intrinsics.h(r3, "cachedFile");
            Intrinsics.h(r4, "source");
            return new Success(r3, r4);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof Success) == true) goto L8;
            return false;
        L8:
            Success r6 = (Success) r5;
            if (Intrinsics.c(this.cachedFile, r6.cachedFile) == true) goto L12;
            return false;
        L12:
            if (this.source == r6.source) goto L14;
            return false;
        L14:
            return true;
        }

        @NotNull
        public final CachedFile getCachedFile() {
            return this.cachedFile;
        }

        @NotNull
        public final CacheSource getSource() {
            return this.source;
        }

        public int hashCode() {
            return (this.cachedFile.hashCode() * 31) + this.source.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(cachedFile=" + this.cachedFile + ", source=" + this.source + ')';
        }
    }

    public /* synthetic */ CacheResult(DefaultConstructorMarker r3) {
        this();
    }

    private CacheResult() {
    }
}
