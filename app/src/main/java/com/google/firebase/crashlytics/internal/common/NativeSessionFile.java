package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
interface NativeSessionFile {
    String a();

    CrashlyticsReport.FilesPayload.File b();

    InputStream getStream();
}
