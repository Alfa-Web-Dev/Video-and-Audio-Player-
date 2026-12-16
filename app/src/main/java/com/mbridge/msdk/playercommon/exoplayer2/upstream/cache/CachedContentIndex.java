package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.AtomicFile;
import com.mbridge.msdk.playercommon.exoplayer2.util.ReusableBufferedOutputStream;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
class CachedContentIndex {
    public static final String FILE_NAME = "cached_content_index.exi";
    private static final int FLAG_ENCRYPTED_INDEX = 1;
    private static final int VERSION = 2;
    private final AtomicFile atomicFile;
    private ReusableBufferedOutputStream bufferedOutputStream;
    private boolean changed;
    private final Cipher cipher;
    private final boolean encrypt;
    private final SparseArray<String> idToKey;
    private final HashMap<String, CachedContent> keyToContent;
    private final SecretKeySpec secretKeySpec;

    public CachedContentIndex(File r3) {
        this(r3, null);
    }

    private void add(CachedContent r3) {
        this.keyToContent.put(r3.key, r3);
        this.idToKey.put(r3.id, r3.key);
    }

    private CachedContent addNew(String r3) {
        CachedContent r4 = new CachedContent(getNewId(this.idToKey), r3);
        add(r4);
        this.changed = true;
        return r4;
    }

    private static Cipher getCipher() throws NoSuchPaddingException, NoSuchAlgorithmException {
        if (Util.SDK_INT != 18) goto L7;
        return Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
    L7:
        return Cipher.getInstance("AES/CBC/PKCS5PADDING");
    }

    public static int getNewId(SparseArray<String> r3) {
        int r4 = r3.size();
        int r5 = 0;
        if (r4 != 0) goto L5;
        int r6 = 0;
    L6:
        if (r6 >= 0) goto L13;
    L7:
        if (r5 >= r4) goto L12;
        if (r5 != r3.keyAt(r5)) goto L12;
        r5 = r5 + 1;
    L12:
        return r5;
    L13:
        return r6;
    L5:
        r6 = r3.keyAt(r4 - 1) + 1;
        goto L6
    }

