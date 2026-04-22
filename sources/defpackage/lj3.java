package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lj3 implements vd0 {
    public final String a;
    public final dg b;
    public final ArrayList c;
    public final cg d;
    public final cg e;
    public final dg f;
    public final int g;
    public final int h;
    public final float i;
    public final boolean j;

    public lj3(String str, dg dgVar, ArrayList arrayList, cg cgVar, cg cgVar2, dg dgVar2, int i, int i2, float f, boolean z) {
        this.a = str;
        this.b = dgVar;
        this.c = arrayList;
        this.d = cgVar;
        this.e = cgVar2;
        this.f = dgVar2;
        this.g = i;
        this.h = i2;
        this.i = f;
        this.j = z;
    }

    @Override // defpackage.vd0
    public final md0 a(u12 u12Var, f12 f12Var, pr prVar) {
        return new ks3(u12Var, prVar, this);
    }
}
