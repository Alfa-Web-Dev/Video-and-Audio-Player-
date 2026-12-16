package androidx.test.services.storage.file;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.os.UserManager;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.test.services.storage.TestStorageConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class HostedFile {
    private static final String TAG = "HostedFile";
    private static final AtomicBoolean loggedOutputDir = null;

    public static final enum FileHost extends Enum<FileHost> {
        private static final /* synthetic */ FileHost[] $VALUES = null;
        public static final FileHost EXPORT_PROPERTIES = null;
        public static final FileHost INTERNAL_USE_ONLY = null;
        public static final FileHost OUTPUT = null;
        public static final FileHost TEST_FILE = null;
        private final String authority;
        private final boolean writeable;

        static {
            FileHost r3 = new FileHost("TEST_FILE", 0, TestStorageConstants.TEST_RUNFILES_PROVIDER_AUTHORITY, false);
            TEST_FILE = r3;
            FileHost r4 = new FileHost("EXPORT_PROPERTIES", 1, TestStorageConstants.OUTPUT_PROPERTIES_PROVIDER_AUTHORITY, true);
            EXPORT_PROPERTIES = r4;
            FileHost r5 = new FileHost("OUTPUT", 2, TestStorageConstants.TEST_OUTPUT_PROVIDER_AUTHORITY, true);
            OUTPUT = r5;
            FileHost r6 = new FileHost("INTERNAL_USE_ONLY", 3, TestStorageConstants.INTERNAL_USE_PROVIDER_AUTHORITY, true);
            INTERNAL_USE_ONLY = r6;
            $VALUES = new FileHost[]{r3, r4, r5, r6};
        }

        private FileHost(String r3, int r4, String r5, boolean r6) {
            super(r3, r4);
            this.authority = (String) HostedFile.access$000(r5);
            this.writeable = r6;
        }

        public static FileHost valueOf(String r3) {
            return (FileHost) Enum.valueOf(FileHost.class, r3);
        }

        public static FileHost[] values() {
            return (FileHost[]) $VALUES.clone();
        }

        public String getAuthority() {
            return this.authority;
        }

        public boolean isWritable() {
            return this.writeable;
        }
    }

    public static final enum FileType extends Enum<FileType> {
        private static final /* synthetic */ FileType[] $VALUES = null;
        public static final FileType DIRECTORY = null;
        public static final FileType FILE = null;
        private String type;

        static {
            FileType r3 = new FileType("FILE", 0, "f");
            FILE = r3;
            FileType r4 = new FileType("DIRECTORY", 1, "d");
            DIRECTORY = r4;
            $VALUES = new FileType[]{r3, r4};
        }

        private FileType(String r3, int r4, String r5) {
            super(r3, r4);
            this.type = (String) HostedFile.access$000(r5);
        }

        public static FileType fromTypeCode(String r5) {
            FileType[] r3 = values();
            int r4 = r3.length;
            int r6 = 0;
        L3:
            if (r6 >= r4) goto L9;
            FileType r7 = r3[r6];
            if (r7.getTypeCode().equals(r5) == true) goto L6;
            r6 = r6 + 1;
            goto L3
        L6:
            return r7;
        L9:
            throw new IllegalArgumentException("unknown type: " + r5);
        }

        public static FileType valueOf(String r3) {
            return (FileType) Enum.valueOf(FileType.class, r3);
        }

        public static FileType[] values() {
            return (FileType[]) $VALUES.clone();
        }

        public String getTypeCode() {
            return this.type;
        }
    }

    public static final enum HostedFileColumn extends Enum<HostedFileColumn> {
        private static final /* synthetic */ HostedFileColumn[] $VALUES = null;
        public static final HostedFileColumn DATA = null;
        public static final HostedFileColumn DISPLAY_NAME = null;
        public static final HostedFileColumn NAME = null;
        public static final HostedFileColumn SIZE = null;
        public static final HostedFileColumn SIZE_2 = null;
        public static final HostedFileColumn TYPE = null;
        private final int androidType;
        private final String columnName;
        private final Class<?> columnType;
        private final int position;

        static {
            HostedFileColumn r3 = new HostedFileColumn("NAME", 0, "name", String.class, 3, 0);
            NAME = r3;
            HostedFileColumn r4 = new HostedFileColumn("TYPE", 1, "type", String.class, 3, 1);
            TYPE = r4;
            HostedFileColumn r5 = new HostedFileColumn("SIZE", 2, "size", Long.class, 1, 2);
            SIZE = r5;
            HostedFileColumn r6 = new HostedFileColumn("DATA", 3, "_data", Byte[].class, 4, 3);
            DATA = r6;
            HostedFileColumn r7 = new HostedFileColumn("DISPLAY_NAME", 4, "_display_name", String.class, 3, 4);
            DISPLAY_NAME = r7;
            HostedFileColumn r8 = new HostedFileColumn("SIZE_2", 5, "_size", Long.class, 2, 5);
            SIZE_2 = r8;
            $VALUES = new HostedFileColumn[]{r3, r4, r5, r6, r7, r8};
        }

        private HostedFileColumn(String r3, int r4, String r5, Class r6, int r7, int r8) {
            super(r3, r4);
            this.columnName = (String) HostedFile.access$000(r5);
            this.columnType = (Class) HostedFile.access$000(r6);
            this.androidType = r7;
            this.position = r8;
        }

        public static String[] getColumnNames() {
            HostedFileColumn[] r3 = values();
            int r4 = r3.length;
            String[] r5 = new String[r4];
            int r6 = 0;
        L3:
            if (r6 >= r4) goto L5;
            r5[r6] = r3[r6].getColumnName();
            r6 = r6 + 1;
            goto L3
        L5:
            return r5;
        }

        public static HostedFileColumn valueOf(String r3) {
            return (HostedFileColumn) Enum.valueOf(HostedFileColumn.class, r3);
        }

        public static HostedFileColumn[] values() {
            return (HostedFileColumn[]) $VALUES.clone();
        }

        public int getAndroidType() {
            return this.androidType;
        }

        public String getColumnName() {
            return this.columnName;
        }

        public Class<?> getColumnType() {
            return this.columnType;
        }

        public int getPosition() {
            return this.position;
        }
    }

    static {
        loggedOutputDir = new AtomicBoolean(false);
    }

    private HostedFile() {
    }

    static /* synthetic */ Object access$000(Object r3) {
        return checkNotNull(r3);
    }

    public static Uri buildUri(FileHost r3, String r4) {
        return new Uri.Builder().scheme(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT).authority(r3.getAuthority()).path(r4).build();
    }

    private static <T> T checkNotNull(T r3) {
        r3.getClass();
        return r3;
    }

    public static File getInputRootDirectory(Context r3) {
        return Environment.getExternalStorageDirectory();
    }

    public static File getOutputRootDirectory(Context r3) {
        if (((UserManager) r3.getSystemService("user")).isSystemUser() == false) goto L7;
        return Environment.getExternalStorageDirectory();
    L7:
        if (loggedOutputDir.getAndSet(true) == true) goto L10;
        Log.d(TAG, "Secondary user detected. Choosing local storage as output root dir: " + r3.getCacheDir().getAbsolutePath());
    L10:
        return r3.getCacheDir();
    }
}
