package org.chromium.net.internal;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import org.jaudiotagger.tag.id3.ID3v23Frames;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes7.dex */
public final class zzaq {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f98572b = "zzaq";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set f98573c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f98574a;

    static {
        int r3 = 0;
        String[] r4 = {"CHLO", "SHLO", "SCFG", "REJ", "CETV", "PRST", "SCUP", "ALPN", "P256", "C255", "AESG", "CC20", "QBIC", "AFCW", "IFW5", "IFW6", "IFW7", "IFW8", "IFW9", "IFWA", "TBBR", "1RTT", "2RTT", "LRTT", "BBS1", "BBS2", "BBS3", "BBS4", "BBS5", "BBRR", "BBR1", "BBR2", "BBR3", "BBR4", "BBR5", "BBR9", "BBRA", "BBRB", "BBRS", "BBQ1", "BBQ2", "BBQ3", "BBQ5", "BBQ6", "BBQ7", "BBQ8", "BBQ9", "BBQ0", "RENO", "TPCC", "BYTE", "IW03", "IW10", "IW20", "IW50", "B2ON", "B2NA", "B2NE", "B2RP", "B2LO", "B2HR", "B2SL", "B2H2", "B2RC", "BSAO", "B2DL", "B201", "B202", "B203", "B204", "B205", "B206", "B207", "NTLP", "1TLP", "1RTO", "NRTO", ID3v23Frames.FRAME_ID_V3_TIME, "ATIM", "MIN1", "MIN4", "MAD0", "MAD2", "MAD3", "1ACK", "AKD3", "AKDU", "AFFE", "AFF1", "AFF2", "SSLR", "NPRR", "2RTO", "3RTO", "4RTO", "5RTO", "6RTO", "CBHD", "NBHD", "CONH", "LFAK", "STMP", "EACK", "ILD0", "ILD1", "ILD2", "ILD3", "ILD4", "RUNT", "NSTP", "NRTT", "1PTO", "2PTO", "6PTO", "7PTO", "8PTO", "PTOS", "PTOA", "PEB1", "PEB2", "PVS1", "PAG1", "PAG2", "PSDA", "PLE1", "PLE2", "APTO", "ELDT", "RVCM", "TCID", "MPTH", "NCMR", "DFER", "NPCO", "BWRE", "BWMX", "BWID", "BWI1", "BWRS", "BWS2", "BWS3", "BWS4", "BWS5", "BWS6", "BWP0", "BWP1", "BWP2", "BWP3", "BWP4", "BWG4", "BWG7", "BWG8", "BWS7", "BWM3", "BWM4", "ICW1", "DTOS", "FIDT", "3AFF", "10AF", "MTUH", "MTUL", "NSLC", "NCHP", "NBPE", "X509", "X59R", "CHID", "VER ", "NONC", "NONP", "KEXS", "AEAD", "COPT", "CLOP", "ICSL", "MIBS", "MIUS", "ADE ", "IRTT", "TRTT", "SNI ", "PUBS", "SCID", "ORBT", "PDMD", "PROF", "CCRT", "EXPY", "STTL", "SFCW", "CFCW", "UAID", "XLCT", "QLVE", "PDP1", "PDP2", "PDP3", "PDP5", "QNZ2", "MAD", "IGNP", "SRWP", "ROWF", "ROWR", "GSR0", "GSR1", "GSR2", "GSR3", "NRES", "INVC", "GWCH", "YTCH", "ACH0", "RREJ", "CADR", "ASAD", "SRST", "CIDK", "CIDS", "RNON", "RSEQ", "PAD ", "EPID", "SNO0", "STK0", "CRT255", "CSCT"};
        HashSet r5 = new HashSet(228);
    L3:
        if (r3 >= 228) goto L9;
        String r6 = r4[r3];
        Objects.requireNonNull(r6);
        if (r5.add(r6) == false) goto L8;
        r3 = r3 + 1;
        goto L3
    L8:
        throw new IllegalArgumentException("duplicate element: ".concat(r6));
    L9:
        f98573c = Collections.unmodifiableSet(r5);
    }

    public zzaq(String r3) {
        this.f98574a = new JSONObject();
        if (b(r3) == true) goto L15;
        this.f98574a = (JSONObject) new JSONTokener(r3).nextValue();     // Catch: Throwable -> L6 JSONException -> L8
        return;
    L6:
        e = move-exception;
        String r4 = f98572b;
        if (Log.isLoggable(r4, 2) == false) goto L16;
        org.chromium.base.zzn.b(r4, "Experimental options could not be parsed, using default values. Error: %s", new Object[]{e.getMessage()});
        return;
    L16:
        return;
    }

    private final Object a(String r7, String r8, Object r9, Class r10) {
        if (this.f98574a.length() != 0) goto L24;
        return r9;
    L24:
        JSONObject r11 = this.f98574a.getJSONObject(r7);     // Catch: JSONException -> L7
    L12:
        if (r11 != null) goto L14;
        return r9;
    L14:
        if (r11.length() == 0) goto L30;
        return r10.cast(r11.get(r8));
    L17:
        e = move-exception;
        String r12 = f98572b;
        if (Log.isLoggable(r12, 2) == false) goto L31;
        org.chromium.base.zzn.b(r12, "Failed to get %s options: %s", new Object[]{r8, e.getMessage()});
        return r9;
    L31:
        return r9;
    L30:
        return r9;
    L7:
        e = move-exception;
        String r3 = f98572b;
        if (Log.isLoggable(r3, 2) == false) goto L11;
        org.chromium.base.zzn.b(r3, "Failed to get %s options: %s", new Object[]{r7, e.getMessage()});
    L11:
        r11 = null;
        goto L12
    }

