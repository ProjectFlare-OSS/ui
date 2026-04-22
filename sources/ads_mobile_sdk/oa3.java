package ads_mobile_sdk;

import defpackage.aw3;
import defpackage.cw4;
import defpackage.mk5;
import defpackage.nv4;
import defpackage.uy4;
import defpackage.vl5;
import defpackage.vw4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oa3 extends lz0 {
    public final vw4 c;
    public final kt d;
    public final cm0 e;
    public final defpackage.kf0 f;
    public final defpackage.kf0 g;
    public final kk2 h;
    public final nv4 i;
    public final uy4 j;
    public final defpackage.t70 k;
    public final defpackage.ku1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa3(vw4 vw4Var, kt ktVar, cm0 cm0Var, defpackage.kf0 kf0Var, defpackage.kf0 kf0Var2, kk2 kk2Var, cw4 cw4Var, uy4 uy4Var) {
        super((iq0) null, 1);
        vw4Var.getClass();
        ktVar.getClass();
        cm0Var.getClass();
        kf0Var.getClass();
        kf0Var2.getClass();
        kk2Var.getClass();
        cw4Var.getClass();
        uy4Var.getClass();
        this.c = vw4Var;
        this.d = ktVar;
        this.e = cm0Var;
        this.f = kf0Var;
        this.g = kf0Var2;
        this.h = kk2Var;
        this.i = cw4Var;
        this.j = uy4Var;
        this.k = vl5.b();
        this.l = new aw3(new na3(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ads_mobile_sdk.oa3 r12, defpackage.ee0 r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.oa3.a(ads_mobile_sdk.oa3, ee0):java.lang.Object");
    }

    @Override // ads_mobile_sdk.lz0
    public final Object e(defpackage.ee0 ee0Var) {
        if (((Boolean) this.l.getValue()).booleanValue()) {
            cm0 cm0Var = this.e;
            cm0Var.getClass();
            defpackage.kf0 kf0Var = ((Boolean) cm0Var.a("gads:webview_initialization_executor:enabled", Boolean.FALSE, vl.b)).booleanValue() ? this.g : this.f;
            ka3 ka3Var = new ka3(this, null);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(ka3Var, null), 2);
        } else {
            ((defpackage.gp1) this.k).a0();
        }
        return new op0(y44.a);
    }

    public final Object a(defpackage.ge0 ge0Var) {
        boolean zBooleanValue = ((Boolean) this.l.getValue()).booleanValue();
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        y44 y44Var = y44.a;
        if (zBooleanValue) {
            Object objP = this.k.p(ge0Var);
            return objP == lf0Var ? objP : y44Var;
        }
        Object objB = this.j.b(ge0Var);
        return objB == lf0Var ? objB : y44Var;
    }
}
