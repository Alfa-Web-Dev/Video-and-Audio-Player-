package com.google.android.gms.common.server.response;

import androidx.annotation.Nullable;
import java.io.BufferedReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zac implements zai {
    zac() {
    }

    @Override // com.google.android.gms.common.server.response.zai
    @Nullable
    public final /* synthetic */ Object zaa(FastParser r3, BufferedReader r4) throws FastParser.ParseException, IOException {
        return Float.valueOf(r3.zaf(r4));
    }
}
