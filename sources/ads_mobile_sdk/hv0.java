package ads_mobile_sdk;

import defpackage.aw3;
import defpackage.fp4;
import defpackage.vl4;
import defpackage.y44;
import java.net.URL;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hv0 implements vl4 {
    public final pv0 a;
    public rp b;
    public fp4 c;
    public final defpackage.ku1 d;

    public hv0(cm0 cm0Var, pv0 pv0Var) {
        cm0Var.getClass();
        pv0Var.getClass();
        this.a = pv0Var;
        this.d = new aw3(new gv0(this));
    }

    @Override // defpackage.vl4
    public final void a(rp rpVar) {
        rpVar.getClass();
        this.b = rpVar;
        if (this.d.a()) {
            vl4 vl4Var = (vl4) this.d.getValue();
            rp rpVar2 = this.b;
            rpVar2.getClass();
            vl4Var.a(rpVar2);
        }
    }

    @Override // defpackage.vl4
    public final Object a(int i, long j, d4 d4Var) {
        Object objA = ((vl4) this.d.getValue()).a(i, j, d4Var);
        return objA == defpackage.lf0.a ? objA : y44.a;
    }

    @Override // defpackage.vl4
    public final void a(defpackage.lg0 lg0Var) {
        lg0Var.getClass();
        ((vl4) this.d.getValue()).a(lg0Var);
    }

    @Override // defpackage.vl4
    public final Object a(String str, Map map, defpackage.ee0 ee0Var) {
        Object objA = ((vl4) this.d.getValue()).a(str, map, ee0Var);
        return objA == defpackage.lf0.a ? objA : y44.a;
    }

    @Override // defpackage.vl4
    public final Object a(uv0 uv0Var, defpackage.es0 es0Var, lu1 lu1Var) {
        return ((vl4) this.d.getValue()).a(uv0Var, es0Var, lu1Var);
    }

    @Override // defpackage.vl4
    public final Object a(URL url, wi0 wi0Var, defpackage.ee0 ee0Var) {
        return ((vl4) this.d.getValue()).a(url, wi0Var, ee0Var);
    }

    @Override // defpackage.vl4
    public final Object a(URL url, defpackage.ee0 ee0Var) {
        return ((vl4) this.d.getValue()).a(url, ee0Var);
    }

    @Override // defpackage.vl4
    public final Object a(uv0 uv0Var, defpackage.es0 es0Var, Map map, boolean z, defpackage.ee0 ee0Var) {
        return ((vl4) this.d.getValue()).a(uv0Var, es0Var, map, z, ee0Var);
    }

    @Override // defpackage.vl4
    public final Object a(URL url, defpackage.es0 es0Var, Map map, boolean z, defpackage.ee0 ee0Var) {
        return ((vl4) this.d.getValue()).a(url, es0Var, map, z, ee0Var);
    }

    @Override // defpackage.vl4
    public final Object a(i71 i71Var) {
        Object objA = ((vl4) this.d.getValue()).a(i71Var);
        return objA == defpackage.lf0.a ? objA : y44.a;
    }

    @Override // defpackage.vl4
    public final void a(fp4 fp4Var) {
        fp4Var.getClass();
        this.c = fp4Var;
        if (this.d.a()) {
            vl4 vl4Var = (vl4) this.d.getValue();
            fp4 fp4Var2 = this.c;
            fp4Var2.getClass();
            vl4Var.a(fp4Var2);
        }
    }
}
