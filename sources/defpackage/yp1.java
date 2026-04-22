package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yp1 extends q91 implements e91 {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yp1(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, obj, cls, str, str2, i2);
        this.a = i3;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ng3 ng3Var = (ng3) obj;
                int iIntValue = ((Number) obj2).intValue();
                ng3Var.getClass();
                zp1 zp1Var = (zp1) this.receiver;
                zp1Var.getClass();
                boolean z = !ng3Var.j(iIntValue) && ng3Var.i(iIntValue).c();
                zp1Var.b = z;
                return Boolean.valueOf(z);
            case 1:
                return mk5.u((s83) this.receiver, (q81) obj, (ee0) obj2);
            default:
                return mk5.u((s83) this.receiver, (q81) obj, (ee0) obj2);
        }
    }
}