    private boolean readFile() {
        DataInputStream r3 = null;
        BufferedInputStream r4 = new BufferedInputStream(this.atomicFile.openRead());     // Catch: Throwable -> L48 IOException -> L55
        DataInputStream r5 = new DataInputStream(r4);     // Catch: Throwable -> L48 IOException -> L55
        int r6 = r5.readInt();     // Catch: Throwable -> L30 IOException -> L45
        if (r6 >= 0) goto L7;
    L46:
        Util.closeQuietly(r5);
        return false;
    L7:
        if (r6 > 2) goto L46;
        if ((r5.readInt() & 1) == 0) goto L25;
        if (this.cipher != null) goto L16;
        Util.closeQuietly(r5);
        return false;
    L16:
        byte[] r7 = new byte[16];     // Catch: Throwable -> L30 IOException -> L45
        r5.readFully(r7);     // Catch: Throwable -> L30 IOException -> L45
        this.cipher.init(2, this.secretKeySpec, new IvParameterSpec(r7));     // Catch: InvalidAlgorithmParameterException -> L19 InvalidKeyException -> L21 Throwable -> L30 IOException -> L45
        r5 = new DataInputStream(new CipherInputStream(r4, this.cipher));     // Catch: Throwable -> L30 IOException -> L45
    L27:
        int r8 = r5.readInt();     // Catch: Throwable -> L30 IOException -> L45
        int r9 = 0;
        int r10 = 0;
    L28:
        if (r9 >= r8) goto L32;
        CachedContent r11 = CachedContent.readFromStream(r6, r5);     // Catch: Throwable -> L30 IOException -> L45
        add(r11);     // Catch: Throwable -> L30 IOException -> L45
        r10 = r10 + r11.headerHashCode(r6);     // Catch: Throwable -> L30 IOException -> L45
        r9 = r9 + 1;     // Catch: Throwable -> L30 IOException -> L45
        goto L28
    L32:
        int r12 = r5.readInt();     // Catch: Throwable -> L30 IOException -> L45
        if (r5.read() != (-1)) goto L36;
        boolean r13 = true;
    L37:
        if (r12 != r10) goto L42;
        if (r13 == false) goto L42;
        Util.closeQuietly(r5);
        return true;
    L42:
        Util.closeQuietly(r5);
        return false;
    L36:
        r13 = false;
        goto L37
    L19:
        e = e;
    L23:
        throw new IllegalStateException(e);     // Catch: Throwable -> L30 IOException -> L45
    L21:
        e = e;
        goto L23
    L25:
        if (this.encrypt == false) goto L27;
        this.changed = true;     // Catch: Throwable -> L30 IOException -> L45
    L45:
        r3 = r5;
    L30:
        th = th;
        r3 = r5;
    L49:
        if (r3 == null) goto L51;
        Util.closeQuietly(r3);
    L51:
        throw th;
    L48:
        th = th;
    L52:
        if (r3 == null) goto L54;
        Util.closeQuietly(r3);
    L54:
        return false;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void writeFile() throws Cache.CacheException {
        DataOutputStream r3 = null;
        DataOutputStream r4 = null;
        OutputStream r5 = this.atomicFile.startWrite();     // Catch: Throwable -> L6 IOException -> L8
        ReusableBufferedOutputStream r6 = this.bufferedOutputStream;     // Catch: Throwable -> L6 IOException -> L8
        if (r6 != null) goto L10;
        this.bufferedOutputStream = new ReusableBufferedOutputStream(r5);     // Catch: Throwable -> L6 IOException -> L8
    L11:
        DataOutputStream r7 = new DataOutputStream(this.bufferedOutputStream);     // Catch: Throwable -> L6 IOException -> L8
    L51:
        r7.writeInt(2);     // Catch: Throwable -> L18 IOException -> L20
        r7.writeInt(this.encrypt ? 1 : 0);     // Catch: Throwable -> L18 IOException -> L20
        if (this.encrypt == false) goto L44;
        byte[] r8 = new byte[16];     // Catch: Throwable -> L18 IOException -> L20
        new Random().nextBytes(r8);     // Catch: Throwable -> L18 IOException -> L20
        r7.write(r8);     // Catch: Throwable -> L18 IOException -> L20
        IvParameterSpec r9 = new IvParameterSpec(r8);     // Catch: Throwable -> L18 IOException -> L20
        this.cipher.init(1, this.secretKeySpec, r9);     // Catch: Throwable -> L18 IOException -> L20 InvalidAlgorithmParameterException -> L22 InvalidKeyException -> L24
        r7.flush();     // Catch: Throwable -> L18 IOException -> L20
        r7 = new DataOutputStream(new CipherOutputStream(this.bufferedOutputStream, this.cipher));     // Catch: Throwable -> L18 IOException -> L20
        goto L44
    L22:
        e = e;
    L26:
        throw new IllegalStateException(e);     // Catch: Throwable -> L18 IOException -> L20
    L24:
        e = e;
    L44:
        r7.writeInt(this.keyToContent.size());     // Catch: Throwable -> L31 IOException -> L33
        Iterator<CachedContent> r10 = this.keyToContent.values().iterator();     // Catch: Throwable -> L31 IOException -> L33
        int r11 = 0;
    L29:
        if (r10.hasNext() == false) goto L35;
        CachedContent r12 = r10.next();     // Catch: Throwable -> L31 IOException -> L33
        r12.writeToStream(r7);     // Catch: Throwable -> L31 IOException -> L33
        r11 = r11 + r12.headerHashCode(2);     // Catch: Throwable -> L31 IOException -> L33
        goto L29
    L35:
        r7.writeInt(r11);     // Catch: Throwable -> L31 IOException -> L33
        this.atomicFile.endWrite(r7);     // Catch: Throwable -> L31 IOException -> L33
        Util.closeQuietly(null);
        return;
    L33:
        e = move-exception;
        DataOutputStream r13 = r7;
        e = e;
        r4 = r13;
    L38:
        IOException r14 = e;
        r7 = r4;
        IOException e3 = r14;
    L40:
        throw new Cache.CacheException(e3);     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        DataOutputStream r15 = r7;
        th = th;
        r3 = r15;
    L41:
        Throwable r16 = th;
        r7 = r3;
        Throwable th = r16;
    L42:
        Util.closeQuietly(r7);
        throw th;
    L20:
        e3 = e;
    L18:
        th = th;
        goto L42
    L10:
        r6.reset(r5);     // Catch: Throwable -> L6 IOException -> L8
    L8:
        e = e;
    L6:
        th = th;
        goto L41
    }

    public void applyContentMetadataMutations(String r3, ContentMetadataMutations r4) {
        if (getOrAdd(r3).applyMetadataMutations(r4) == false) goto L6;
        this.changed = true;
        return;
    }

    public int assignIdForKey(String r3) {
        return getOrAdd(r3).id;
    }

    public CachedContent get(String r3) {
        return this.keyToContent.get(r3);
    }

    public Collection<CachedContent> getAll() {
        return this.keyToContent.values();
    }

    public ContentMetadata getContentMetadata(String r3) {
        CachedContent r4 = get(r3);
        if (r4 == null) goto L7;
        return r4.getMetadata();
    L7:
        return DefaultContentMetadata.EMPTY;
    }

    public String getKeyForId(int r3) {
        return this.idToKey.get(r3);
    }

    public Set<String> getKeys() {
        return this.keyToContent.keySet();
    }

    public CachedContent getOrAdd(String r3) {
        CachedContent r4 = this.keyToContent.get(r3);
        if (r4 == null) goto L5;
        return r4;
    L5:
        return addNew(r3);
    }

    public void load() {
        Assertions.checkState(!this.changed);
        if (readFile() == true) goto L6;
        this.atomicFile.delete();
        this.keyToContent.clear();
        this.idToKey.clear();
        return;
    }

    public void maybeRemove(String r3) {
        CachedContent r4 = this.keyToContent.get(r3);
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.isEmpty() == true) goto L7;
        return;
    L7:
        if (r4.isLocked() == true) goto L12;
        this.keyToContent.remove(r3);
        this.idToKey.remove(r4.id);
        this.changed = true;
        return;
    }