    private static final boolean b(String r3) {
        if (r3 != null) goto L4;
        return true;
    L4:
        if (r3.isEmpty() == true) goto L10;
        return false;
    L10:
        return true;
    }

    public final int A() {
        return zzas.a((Boolean) a("StaleDNS", "use_stale_on_name_not_resolved", null, Boolean.class));
    }

    public final int B() {
        return zzas.a((Boolean) a("QUIC", "store_server_configs_in_properties", null, Boolean.class));
    }

    public final int c() {
        return ((Integer) a("QUIC", "idle_connection_timeout_seconds", -1, Integer.class)).intValue();
    }

    public final int d() {
        return ((Integer) a("QUIC", "max_idle_time_before_crypto_handshake_seconds", -1, Integer.class)).intValue();
    }

    public final int e() {
        return ((Integer) a("QUIC", "max_server_configs_stored_in_properties", -1, Integer.class)).intValue();
    }

    public final int f() {
        return ((Integer) a("QUIC", "max_time_before_crypto_handshake_seconds", -1, Integer.class)).intValue();
    }

    public final int g() {
        return ((Integer) a("StaleDNS", "delay_ms", -1, Integer.class)).intValue();
    }

    public final int h() {
        return ((Integer) a("StaleDNS", "max_expired_time_ms", -1, Integer.class)).intValue();
    }

    public final int i() {
        return ((Integer) a("StaleDNS", "max_stale_uses", -1, Integer.class)).intValue();
    }

    public final int j() {
        return ((Integer) a("StaleDNS", "persist_delay_ms", -1, Integer.class)).intValue();
    }

    public final String k() {
        String r3 = (String) a("QUIC", "connection_options", null, String.class);
        if (b(r3) == true) goto L21;
        ArrayList r4 = new ArrayList();
        String[] r5 = r3.split(",", -1);
        int r6 = r5.length;
        int r7 = 0;
    L5:
        if (r7 >= r6) goto L10;
        String r8 = r5[r7];
        if (f98573c.contains(r8.toUpperCase(Locale.ROOT).trim()) == false) goto L9;
        r4.add(r8);
    L9:
        r7 = r7 + 1;
        goto L5
    L10:
        StringBuilder r9 = new StringBuilder();
        Iterator r10 = r4.iterator();
        if (r10.hasNext() == false) goto L16;
    L12:
        r9.append((CharSequence) r10.next());
        if (r10.hasNext() == false) goto L16;
        r9.append(",");
    L16:
        return r9.toString();
    L21:
        return r3;
    }

    public final String l() {
        return (String) a("QUIC", "host_whitelist", null, String.class);
    }

    public final String m() {
        return (String) a("QUIC", "user_agent_id", null, String.class);
    }

    public final int n() {
        return zzas.a((Boolean) a("QUIC", "allow_port_migration", null, Boolean.class));
    }

    public final int o() {
        return zzas.a((Boolean) a("AsyncDNS", "enable", null, Boolean.class));
    }

    public final int p() {
        return zzas.a((Boolean) a("QUIC", "close_sessions_on_ip_change", null, Boolean.class));
    }

    public final int q() {
        return zzas.a((Boolean) a("QUIC", "disable_bidirectional_streams", null, Boolean.class));
    }

    public final int r() {
        Object r3 = null;
        if (this.f98574a.length() == 0) goto L14;
        r3 = Boolean.class.cast(this.f98574a.get("disable_ipv6_on_wifi"));     // Catch: Throwable -> L7 JSONException -> L9
    L7:
        e = move-exception;
        String r4 = f98572b;
        if (Log.isLoggable(r4, 2) == false) goto L14;
        org.chromium.base.zzn.b(r4, "Failed to get %s options: %s", new Object[]{"disable_ipv6_on_wifi", e.getMessage()});
    L14:
        return zzas.a((Boolean) r3);
    }

    public final int s() {
        return zzas.a((Boolean) a("QUIC", "enable_socket_recv_optimization", null, Boolean.class));
    }

    public final int t() {
        return zzas.a((Boolean) a("QUIC", "goaway_sessions_on_ip_change", null, Boolean.class));
    }

    public final int u() {
        return zzas.a((Boolean) a("QUIC", "migrate_sessions_early_v2", null, Boolean.class));
    }

    public final int v() {
        return zzas.a((Boolean) a("QUIC", "migrate_sessions_on_network_change_v2", null, Boolean.class));
    }

    public final int w() {
        return zzas.a((Boolean) a("QUIC", "race_stale_dns_on_connection", null, Boolean.class));
    }

    public final int x() {
        return zzas.a((Boolean) a("StaleDNS", "allow_other_network", null, Boolean.class));
    }

    public final int y() {
        return zzas.a((Boolean) a("StaleDNS", "enable", null, Boolean.class));
    }

    public final int z() {
        return zzas.a((Boolean) a("StaleDNS", "persist_to_disk", null, Boolean.class));
    }
}
