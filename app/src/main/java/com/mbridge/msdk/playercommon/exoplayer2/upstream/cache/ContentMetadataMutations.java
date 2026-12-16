package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ContentMetadataMutations {
    private final Map<String, Object> editedValues;
    private final List<String> removedValues;

    public ContentMetadataMutations() {
        this.editedValues = new HashMap();
        this.removedValues = new ArrayList();
    }

    private ContentMetadataMutations checkAndSet(String r3, Object r4) {
        this.editedValues.put((String) Assertions.checkNotNull(r3), Assertions.checkNotNull(r4));
        this.removedValues.remove(r3);
        return this;
    }

    public Map<String, Object> getEditedValues() {
        HashMap r3 = new HashMap(this.editedValues);
        Iterator r4 = r3.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        Map.Entry r5 = (Map.Entry) r4.next();
        Object r6 = r5.getValue();
        if ((r6 instanceof byte[]) == false) goto L4;
        byte[] r7 = (byte[]) r6;
        r5.setValue(Arrays.copyOf(r7, r7.length));
        goto L4
    L9:
        return Collections.unmodifiableMap(r3);
    }

    public List<String> getRemovedValues() {
        return Collections.unmodifiableList(new ArrayList(this.removedValues));
    }

    public ContentMetadataMutations remove(String r3) {
        this.removedValues.add(r3);
        this.editedValues.remove(r3);
        return this;
    }

    public ContentMetadataMutations set(String r3, String r4) {
        return checkAndSet(r3, r4);
    }

    public ContentMetadataMutations set(String r3, long r4) {
        return checkAndSet(r3, Long.valueOf(r4));
    }

    public ContentMetadataMutations set(String r3, byte[] r4) {
        return checkAndSet(r3, Arrays.copyOf(r4, r4.length));
    }
}
