package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ve5 extends mp5 {
    private static final ve5 zzd;
    private zp5 zzb = nr5.e;

    static {
        ve5 ve5Var = new ve5();
        zzd = ve5Var;
        mp5.l(ve5.class, ve5Var);
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzb"});
        }
        if (i2 == 3) {
            return new ve5();
        }
        if (i2 == 4) {
            return new sc5(zzd);
        }
        if (i2 == 5) {
            return zzd;
        }
        throw null;
    }
}
