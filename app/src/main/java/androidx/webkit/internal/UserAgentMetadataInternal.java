package androidx.webkit.internal;

import androidx.webkit.UserAgentMetadata;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UserAgentMetadataInternal {
    private static final String ARCHITECTURE = "ARCHITECTURE";
    private static final String BITNESS = "BITNESS";
    private static final int BRAND_VERSION_LENGTH = 3;
    private static final String BRAND_VERSION_LIST = "BRAND_VERSION_LIST";
    private static final String FORM_FACTORS = "FORM_FACTORS";
    private static final String FULL_VERSION = "FULL_VERSION";
    private static final String MOBILE = "MOBILE";
    private static final String MODEL = "MODEL";
    private static final String PLATFORM = "PLATFORM";
    private static final String PLATFORM_VERSION = "PLATFORM_VERSION";
    private static final String WOW64 = "WOW64";

    private UserAgentMetadataInternal() {
    }

    static Map<String, Object> convertUserAgentMetadataToMap(UserAgentMetadata r3) {
        HashMap r4 = new HashMap();
        r4.put(BRAND_VERSION_LIST, getBrandVersionArray(r3.getBrandVersionList()));
        r4.put(FULL_VERSION, r3.getFullVersion());
        r4.put(PLATFORM, r3.getPlatform());
        r4.put(PLATFORM_VERSION, r3.getPlatformVersion());
        r4.put(ARCHITECTURE, r3.getArchitecture());
        r4.put(MODEL, r3.getModel());
        r4.put(MOBILE, Boolean.valueOf(r3.isMobile()));
        r4.put(BITNESS, Integer.valueOf(r3.getBitness()));
        r4.put(WOW64, Boolean.valueOf(r3.isWow64()));
        if (WebViewFeatureInternal.USER_AGENT_METADATA_FORM_FACTORS.isSupportedByWebView() == false) goto L5;
        r4.put(FORM_FACTORS, getFormFactorsArray(r3.getFormFactors()));
    L5:
        return r4;
    }

    private static String[][] getBrandVersionArray(List<UserAgentMetadata.BrandVersion> r7) {
        if (r7 != null) goto L4;
        return null;
    L4:
        if (r7.isEmpty() == true) goto L14;
        String[][] r3 = (String[][]) Array.newInstance(String.class, new int[]{r7.size(), 3});
        int r4 = 0;
    L8:
        if (r4 >= r7.size()) goto L10;
        r3[r4][0] = r7.get(r4).getBrand();
        r3[r4][1] = r7.get(r4).getMajorVersion();
        r3[r4][2] = r7.get(r4).getFullVersion();
        r4 = r4 + 1;
        goto L8
    L10:
        return r3;
    L14:
        return null;
    }

    private static String[] getFormFactorsArray(List<String> r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.isEmpty() == true) goto L14;
        String[] r4 = new String[r3.size()];
        int r5 = 0;
    L8:
        if (r5 >= r3.size()) goto L10;
        r4[r5] = r3.get(r5);
        r5 = r5 + 1;
        goto L8
    L10:
        return r4;
    L14:
        return null;
    }

    static UserAgentMetadata getUserAgentMetadataFromMap(Map<String, Object> r9) {
        UserAgentMetadata.Builder r3 = new UserAgentMetadata.Builder();
        Object r4 = r9.get(BRAND_VERSION_LIST);
        int r5 = 0;
        if (r4 == null) goto L8;
        String[][] r6 = (String[][]) r4;
        ArrayList r7 = new ArrayList();
        int r8 = r6.length;
        int r10 = 0;
    L5:
        if (r10 >= r8) goto L7;
        String[] r11 = r6[r10];
        r7.add(new UserAgentMetadata.BrandVersion.Builder().setBrand(r11[0]).setMajorVersion(r11[1]).setFullVersion(r11[2]).build());
        r10 = r10 + 1;
        goto L5
    L7:
        r3.setBrandVersionList(r7);
    L8:
        String r12 = (String) r9.get(FULL_VERSION);
        if (r12 == null) goto L11;
        r3.setFullVersion(r12);
    L11:
        String r13 = (String) r9.get(PLATFORM);
        if (r13 == null) goto L14;
        r3.setPlatform(r13);
    L14:
        String r14 = (String) r9.get(PLATFORM_VERSION);
        if (r14 == null) goto L17;
        r3.setPlatformVersion(r14);
    L17:
        String r15 = (String) r9.get(ARCHITECTURE);
        if (r15 == null) goto L20;
        r3.setArchitecture(r15);
    L20:
        String r16 = (String) r9.get(MODEL);
        if (r16 == null) goto L23;
        r3.setModel(r16);
    L23:
        Boolean r17 = (Boolean) r9.get(MOBILE);
        if (r17 == null) goto L26;
        r3.setMobile(r17.booleanValue());
    L26:
        Integer r18 = (Integer) r9.get(BITNESS);
        if (r18 == null) goto L29;
        r3.setBitness(r18.intValue());
    L29:
        Boolean r19 = (Boolean) r9.get(WOW64);
        if (r19 == null) goto L32;
        r3.setWow64(r19.booleanValue());
    L32:
        String[] r20 = (String[]) r9.get(FORM_FACTORS);
        if (r20 == null) goto L39;
        ArrayList r21 = new ArrayList();
        int r22 = r20.length;
    L35:
        if (r5 >= r22) goto L37;
        r21.add(r20[r5]);
        r5 = r5 + 1;
        goto L35
    L37:
        r3.setFormFactors(r21);
    L39:
        return r3.build();
    }
}
