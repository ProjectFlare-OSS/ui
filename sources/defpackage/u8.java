package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u8 {
    public static final u8 c;
    public static final u8 d;
    public static final u8 e;
    public static final u8 f;
    public static final u8 g;
    public static final u8 h;
    public static final u8 i;
    public static final u8 j;
    public static final u8 k;
    public static final u8 l;
    public static final u8 m;
    public static final u8 n;
    public static final u8 o;
    public static final u8 p;
    public static final u8 q;
    public static final u8 r;
    public final /* synthetic */ int a;
    public final String b;

    static {
        int i2 = 0;
        c = new u8("SHA1", i2);
        d = new u8("SHA224", i2);
        e = new u8("SHA256", i2);
        f = new u8("SHA384", i2);
        g = new u8("SHA512", i2);
        int i3 = 1;
        h = new u8("TINK", i3);
        i = new u8("CRUNCHY", i3);
        j = new u8("NO_PREFIX", i3);
        int i4 = 2;
        k = new u8("IEEE_P1363", i4);
        l = new u8("DER", i4);
        int i5 = 3;
        m = new u8("ASSUME_AES_GCM", i5);
        n = new u8("ASSUME_XCHACHA20POLY1305", i5);
        o = new u8("ASSUME_CHACHA20POLY1305", i5);
        p = new u8("ASSUME_AES_CTR_HMAC", i5);
        q = new u8("ASSUME_AES_EAX", i5);
        r = new u8("ASSUME_AES_GCM_SIV", i5);
    }

    public /* synthetic */ u8(String str, int i2) {
        this.a = i2;
        this.b = str;
    }

    public final String toString() {
        int i2 = this.a;
        return this.b;
    }
}
