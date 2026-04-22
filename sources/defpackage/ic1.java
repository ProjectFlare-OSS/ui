package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ic1 implements vd0 {
    public final String a;
    public final int b;
    public final cg c;
    public final cg d;
    public final cg e;
    public final cg f;
    public final dg g;
    public final int h;
    public final int i;
    public final float j;
    public final ArrayList k;
    public final dg l;
    public final boolean m;

    public ic1(String str, int i, cg cgVar, cg cgVar2, cg cgVar3, cg cgVar4, dg dgVar, int i2, int i3, float f, ArrayList arrayList, dg dgVar2, boolean z) {
        this.a = str;
        this.b = i;
        this.c = cgVar;
        this.d = cgVar2;
        this.e = cgVar3;
        this.f = cgVar4;
        this.g = dgVar;
        this.h = i2;
        this.i = i3;
        this.j = f;
        this.k = arrayList;
        this.l = dgVar2;
        this.m = z;
    }

    @Override // defpackage.vd0
    public final md0 a(u12 u12Var, f12 f12Var, pr prVar) {
        return new jc1(u12Var, prVar, this);
    }
}
