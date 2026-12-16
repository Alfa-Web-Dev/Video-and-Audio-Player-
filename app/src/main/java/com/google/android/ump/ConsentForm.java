package com.google.android.ump;

import android.app.Activity;

/* JADX INFO: loaded from: classes4.dex */
public interface ConsentForm {

    public interface OnConsentFormDismissedListener {
        void a(FormError r3);
    }

    void show(Activity r3, OnConsentFormDismissedListener r4);
}
