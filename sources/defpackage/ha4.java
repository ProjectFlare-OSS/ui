package defpackage;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ha4 implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ io2 a;
    public final /* synthetic */ ga4[] b;

    public ha4(io2 io2Var, ga4[] ga4VarArr) {
        this.a = io2Var;
        this.b = ga4VarArr;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        adapterView.getClass();
        view.getClass();
        ga4 ga4Var = this.b[i];
        io2 io2Var = this.a;
        io2Var.getClass();
        ga4Var.getClass();
        ft3 ft3Var = (ft3) io2Var.b;
        ft3Var.c0().o.f(ga4Var.a);
        ft3Var.c0().o.e(ga4Var.b);
        ft3Var.d0();
        ft3Var.c0().m(ft3Var.W());
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
