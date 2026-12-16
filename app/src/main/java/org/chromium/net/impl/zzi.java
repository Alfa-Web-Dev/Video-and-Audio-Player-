package org.chromium.net.impl;

import android.net.http.HttpException;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresExtension;
import org.chromium.net.CronetException;

/* JADX INFO: loaded from: classes7.dex */
@RequiresExtension(extension = 31, version = 7)
@RequiresApi(31)
final class zzi extends CronetException {
    zzi(HttpException r3) {
        super(w1.a(r3), r3);
    }
}
