package com.google.firebase.crashlytics.internal.model.serialization;

import android.util.JsonReader;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i implements CrashlyticsReportJsonTransform.ObjectParser {
    public /* synthetic */ i() {
    }

    @Override // com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform.ObjectParser
    public final Object a(JsonReader r3) {
        return CrashlyticsReportJsonTransform.c(r3);
    }
}
