package com.rareprob.core_pulgin.core.utils;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.inmobi.unification.sdk.InitializationStatus;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0003\u000e\u000f\u0010B!\b\u0004\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\u0082\u0001\u0003\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/rareprob/core_pulgin/core/utils/Resource;", "T", "", "data", "", PglCryptUtils.KEY_MESSAGE, "<init>", "(Ljava/lang/Object;Ljava/lang/String;)V", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "Loading", InitializationStatus.SUCCESS, "Error", "Lcom/rareprob/core_pulgin/core/utils/Resource$Error;", "Lcom/rareprob/core_pulgin/core/utils/Resource$Loading;", "Lcom/rareprob/core_pulgin/core/utils/Resource$Success;", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class Resource<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f58932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f58933b;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002¨\u0006\u0003"}, d2 = {"Lcom/rareprob/core_pulgin/core/utils/Resource$Error;", "T", "Lcom/rareprob/core_pulgin/core/utils/Resource;", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Error<T> extends Resource<T> {
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/rareprob/core_pulgin/core/utils/Resource$Loading;", "T", "Lcom/rareprob/core_pulgin/core/utils/Resource;", "data", "<init>", "(Ljava/lang/Object;)V", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Loading<T> extends Resource<T> {
        /* JADX WARN: Multi-variable type inference failed */
        public Loading(Object r3) {
            super(r3, null, 2, 0 == true ? 1 : 0);
        }

        public /* synthetic */ Loading(Object r3, int r4, DefaultConstructorMarker r5) {
            if ((r4 & 1) == 0) goto L5;
            r3 = null;
        L5:
            this(r3);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/rareprob/core_pulgin/core/utils/Resource$Success;", "T", "Lcom/rareprob/core_pulgin/core/utils/Resource;", "data", "<init>", "(Ljava/lang/Object;)V", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Success<T> extends Resource<T> {
        /* JADX WARN: Multi-variable type inference failed */
        public Success(Object r3) {
            super(r3, null, 2, 0 == true ? 1 : 0);
        }
    }

    public /* synthetic */ Resource(Object r3, String r4, DefaultConstructorMarker r5) {
        this(r3, r4);
    }

    public final Object a() {
        return this.f58932a;
    }

    public final String b() {
        return this.f58933b;
    }

    private Resource(Object r3, String r4) {
        this.f58932a = r3;
        this.f58933b = r4;
    }

    public /* synthetic */ Resource(Object r3, String r4, int r5, DefaultConstructorMarker r6) {
        DefaultConstructorMarker r7 = null;
        if ((r5 & 1) == 0) goto L6;
        r3 = null;
    L6:
        if ((r5 & 2) == 0) goto L8;
        r4 = null;
    L8:
        this(r3, r4, r7);
    }
}
