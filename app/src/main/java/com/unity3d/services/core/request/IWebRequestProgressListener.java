package com.unity3d.services.core.request;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface IWebRequestProgressListener {
    void onRequestProgress(String r3, long r4, long r5);

    void onRequestStart(String r3, long r4, int r5, Map<String, List<String>> r6);
}
