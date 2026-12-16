package org.chromium.net;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
final class zzh {
    static void a(JSONObject r3, ConnectionMigrationOptions r4) {
        JSONObject r5 = d(r3, "QUIC");
        if (r4.getEnableDefaultNetworkMigration() == null) goto L6;
        r5.put("migrate_sessions_on_network_change_v2", r4.getEnableDefaultNetworkMigration());
    L6:
        if (r4.getAllowServerMigration() == null) goto L9;
        r5.put("allow_server_migration", r4.getAllowServerMigration());
    L9:
        if (r4.getMigrateIdleConnections() == null) goto L12;
        r5.put("migrate_idle_sessions", r4.getMigrateIdleConnections());
    L12:
        if (r4.getIdleMigrationPeriodSeconds() == null) goto L15;
        r5.put("idle_session_migration_period_seconds", r4.getIdleMigrationPeriodSeconds());
    L15:
        if (r4.getRetryPreHandshakeErrorsOnAlternateNetwork() == null) goto L18;
        r5.put("retry_on_alternate_network_before_handshake", r4.getRetryPreHandshakeErrorsOnAlternateNetwork());
    L18:
        if (r4.getMaxTimeOnNonDefaultNetworkSeconds() == null) goto L21;
        r5.put("max_time_on_non_default_network_seconds", r4.getMaxTimeOnNonDefaultNetworkSeconds());
    L21:
        if (r4.getMaxPathDegradingEagerMigrationsCount() == null) goto L24;
        r5.put("max_migrations_to_non_default_network_on_path_degrading", r4.getMaxPathDegradingEagerMigrationsCount());
    L24:
        if (r4.getMaxWriteErrorEagerMigrationsCount() == null) goto L27;
        r5.put("max_migrations_to_non_default_network_on_write_error", r4.getMaxWriteErrorEagerMigrationsCount());
    L27:
        if (r4.getEnablePathDegradationMigration() == null) goto L43;
        boolean r6 = r4.getEnablePathDegradationMigration().booleanValue();
        r5.put("allow_port_migration", r6);
        if (r4.getAllowNonDefaultNetworkUsage() == null) goto L44;
        boolean r7 = r4.getAllowNonDefaultNetworkUsage().booleanValue();
        if (r6 == true) goto L37;
        if (r7 == false) goto L37;
        throw new IllegalArgumentException("Unable to turn on non-default network usage without path degradation migration!");
    L37:
        if (r6 == false) goto L41;
        if (r7 == false) goto L41;
        r5.put("migrate_sessions_early_v2", true);
        r5.put("migrate_sessions_on_network_change_v2", true);
        return;
    L41:
        r5.put("migrate_sessions_early_v2", false);
        return;
    L44:
        return;
    }

    static void b(JSONObject r4, DnsOptions r5) {
        JSONObject r3 = d(r4, "AsyncDNS");
        if (r5.getUseBuiltInDnsResolver() == null) goto L5;
        r3.put("enable", r5.getUseBuiltInDnsResolver());
    L5:
        JSONObject r6 = d(r4, "StaleDNS");
        if (r5.getEnableStaleDns() == null) goto L9;
        r6.put("enable", r5.getEnableStaleDns());
    L9:
        if (r5.getPersistHostCache() == null) goto L12;
        r6.put("persist_to_disk", r5.getPersistHostCache());
    L12:
        if (r5.getPersistHostCachePeriodMillis() == null) goto L15;
        r6.put("persist_delay_ms", r5.getPersistHostCachePeriodMillis());
    L15:
        if (r5.getStaleDnsOptions() == null) goto L28;
        DnsOptions.StaleDnsOptions r7 = r5.getStaleDnsOptions();
        if (r7.getAllowCrossNetworkUsage() == null) goto L20;
        r6.put("allow_other_network", r7.getAllowCrossNetworkUsage());
    L20:
        if (r7.getFreshLookupTimeoutMillis() == null) goto L23;
        r6.put("delay_ms", r7.getFreshLookupTimeoutMillis());
    L23:
        if (r7.getUseStaleOnNameNotResolved() == null) goto L26;
        r6.put("use_stale_on_name_not_resolved", r7.getUseStaleOnNameNotResolved());
    L26:
        if (r7.getMaxExpiredDelayMillis() == null) goto L28;
        r6.put("max_expired_time_ms", r7.getMaxExpiredDelayMillis());
    L28:
        JSONObject r8 = d(r4, "QUIC");
        if (r5.getPreestablishConnectionsToStaleDnsResults() == null) goto L32;
        r8.put("race_stale_dns_on_connection", r5.getPreestablishConnectionsToStaleDnsResults());
        return;
    }

