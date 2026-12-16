package com.tiktok.appevents.contents;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class TTViewContentEvent extends TTContentsEvent {
    TTViewContentEvent(String r3, JSONObject r4, String r5) {
        super(r3, r4, r5);
    }

    public static TTContentsEvent.Builder newBuilder() {
        return new TTContentsEvent.Builder(TTContentsEventConstants.ContentsEventName.EVENT_NAME_VIEW_CONTENT, "");
    }

    public static TTContentsEvent.Builder newBuilder(String r3) {
        return new TTContentsEvent.Builder(TTContentsEventConstants.ContentsEventName.EVENT_NAME_VIEW_CONTENT, r3);
    }
}
