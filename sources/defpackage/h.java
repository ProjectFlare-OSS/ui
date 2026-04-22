package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements q81 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h(ad2 ad2Var, zc2 zc2Var) {
        this.a = 15;
        this.b = ad2Var;
    }

    private final Object b(Object obj) {
        lv2 lv2Var = (lv2) this.b;
        synchronized (lv2Var.h) {
            po3 po3Var = (po3) lv2Var.j;
            po3Var.getClass();
            Object obj2 = po3Var.b;
            obj2.getClass();
            int i = po3Var.d;
            dc2 dc2Var = po3Var.c;
            if (dc2Var == null) {
                dc2Var = new dc2();
                po3Var.c = dc2Var;
                po3Var.f.l(obj2, dc2Var);
            }
            po3Var.b(obj, i, obj2, dc2Var);
        }
        return y44.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:249:0x02c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.q81
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 1206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h.invoke(java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ h(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public /* synthetic */ h(yk3 yk3Var, Object obj, int i) {
        this.a = i;
        this.b = obj;
    }
}
