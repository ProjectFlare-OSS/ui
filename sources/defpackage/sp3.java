package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sp3 {
    public final um1 a;
    public final boolean b;
    public final rp3 c;
    public final int d;

    public sp3(rp3 rp3Var, boolean z, um1 um1Var) {
        this.c = rp3Var;
        this.b = z;
        this.a = um1Var;
        this.d = Integer.MAX_VALUE;
    }

    public static sp3 a(char c) {
        return new sp3(new vm2(14, new z10(c)));
    }

    public sp3(rp3 rp3Var) {
        this(rp3Var, false, b20.h);
    }
}
