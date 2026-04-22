package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bm1 implements er1 {
    public static final bm1 a = new bm1();
    public static final cx2 b = new cx2("kotlin.Int", xw2.i);

    @Override // defpackage.er1
    public final Object a(v6 v6Var) {
        v6Var.getClass();
        return Integer.valueOf(v6Var.g());
    }

    @Override // defpackage.er1
    public final void b(m00 m00Var, Object obj) {
        m00Var.e(((Number) obj).intValue());
    }

    @Override // defpackage.er1
    public final ng3 d() {
        return b;
    }
}
