package com.google.android.gms.cast;

import androidx.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
@Retention(RetentionPolicy.CLASS)
public @interface HlsVideoSegmentFormat {

    @NonNull
    public static final String FMP4 = "fmp4";

    @NonNull
    public static final String MPEG2_TS = "mpeg2_ts";
}
