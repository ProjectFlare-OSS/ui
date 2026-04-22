package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wf1 extends nt1 implements e91 {
    public final /* synthetic */ int i;
    public final /* synthetic */ xf1[] j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wf1(xf1[] xf1VarArr, int i) {
        super(2);
        this.i = i;
        this.j = xf1VarArr;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        int i = this.i;
        xf1[] xf1VarArr = this.j;
        switch (i) {
            case 0:
                return Float.valueOf(vl5.g((qs2) obj, true, xf1VarArr, ((Number) obj2).floatValue()));
            default:
                return Float.valueOf(vl5.g((qs2) obj, false, xf1VarArr, ((Number) obj2).floatValue()));
        }
    }
}
