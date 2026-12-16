package com.google.firebase.functions;

import com.google.firebase.functions.dagger.assisted.AssistedFactory;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\u000eB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\"\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/google/firebase/functions/FunctionsMultiResourceComponent;", "", "Lcom/google/firebase/functions/FunctionsMultiResourceComponent$FirebaseFunctionsFactory;", "functionsFactory", "<init>", "(Lcom/google/firebase/functions/FunctionsMultiResourceComponent$FirebaseFunctionsFactory;)V", "a", "Lcom/google/firebase/functions/FunctionsMultiResourceComponent$FirebaseFunctionsFactory;", "", "", "Lcom/google/firebase/functions/FirebaseFunctions;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Map;", "instances", "FirebaseFunctionsFactory", "com.google.firebase-firebase-functions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FunctionsMultiResourceComponent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FirebaseFunctionsFactory f43921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f43922b;

    @AssistedFactory
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\ba\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/firebase/functions/FunctionsMultiResourceComponent$FirebaseFunctionsFactory;", "", "com.google.firebase-firebase-functions"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface FirebaseFunctionsFactory {
    }

    public FunctionsMultiResourceComponent(FirebaseFunctionsFactory r3) {
        Intrinsics.h(r3, "functionsFactory");
        this.f43921a = r3;
        this.f43922b = new HashMap();
    }
}
