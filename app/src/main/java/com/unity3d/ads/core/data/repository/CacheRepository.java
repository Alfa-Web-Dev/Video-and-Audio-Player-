package com.unity3d.ads.core.data.repository;

import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.model.CachedFile;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0082\u0001\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2J\b\u0002\u0010\u000b\u001aD\b\u0001\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\fH¦@¢\u0006\u0002\u0010\u0014J(\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u0018H¦@¢\u0006\u0002\u0010\u0019J\u001e\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH&J\u0016\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u0005H¦@¢\u0006\u0002\u0010!J\u0016\u0010\"\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0005H¦@¢\u0006\u0002\u0010!J\u000e\u0010#\u001a\u00020\u0013H¦@¢\u0006\u0002\u0010$J\u000e\u0010%\u001a\u00020\rH¦@¢\u0006\u0002\u0010$¨\u0006&"}, d2 = {"Lcom/unity3d/ads/core/data/repository/CacheRepository;", "", "getFile", "Lcom/unity3d/ads/core/data/model/CacheResult;", "url", "", "headers", "Lorg/json/JSONArray;", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "", "intervalMs", "onProgress", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "bytesDownloaded", "totalBytes", "Lkotlin/coroutines/Continuation;", "", "(Ljava/lang/String;Lorg/json/JSONArray;IILkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWebviewFile", "type", "forceRemote", "", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWebviewFileFromDisk", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeFile", "cachedFile", "Lcom/unity3d/ads/core/data/model/CachedFile;", "doesFileExist", "fileName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrieveFile", "clearCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCacheSize", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CacheRepository {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object getFile$default(CacheRepository r3, String r4, JSONArray r5, int r6, int r7, Function3 r8, Continuation r9, int r10, Object r11) {
            if (r11 != null) goto L18;
            if ((r10 & 2) == 0) goto L7;
            r5 = null;
        L7:
            if ((r10 & 4) == 0) goto L10;
            r6 = 0;
        L10:
            if ((r10 & 8) == 0) goto L13;
            r7 = Integer.MAX_VALUE;
        L13:
            if ((r10 & 16) == 0) goto L16;
            r8 = null;
        L16:
            return r3.getFile(r4, r5, r6, r7, r8, r9);
        L18:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFile");
        }

        public static /* synthetic */ Object getWebviewFile$default(CacheRepository r3, String r4, String r5, boolean r6, Continuation r7, int r8, Object r9) {
            if (r9 != null) goto L9;
            if ((r8 & 4) == 0) goto L7;
            r6 = false;
        L7:
            return r3.getWebviewFile(r4, r5, r6, r7);
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWebviewFile");
        }
    }

    @Nullable
    Object clearCache(@NotNull Continuation<? super Unit> r3);

    @Nullable
    Object doesFileExist(@NotNull String r3, @NotNull Continuation<? super Boolean> r4);

    @Nullable
    Object getCacheSize(@NotNull Continuation<? super Long> r3);

    @Nullable
    Object getFile(@NotNull String r3, @Nullable JSONArray r4, int r5, int r6, @Nullable Function3<? super Long, ? super Long, ? super Continuation<? super Unit>, ? extends Object> r7, @NotNull Continuation<? super CacheResult> r8);

    @Nullable
    Object getWebviewFile(@NotNull String r3, @NotNull String r4, boolean r5, @NotNull Continuation<? super CacheResult> r6);

    @Nullable
    Object getWebviewFileFromDisk(@NotNull String r3, @NotNull String r4, @NotNull Continuation<? super CacheResult> r5);

    boolean removeFile(@NotNull CachedFile r3);

    @Nullable
    Object retrieveFile(@NotNull String r3, @NotNull Continuation<? super CacheResult> r4);
}
