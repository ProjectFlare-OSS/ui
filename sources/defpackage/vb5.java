package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vb5 extends lv5 {
    private static final vb5 zzb;

    static {
        vb5 vb5Var = new vb5();
        zzb = vb5Var;
        lv5.k(vb5.class, vb5Var);
    }

    @Override // defpackage.lv5
    public final Object f(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cx5(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new vb5();
        }
        if (i2 == 4) {
            return new eb5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
