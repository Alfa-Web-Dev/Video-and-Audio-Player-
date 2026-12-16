package com.google.api.client.googleapis.notifications;

import com.google.api.client.util.Beta;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public class TypedNotification<T> extends AbstractNotification {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Object f35144i;

    @Override // com.google.api.client.googleapis.notifications.AbstractNotification
    public String toString() {
        return super.a().a(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT, this.f35144i).toString();
    }
}
