package com.squareup.picasso;

import androidx.annotation.NonNull;
import java.io.IOException;
import okhttp3.Response;

/* JADX INFO: loaded from: classes6.dex */
public interface Downloader {
    @NonNull
    Response load(@NonNull okhttp3.Request r3) throws IOException;

    void shutdown();
}
