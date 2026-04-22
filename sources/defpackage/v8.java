package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v8 implements yu3 {
    public static final v8 c;
    public static final v8 d;
    public static final v8 e;
    public static final v8 f;
    public static final v8 g;
    public static final v8 h;
    public static final v8 i;
    public static final v8 j;
    public static final v8 k;
    public static final v8 l;
    public static final v8 m;
    public static final v8 n;
    public static final v8 o;
    public static final v8 p;
    public final /* synthetic */ int a;
    public String b;

    static {
        int i2 = 0;
        c = new v8("TINK", i2);
        d = new v8("CRUNCHY", i2);
        e = new v8("NO_PREFIX", i2);
        int i3 = 1;
        f = new v8("TINK", i3);
        g = new v8("CRUNCHY", i3);
        h = new v8("NO_PREFIX", i3);
        int i4 = 2;
        i = new v8("TINK", i4);
        j = new v8("CRUNCHY", i4);
        k = new v8("LEGACY", i4);
        l = new v8("NO_PREFIX", i4);
        int i5 = 3;
        m = new v8("TINK", i5);
        n = new v8("NO_PREFIX", i5);
        int i6 = 4;
        o = new v8("TINK", i6);
        p = new v8("NO_PREFIX", i6);
    }

    public /* synthetic */ v8(String str, int i2) {
        this.a = i2;
        this.b = str;
    }

    @Override // defpackage.yu3
    public String q() {
        return this.b;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return this.b;
            case 2:
                return this.b;
            case 3:
                return this.b;
            case 4:
                return this.b;
            default:
                return super.toString();
        }
    }

    @Override // defpackage.yu3
    public void u(xu3 xu3Var) {
    }
}
