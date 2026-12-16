package com.google.android.datatransport.cct.internal;

import com.google.auto.value.AutoValue;
import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
@Encodable
public abstract class BatchedLogRequest {
    public BatchedLogRequest() {
    }

    public static BatchedLogRequest a(List r3) {
        return new AutoValue_BatchedLogRequest(r3);
    }

    public static DataEncoder b() {
        return new JsonDataEncoderBuilder().i(AutoBatchedLogRequestEncoder.f32839a).j(true).h();
    }

    public abstract List c();
}
