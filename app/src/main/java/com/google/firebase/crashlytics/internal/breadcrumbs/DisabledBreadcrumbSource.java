package com.google.firebase.crashlytics.internal.breadcrumbs;

import com.google.firebase.crashlytics.internal.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class DisabledBreadcrumbSource implements BreadcrumbSource {
    public DisabledBreadcrumbSource() {
    }

    @Override // com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource
    public void a(BreadcrumbHandler r3) {
        Logger.f().b("Could not register handler for breadcrumbs events.");
    }
}
