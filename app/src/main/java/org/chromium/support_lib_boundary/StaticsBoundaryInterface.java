package org.chromium.support_lib_boundary;

import android.content.Context;
import android.net.Uri;
import android.webkit.ValueCallback;
import java.util.List;
import java.util.Set;
import org.jspecify.annotations.NullMarked;

/* JADX INFO: loaded from: classes7.dex */
@NullMarked
public interface StaticsBoundaryInterface {
    Uri getSafeBrowsingPrivacyPolicyUrl();

    String getVariationsHeader();

    void initSafeBrowsing(Context r3, ValueCallback<Boolean> r4);

    boolean isMultiProcessEnabled();

    void setDefaultTrafficStatsTag(int r3);

    void setDefaultTrafficStatsUid(int r3);

    void setSafeBrowsingAllowlist(Set<String> r3, ValueCallback<Boolean> r4);

    void setSafeBrowsingWhitelist(List<String> r3, ValueCallback<Boolean> r4);
}
