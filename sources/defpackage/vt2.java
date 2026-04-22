package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vt2 implements vd0 {
    public final String a;
    public final int b;
    public final dg c;
    public final mg d;
    public final dg e;
    public final dg f;
    public final dg g;
    public final dg h;
    public final dg i;
    public final boolean j;
    public final boolean k;

    public vt2(String str, int i, dg dgVar, mg mgVar, dg dgVar2, dg dgVar3, dg dgVar4, dg dgVar5, dg dgVar6, boolean z, boolean z2) {
        this.a = str;
        this.b = i;
        this.c = dgVar;
        this.d = mgVar;
        this.e = dgVar2;
        this.f = dgVar3;
        this.g = dgVar4;
        this.h = dgVar5;
        this.i = dgVar6;
        this.j = z;
        this.k = z2;
    }

    @Override // defpackage.vd0
    public final md0 a(u12 u12Var, f12 f12Var, pr prVar) {
        return new ut2(u12Var, prVar, this);
    }
}
