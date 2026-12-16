package com.google.api.client.googleapis.notifications;

import com.google.api.client.util.Beta;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public class UnparsedNotification extends AbstractNotification {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f35145i;

    @Override // com.google.api.client.googleapis.notifications.AbstractNotification
    public String toString() {
        return super.a().a(DataTypes.OBJ_CONTENT_TYPE, this.f35145i).toString();
    }
}