    public void removeEmpty() {
        int r3 = this.keyToContent.size();
        String[] r4 = new String[r3];
        this.keyToContent.keySet().toArray(r4);
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        maybeRemove(r4[r5]);
        r5 = r5 + 1;
        goto L3
    }

    public void store() throws Cache.CacheException {
        if (this.changed == true) goto L5;
        return;
    L5:
        writeFile();
        this.changed = false;
    }

    public CachedContentIndex(File r3, byte[] r4) {
        if (r4 == null) goto L4;
        boolean r5 = true;
    L5:
        this(r3, r4, r5);
        return;
    L4:
        r5 = false;
        goto L5
    }

    public CachedContentIndex(File r3, byte[] r4, boolean r5) {
        this.encrypt = r5;
        boolean r6 = true;
        if (r4 != null) goto L5;
        Assertions.checkState(!r5);
        this.cipher = null;
        this.secretKeySpec = null;
    L17:
        this.keyToContent = new HashMap();
        this.idToKey = new SparseArray();
        this.atomicFile = new AtomicFile(new File(r3, FILE_NAME));
        return;
    L5:
        if (r4.length == 16) goto L8;
        r6 = false;
    L8:
        Assertions.checkArgument(r6);
        this.cipher = getCipher();     // Catch: NoSuchPaddingException -> L11 Throwable -> L13
        this.secretKeySpec = new SecretKeySpec(r4, "AES");     // Catch: NoSuchPaddingException -> L11 Throwable -> L13
    L13:
        e = move-exception;
        throw new IllegalStateException(e);
    }
}
