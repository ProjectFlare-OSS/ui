package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nk5 extends gd5 {
    private static final nk5 zzb;

    static {
        nk5 nk5Var = new nk5();
        zzb = nk5Var;
        gd5.f(nk5.class, nk5Var);
    }

    public static nk5 o() {
        return zzb;
    }

    @Override // defpackage.gd5
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ah5(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new nk5();
        }
        if (i2 == 4) {
            return new ca5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
