package com.rocks.videostudio.data;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/rocks/videostudio/data/CatalogState;", "", "<init>", "()V", "Loading", "Ready", "Error", "Lcom/rocks/videostudio/data/CatalogState$Error;", "Lcom/rocks/videostudio/data/CatalogState$Loading;", "Lcom/rocks/videostudio/data/CatalogState$Ready;", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class CatalogState {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/rocks/videostudio/data/CatalogState$Error;", "Lcom/rocks/videostudio/data/CatalogState;", "", PglCryptUtils.KEY_MESSAGE, "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Error extends CatalogState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f77202a;

        public Error(String r3) {
            Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
            super(null);
            this.f77202a = r3;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/rocks/videostudio/data/CatalogState$Loading;", "Lcom/rocks/videostudio/data/CatalogState;", "<init>", "()V", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Loading extends CatalogState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Loading f77203a = null;

        static {
            f77203a = new Loading();
        }

        private Loading() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/rocks/videostudio/data/CatalogState$Ready;", "Lcom/rocks/videostudio/data/CatalogState;", "Lcom/rocks/videostudio/data/StudioCatalog;", "catalog", "", "fromCache", "<init>", "(Lcom/rocks/videostudio/data/StudioCatalog;Z)V", "a", "Lcom/rocks/videostudio/data/StudioCatalog;", "()Lcom/rocks/videostudio/data/StudioCatalog;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "getFromCache", "()Z", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Ready extends CatalogState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final StudioCatalog f77204a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f77205b;

        public Ready(StudioCatalog r3, boolean r4) {
            Intrinsics.h(r3, "catalog");
            super(null);
            this.f77204a = r3;
            this.f77205b = r4;
        }

        public final StudioCatalog a() {
            return this.f77204a;
        }
    }

    public /* synthetic */ CatalogState(DefaultConstructorMarker r3) {
        this();
    }

    private CatalogState() {
    }
}
