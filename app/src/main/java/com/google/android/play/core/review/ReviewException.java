package com.google.android.play.core.review;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class ReviewException extends ApiException {
    public ReviewException(int r5) {
        super(new Status(r5, String.format(Locale.getDefault(), "Review Error(%d): %s", new Object[]{Integer.valueOf(r5), com.google.android.play.core.review.model.zza.a(r5)})));
    }
}
