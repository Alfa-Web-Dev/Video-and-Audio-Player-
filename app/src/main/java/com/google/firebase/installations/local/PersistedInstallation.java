package com.google.firebase.installations.local;

import android.util.Log;
import com.google.firebase.FirebaseApp;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class PersistedInstallation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private File f44126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FirebaseApp f44127b;

    public static final enum RegistrationStatus extends Enum<RegistrationStatus> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final RegistrationStatus f44128a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final RegistrationStatus f44129b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final RegistrationStatus f44130c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final RegistrationStatus f44131d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final RegistrationStatus f44132e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ RegistrationStatus[] f44133f = null;

        static {
            f44128a = new RegistrationStatus("ATTEMPT_MIGRATION", 0);
            f44129b = new RegistrationStatus("NOT_GENERATED", 1);
            f44130c = new RegistrationStatus("UNREGISTERED", 2);
            f44131d = new RegistrationStatus("REGISTERED", 3);
            f44132e = new RegistrationStatus("REGISTER_ERROR", 4);
            f44133f = d();
        }

        private RegistrationStatus(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ RegistrationStatus[] d() {
            return new RegistrationStatus[]{f44128a, f44129b, f44130c, f44131d, f44132e};
        }

        public static RegistrationStatus valueOf(String r3) {
            return (RegistrationStatus) Enum.valueOf(RegistrationStatus.class, r3);
        }

        public static RegistrationStatus[] values() {
            return (RegistrationStatus[]) f44133f.clone();
        }
    }

    public PersistedInstallation(FirebaseApp r3) {
        this.f44127b = r3;
    }

    private File a() {
        if (this.f44126a != null) goto L26;
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L6:
        if (this.f44126a != null) goto L21;
        String r3 = "PersistedInstallation." + this.f44127b.o() + ".json";     // Catch: Throwable -> L12
        File r4 = new File(this.f44127b.k().getNoBackupFilesDir(), r3);     // Catch: Throwable -> L12
        this.f44126a = r4;     // Catch: Throwable -> L12
        if (r4.exists() == false) goto L14;
        File r5 = this.f44126a;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r5;
    L14:
        File r6 = new File(this.f44127b.k().getFilesDir(), r3);     // Catch: Throwable -> L12
        if (r6.exists() == false) goto L21;
        if (r6.renameTo(this.f44126a) == true) goto L21;
        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r6;
    L21:
        monitor-exit(this);     // Catch: Throwable -> L12
    L26:
        return this.f44126a;
    }

    private JSONObject c() {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        byte[] r4 = new byte[16384];
        FileInputStream r5 = new FileInputStream(a());     // Catch: Throwable -> L19
    L23:
        int r6 = r5.read(r4, 0, 16384);     // Catch: Throwable -> L10
        if (r6 < 0) goto L7;
        r3.write(r4, 0, r6);     // Catch: Throwable -> L10
        goto L23
    L7:
        JSONObject r7 = new JSONObject(r3.toString());     // Catch: Throwable -> L10
        r5.close();     // Catch: Throwable -> L19 Throwable -> L19
        return r7;
    L10:
        th = move-exception;
        r5.close();     // Catch: Throwable -> L16
    L18:
        throw th;     // Catch: Throwable -> L19 Throwable -> L19
    L16:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L19 Throwable -> L19
        goto L18
    L20:
        return new JSONObject();
    }

    public PersistedInstallationEntry b(PersistedInstallationEntry r5) {
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L8
        r3.put("Fid", r5.d());     // Catch: Throwable -> L8
        r3.put("Status", r5.g().ordinal());     // Catch: Throwable -> L8
        r3.put("AuthToken", r5.b());     // Catch: Throwable -> L8
        r3.put("RefreshToken", r5.f());     // Catch: Throwable -> L8
        r3.put("TokenCreationEpochInSecs", r5.h());     // Catch: Throwable -> L8
        r3.put("ExpiresInSecs", r5.c());     // Catch: Throwable -> L8
        r3.put("FisError", r5.e());     // Catch: Throwable -> L8
        File r4 = File.createTempFile("PersistedInstallation", "tmp", this.f44127b.k().getFilesDir());     // Catch: Throwable -> L8
        FileOutputStream r6 = new FileOutputStream(r4);     // Catch: Throwable -> L8
        r6.write(r3.toString().getBytes("UTF-8"));     // Catch: Throwable -> L8
        r6.close();     // Catch: Throwable -> L8
        if (r4.renameTo(a()) == true) goto L7;
        throw new IOException("unable to rename the tmpfile to PersistedInstallation");     // Catch: Throwable -> L8
    L7:
        return r5;
    }

    public PersistedInstallationEntry d() {
        JSONObject r3 = c();
        String r4 = r3.optString("Fid", null);
        int r5 = r3.optInt("Status", RegistrationStatus.f44128a.ordinal());
        String r6 = r3.optString("AuthToken", null);
        String r7 = r3.optString("RefreshToken", null);
        long r9 = r3.optLong("TokenCreationEpochInSecs", 0);
        long r8 = r3.optLong("ExpiresInSecs", 0);
        String r10 = r3.optString("FisError", null);
        return PersistedInstallationEntry.a().d(r4).g(RegistrationStatus.values()[r5]).b(r6).f(r7).h(r9).c(r8).e(r10).a();
    }
}
