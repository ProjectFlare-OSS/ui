package defpackage;

import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ky3 extends xg0 {
    public final /* synthetic */ w12 e;
    public final /* synthetic */ xg0 f;
    public final /* synthetic */ eq0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky3(w12 w12Var, xg0 xg0Var, eq0 eq0Var) {
        super(26);
        this.e = w12Var;
        this.f = xg0Var;
        this.g = eq0Var;
    }

    @Override // defpackage.xg0
    public final Object I(w12 w12Var) {
        float f = w12Var.a;
        float f2 = w12Var.b;
        String str = ((eq0) w12Var.c).a;
        String str2 = ((eq0) w12Var.d).a;
        float f3 = w12Var.e;
        float f4 = w12Var.f;
        float f5 = w12Var.g;
        w12 w12Var2 = this.e;
        w12Var2.a = f;
        w12Var2.b = f2;
        w12Var2.c = str;
        w12Var2.d = str2;
        w12Var2.e = f3;
        w12Var2.f = f4;
        w12Var2.g = f5;
        String str3 = (String) this.f.I(w12Var2);
        eq0 eq0Var = (eq0) (w12Var.f == 1.0f ? w12Var.d : w12Var.c);
        String str4 = eq0Var.b;
        float f6 = eq0Var.c;
        int i = eq0Var.d;
        int i2 = eq0Var.e;
        float f7 = eq0Var.f;
        float f8 = eq0Var.g;
        int i3 = eq0Var.h;
        int i4 = eq0Var.i;
        float f9 = eq0Var.j;
        boolean z = eq0Var.k;
        PointF pointF = eq0Var.l;
        PointF pointF2 = eq0Var.m;
        eq0 eq0Var2 = this.g;
        eq0Var2.a = str3;
        eq0Var2.b = str4;
        eq0Var2.c = f6;
        eq0Var2.d = i;
        eq0Var2.e = i2;
        eq0Var2.f = f7;
        eq0Var2.g = f8;
        eq0Var2.h = i3;
        eq0Var2.i = i4;
        eq0Var2.j = f9;
        eq0Var2.k = z;
        eq0Var2.l = pointF;
        eq0Var2.m = pointF2;
        return eq0Var2;
    }
}
