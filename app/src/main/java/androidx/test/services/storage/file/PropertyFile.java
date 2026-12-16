package androidx.test.services.storage.file;

import android.net.Uri;
import androidx.annotation.RestrictTo;
import androidx.test.internal.util.Checks;
import androidx.test.services.storage.TestStorageConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class PropertyFile {

    public static final enum Authority extends Enum<Authority> {
        private static final /* synthetic */ Authority[] $VALUES = null;
        public static final Authority TEST_ARGS = null;
        private final String authority;

        static {
            Authority r3 = new Authority("TEST_ARGS", 0, TestStorageConstants.TEST_ARGS_PROVIDER_AUTHORITY);
            TEST_ARGS = r3;
            $VALUES = new Authority[]{r3};
        }

        private Authority(String r3, int r4, String r5) {
            super(r3, r4);
            this.authority = (String) Checks.checkNotNull(r5);
        }

        public static Authority valueOf(String r3) {
            return (Authority) Enum.valueOf(Authority.class, r3);
        }

        public static Authority[] values() {
            return (Authority[]) $VALUES.clone();
        }

        public String getAuthority() {
            return this.authority;
        }
    }

    public static final enum Column extends Enum<Column> {
        private static final /* synthetic */ Column[] $VALUES = null;
        public static final Column NAME = null;
        public static final Column VALUE = null;
        private final String columnName;
        private final int position;

        static {
            Column r3 = new Column("NAME", 0, "name", 0);
            NAME = r3;
            Column r4 = new Column("VALUE", 1, "value", 1);
            VALUE = r4;
            $VALUES = new Column[]{r3, r4};
        }

        private Column(String r3, int r4, String r5, int r6) {
            super(r3, r4);
            this.columnName = (String) Checks.checkNotNull(r5);
            this.position = r6;
        }

        public static String[] getNames() {
            Column[] r3 = values();
            int r4 = values().length;
            String[] r5 = new String[r4];
            int r6 = 0;
        L3:
            if (r6 >= r4) goto L5;
            r5[r6] = r3[r6].getName();
            r6 = r6 + 1;
            goto L3
        L5:
            return r5;
        }

        public static Column valueOf(String r3) {
            return (Column) Enum.valueOf(Column.class, r3);
        }

        public static Column[] values() {
            return (Column[]) $VALUES.clone();
        }

        public String getName() {
            return this.columnName;
        }

        public int getPosition() {
            return this.position;
        }
    }

    private PropertyFile() {
    }

    public static Uri buildUri(Authority r3) {
        Checks.checkNotNull(r3);
        return new Uri.Builder().scheme(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT).authority(r3.getAuthority()).build();
    }

    public static Uri buildUri(Authority r3, String r4) {
        Checks.checkNotNull(r3);
        Checks.checkNotNull(r4);
        return new Uri.Builder().scheme(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT).authority(r3.getAuthority()).path(r4).build();
    }
}
