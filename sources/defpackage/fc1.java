package defpackage;

import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fc1 implements vd0 {
    public final int a;
    public final Path.FillType b;
    public final cg c;
    public final cg d;
    public final cg e;
    public final cg f;
    public final String g;
    public final boolean h;

    public fc1(String str, int i, Path.FillType fillType, cg cgVar, cg cgVar2, cg cgVar3, cg cgVar4, boolean z) {
        this.a = i;
        this.b = fillType;
        this.c = cgVar;
        this.d = cgVar2;
        this.e = cgVar3;
        this.f = cgVar4;
        this.g = str;
        this.h = z;
    }

    @Override // defpackage.vd0
    public final md0 a(u12 u12Var, f12 f12Var, pr prVar) {
        return new gc1(u12Var, f12Var, prVar, this);
    }
}
