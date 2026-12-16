package com.github.kittinunf.fuel.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/github/kittinunf/fuel/core/RequestFactory;", "", "Convenience", "PathStringConvertible", "RequestConvertible", "fuel"}, k = 1, mv = {1, 4, 0})
public interface RequestFactory {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/github/kittinunf/fuel/core/RequestFactory$Convenience;", "Lcom/github/kittinunf/fuel/core/RequestFactory;", "fuel"}, k = 1, mv = {1, 4, 0})
    public interface Convenience extends RequestFactory {

        @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
        public static final class DefaultImpls {
        }
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static final class DefaultImpls {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/github/kittinunf/fuel/core/RequestFactory$PathStringConvertible;", "", "fuel"}, k = 1, mv = {1, 4, 0})
    public interface PathStringConvertible {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/github/kittinunf/fuel/core/RequestFactory$RequestConvertible;", "", "Lcom/github/kittinunf/fuel/core/Request;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/github/kittinunf/fuel/core/Request;", "request", "fuel"}, k = 1, mv = {1, 4, 0})
    public interface RequestConvertible {
        Request b();
    }
}
