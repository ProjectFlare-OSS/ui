package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g8 {
    public static final g8 c;
    public static final g8 d;
    public static final g8 e;
    public static final g8 f;
    public static final g8 g;
    public static final g8 h;
    public static final g8 i;
    public static final g8 j;
    public static final g8 k;
    public static final g8 l;
    public static final g8 m;
    public static final g8 n;
    public final /* synthetic */ int a;
    public final String b;

    static {
        int i2 = 0;
        c = new g8("TINK", i2);
        d = new g8("CRUNCHY", i2);
        e = new g8("LEGACY", i2);
        f = new g8("NO_PREFIX", i2);
        int i3 = 1;
        g = new g8("TINK", i3);
        h = new g8("CRUNCHY", i3);
        i = new g8("NO_PREFIX", i3);
        int i4 = 2;
        j = new g8("SHA256", i4);
        k = new g8("SHA384", i4);
        l = new g8("SHA512", i4);
        int i5 = 3;
        m = new g8("TINK", i5);
        n = new g8("NO_PREFIX", i5);
    }

    public /* synthetic */ g8(String str, int i2) {
        this.a = i2;
        this.b = str;
    }

    public final String toString() {
        int i2 = this.a;
        return this.b;
    }
}
