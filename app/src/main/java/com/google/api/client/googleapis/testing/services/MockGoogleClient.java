package com.google.api.client.googleapis.testing.services;

import com.google.api.client.googleapis.services.AbstractGoogleClient;
import com.google.api.client.util.Beta;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public class MockGoogleClient extends AbstractGoogleClient {

    @Beta
    public static class Builder extends AbstractGoogleClient.Builder {
        public Builder a(String r3) {
            return (Builder) super.setRootUrl(r3);
        }

        public Builder b(String r3) {
            return (Builder) super.setServicePath(r3);
        }

        public Builder c(boolean r3) {
            return (Builder) super.setSuppressPatternChecks(r3);
        }

        public Builder d(boolean r3) {
            return (Builder) super.setSuppressRequiredParameterChecks(r3);
        }

        @Override // com.google.api.client.googleapis.services.AbstractGoogleClient.Builder
        public /* bridge */ /* synthetic */ AbstractGoogleClient.Builder setRootUrl(String r3) {
            return a(r3);
        }

        @Override // com.google.api.client.googleapis.services.AbstractGoogleClient.Builder
        public /* bridge */ /* synthetic */ AbstractGoogleClient.Builder setServicePath(String r3) {
            return b(r3);
        }

        @Override // com.google.api.client.googleapis.services.AbstractGoogleClient.Builder
        public /* bridge */ /* synthetic */ AbstractGoogleClient.Builder setSuppressPatternChecks(boolean r3) {
            return c(r3);
        }

        @Override // com.google.api.client.googleapis.services.AbstractGoogleClient.Builder
        public /* bridge */ /* synthetic */ AbstractGoogleClient.Builder setSuppressRequiredParameterChecks(boolean r3) {
            return d(r3);
        }
    }
}
