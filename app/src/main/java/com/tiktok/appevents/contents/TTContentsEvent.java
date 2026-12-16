package com.tiktok.appevents.contents;

import android.text.TextUtils;
import com.tiktok.appevents.base.TTBaseEvent;
import com.tiktok.util.JSON;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class TTContentsEvent extends TTBaseEvent {

    public static class Builder extends TTBaseEvent.Builder {
        Builder(String r3, String r4) {
            super(r3, r4);
        }

        private void safeAddProperty(String r3, Object r4) {
            JSON.putObject(this.properties, r3, r4);     // Catch: Throwable -> L4
            return;
        }

        @Override // com.tiktok.appevents.base.TTBaseEvent.Builder
        public /* bridge */ /* synthetic */ TTBaseEvent build() {
            return build();
        }

        public Builder setContentId(String r3) {
            if (TextUtils.isEmpty(r3) == true) goto L5;
            addProperty("content_id", r3);
        L5:
            return this;
        }

        public Builder setContentType(String r3) {
            if (TextUtils.isEmpty(r3) == true) goto L5;
            addProperty(TTContentsEventConstants.Params.EVENT_PROPERTY_CONTENT_TYPE, r3);
        L5:
            return this;
        }

        public Builder setContents(TTContentParams... r5) {
            if (r5 == null) goto L10;
            JSONArray r3 = JSON.buildArr();
            int r4 = r5.length;
            int r6 = 0;
        L4:
            if (r6 >= r4) goto L9;
            TTContentParams r7 = r5[r6];
            if (r7 == null) goto L8;
            JSON.putArr(r3, r7.toJSONObject());
        L8:
            r6 = r6 + 1;
            goto L4
        L9:
            addProperty(TTContentsEventConstants.Params.EVENT_PROPERTY_CONTENTS, r3);
        L10:
            return this;
        }

        public Builder setCurrency(TTContentsEventConstants.Currency r3) {
            if (r3 == null) goto L4;
            addProperty("currency", r3);
        L4:
            return this;
        }

        public Builder setDescription(String r3) {
            if (TextUtils.isEmpty(r3) == true) goto L5;
            addProperty("description", r3);
        L5:
            return this;
        }

        public Builder setValue(double r3) {
            safeAddProperty("value", Double.valueOf(r3));
            return this;
        }

        @Override // com.tiktok.appevents.base.TTBaseEvent.Builder
        public TTContentsEvent build() {
            return new TTContentsEvent(this.eventName, this.properties, this.eventId);
        }
    }

    TTContentsEvent(String r3, JSONObject r4, String r5) {
        super(r3, r4, r5);
    }
}