    static void c(JSONObject r3, QuicOptions r4) {
        JSONObject r5 = d(r3, "QUIC");
        if (r4.getQuicHostAllowlist().isEmpty() == true) goto L6;
        r5.put("host_whitelist", ExperimentalOptionsTranslator$$ExternalSyntheticBackport0.m(",", r4.getQuicHostAllowlist()));
    L6:
        if (r4.getEnabledQuicVersions().isEmpty() == true) goto L9;
        r5.put("quic_version", ExperimentalOptionsTranslator$$ExternalSyntheticBackport0.m(",", r4.getEnabledQuicVersions()));
    L9:
        if (r4.getConnectionOptions().isEmpty() == true) goto L12;
        r5.put("connection_options", ExperimentalOptionsTranslator$$ExternalSyntheticBackport0.m(",", r4.getConnectionOptions()));
    L12:
        if (r4.getClientConnectionOptions().isEmpty() == true) goto L15;
        r5.put("client_connection_options", ExperimentalOptionsTranslator$$ExternalSyntheticBackport0.m(",", r4.getClientConnectionOptions()));
    L15:
        if (r4.getExtraQuicheFlags().isEmpty() == true) goto L18;
        r5.put("set_quic_flags", ExperimentalOptionsTranslator$$ExternalSyntheticBackport0.m(",", r4.getExtraQuicheFlags()));
    L18:
        if (r4.getInMemoryServerConfigsCacheSize() == null) goto L21;
        r5.put("max_server_configs_stored_in_properties", r4.getInMemoryServerConfigsCacheSize());
    L21:
        if (r4.getHandshakeUserAgent() == null) goto L24;
        r5.put("user_agent_id", r4.getHandshakeUserAgent());
    L24:
        if (r4.getRetryWithoutAltSvcOnQuicErrors() == null) goto L27;
        r5.put("retry_without_alt_svc_on_quic_errors", r4.getRetryWithoutAltSvcOnQuicErrors());
    L27:
        if (r4.getEnableTlsZeroRtt() == null) goto L30;
        r5.put("disable_tls_zero_rtt", !r4.getEnableTlsZeroRtt().booleanValue());
    L30:
        if (r4.getPreCryptoHandshakeIdleTimeoutSeconds() == null) goto L33;
        r5.put("max_idle_time_before_crypto_handshake_seconds", r4.getPreCryptoHandshakeIdleTimeoutSeconds());
    L33:
        if (r4.getCryptoHandshakeTimeoutSeconds() == null) goto L36;
        r5.put("max_time_before_crypto_handshake_seconds", r4.getCryptoHandshakeTimeoutSeconds());
    L36:
        if (r4.getIdleConnectionTimeoutSeconds() == null) goto L39;
        r5.put("idle_connection_timeout_seconds", r4.getIdleConnectionTimeoutSeconds());
    L39:
        if (r4.getRetransmittableOnWireTimeoutMillis() == null) goto L42;
        r5.put("retransmittable_on_wire_timeout_milliseconds", r4.getRetransmittableOnWireTimeoutMillis());
    L42:
        if (r4.getCloseSessionsOnIpChange() == null) goto L45;
        r5.put("close_sessions_on_ip_change", r4.getCloseSessionsOnIpChange());
    L45:
        if (r4.getGoawaySessionsOnIpChange() == null) goto L48;
        r5.put("goaway_sessions_on_ip_change", r4.getGoawaySessionsOnIpChange());
    L48:
        if (r4.getInitialBrokenServicePeriodSeconds() == null) goto L51;
        r5.put("initial_delay_for_broken_alternative_service_seconds", r4.getInitialBrokenServicePeriodSeconds());
    L51:
        if (r4.getIncreaseBrokenServicePeriodExponentially() == null) goto L54;
        r5.put("exponential_backoff_on_initial_delay", r4.getIncreaseBrokenServicePeriodExponentially());
    L54:
        if (r4.getDelayJobsWithAvailableSpdySession() == null) goto L57;
        r5.put("delay_main_job_with_available_spdy_session", r4.getDelayJobsWithAvailableSpdySession());
        return;
    }

    private static JSONObject d(JSONObject r3, String r4) {
        JSONObject r5 = r3.optJSONObject(r4);
        if (r5 != null) goto L10;
        JSONObject r6 = new JSONObject();
        r3.put(r4, r6);     // Catch: JSONException -> L7
        return r6;
    L7:
        e = move-exception;
        throw new IllegalArgumentException("Failed adding a default object for key [" + r4 + ']', e);
    L10:
        return r5;
    }
}
