package androidx.media3.exoplayer.dash.manifest;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.metadata.emsg.EventMessage;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class EventStream {
    public final EventMessage[] events;
    public final long[] presentationTimesUs;
    public final String schemeIdUri;
    public final long timescale;
    public final String value;

    public EventStream(String r3, String r4, long r5, long[] r6, EventMessage[] r7) {
        this.schemeIdUri = r3;
        this.value = r4;
        this.timescale = r5;
        this.presentationTimesUs = r6;
        this.events = r7;
    }

    public String id() {
        return this.schemeIdUri + "/" + this.value;
    }
}
