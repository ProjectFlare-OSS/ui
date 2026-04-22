package ads_mobile_sdk;

import defpackage.fp4;
import defpackage.vl4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gv0 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ hv0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gv0(hv0 hv0Var) {
        super(0);
        this.a = hv0Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        vl4 vl4Var;
        pv0 pv0Var = this.a.a;
        if (((Boolean) pv0Var.e.getValue()).booleanValue()) {
            Object obj = pv0Var.c.get();
            obj.getClass();
            vl4Var = (vl4) obj;
        } else {
            Object obj2 = pv0Var.b.get();
            obj2.getClass();
            vl4Var = (vl4) obj2;
        }
        fp4 fp4Var = this.a.c;
        if (fp4Var != null) {
            vl4Var.a(fp4Var);
        }
        rp rpVar = this.a.b;
        if (rpVar != null) {
            vl4Var.a(rpVar);
        }
        return vl4Var;
    }
}
