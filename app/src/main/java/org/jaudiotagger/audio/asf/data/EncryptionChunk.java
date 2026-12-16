package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class EncryptionChunk extends Chunk {
    private String keyID;
    private String licenseURL;
    private String protectionType;
    private String secretData;
    private final ArrayList<String> strings;

    public EncryptionChunk(BigInteger r3) {
        super(GUID.GUID_CONTENT_ENCRYPTION, r3);
        this.strings = new ArrayList();
        this.secretData = "";
        this.protectionType = "";
        this.keyID = "";
        this.licenseURL = "";
    }

    public void addString(String r3) {
        this.strings.add(r3);
    }

    public String getKeyID() {
        return this.keyID;
    }

    public String getLicenseURL() {
        return this.licenseURL;
    }

    public String getProtectionType() {
        return this.protectionType;
    }

    public String getSecretData() {
        return this.secretData;
    }

    public Collection<String> getStrings() {
        return new ArrayList(this.strings);
    }

    @Override // org.jaudiotagger.audio.asf.data.Chunk
    public String prettyPrint(String r5) {
        StringBuilder r3 = new StringBuilder(super.prettyPrint(r5));
        StringBuilder r4 = new StringBuilder();
        String r6 = Utils.LINE_SEPARATOR;
        r4.append(r6);
        r4.append(r5);
        r4.append(" Encryption:");
        r4.append(r6);
        r3.insert(0, r4.toString());
        r3.append(r5);
        r3.append("\t|->keyID ");
        r3.append(this.keyID);
        r3.append(r6);
        r3.append(r5);
        r3.append("\t|->secretData ");
        r3.append(this.secretData);
        r3.append(r6);
        r3.append(r5);
        r3.append("\t|->protectionType ");
        r3.append(this.protectionType);
        r3.append(r6);
        r3.append(r5);
        r3.append("\t|->licenseURL ");
        r3.append(this.licenseURL);
        r3.append(r6);
        this.strings.iterator();
        Iterator<String> r7 = this.strings.iterator();
    L4:
        if (r7.hasNext() == false) goto L7;
        String r8 = r7.next();
        r3.append(r5);
        r3.append("   |->");
        r3.append(r8);
        r3.append(Utils.LINE_SEPARATOR);
        goto L4
    L7:
        return r3.toString();
    }

    public void setKeyID(String r3) {
        this.keyID = r3;
    }

    public void setLicenseURL(String r3) {
        this.licenseURL = r3;
    }

    public void setProtectionType(String r3) {
        this.protectionType = r3;
    }

    public void setSecretData(String r3) {
        this.secretData = r3;
    }
}
