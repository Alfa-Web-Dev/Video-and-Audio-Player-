package com.google.firebase.dynamiclinks;

import android.net.Uri;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public interface ShortDynamicLink {

    @Retention(RetentionPolicy.SOURCE)
    public @interface Suffix {
    }

    public interface Warning {
    }

    Uri d();
}
