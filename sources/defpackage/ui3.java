package defpackage;

import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ui3 implements vd0 {
    public final boolean a;
    public final Path.FillType b;
    public final String c;
    public final cg d;
    public final cg e;
    public final boolean f;

    public ui3(String str, boolean z, Path.FillType fillType, cg cgVar, cg cgVar2, boolean z2) {
        this.c = str;
        this.a = z;
        this.b = fillType;
        this.d = cgVar;
        this.e = cgVar2;
        this.f = z2;
    }

    @Override // defpackage.vd0
    public final md0 a(u12 u12Var, f12 f12Var, pr prVar) {
        return new d01(u12Var, prVar, this);
    }

    public final String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.a + '}';
    }
}
