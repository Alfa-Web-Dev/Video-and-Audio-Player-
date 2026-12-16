package com.bykv.vk.openvk.preload.geckox.net;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface INetWork {
    Response doGet(String r3) throws Exception;

    Response doPost(String r3, String r4) throws Exception;

    Response doPost(String r3, List<Pair<String, String>> r4) throws Exception;

    void downloadFile(String r3, long r4, BufferOutputStream r5) throws Exception;

    void syncDoGet(String r3);
}
