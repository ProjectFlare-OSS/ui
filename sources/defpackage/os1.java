package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class os1 {
    public static final ms1 h = new ms1(3);
    public final jw a;
    public final zr1 b;
    public final n9 c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final ms1 g;

    public os1(jw jwVar, zr1 zr1Var, int i, boolean z, boolean z2, ms1 ms1Var) {
        this.a = jwVar;
        this.b = zr1Var;
        int iOrdinal = zr1Var.ordinal();
        this.c = iOrdinal != 1 ? iOrdinal != 3 ? n9.g : n9.h : n9.f;
        this.d = i;
        this.e = z;
        this.f = z2;
        this.g = ms1Var;
    }

    public final jw a() {
        switch (this.g.a) {
            case 2:
                cc2.b.a().getClass();
                break;
        }
        return this.a;
    }
}
