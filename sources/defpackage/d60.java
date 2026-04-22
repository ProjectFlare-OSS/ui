package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d60 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ f60 b;

    public d60(f60 f60Var, int i) {
        this.b = f60Var;
        this.a = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g60 g60Var = this.b.e;
        int i = g60Var.c;
        int i2 = this.a;
        if (i != i2) {
            g60Var.c = i2;
            g60Var.notifyDataSetChanged();
        }
        te2 te2Var = g60Var.a;
        int i3 = g60Var.b[i2];
        o60 o60Var = (o60) te2Var.b;
        int i4 = o60Var.o0;
        if (i4 == i3) {
            o60.h0(o60Var, i4);
            o60Var.c0(false, false);
        } else {
            o60Var.o0 = i3;
            if (o60Var.r0) {
                o60Var.i0(i3);
            }
        }
    }
}
