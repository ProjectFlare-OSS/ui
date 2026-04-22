package defpackage;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ri3 implements yq2, kr, wr1 {
    public final String b;
    public final boolean c;
    public final u12 d;
    public final yi3 e;
    public boolean f;
    public final Path a = new Path();
    public final b93 g = new b93(16);

    public ri3(u12 u12Var, pr prVar, ij3 ij3Var) {
        this.b = ij3Var.a;
        this.c = ij3Var.d;
        this.d = u12Var;
        yi3 yi3Var = new yi3((List) ij3Var.c.b);
        this.e = yi3Var;
        prVar.f(yi3Var);
        yi3Var.a(this);
    }

    @Override // defpackage.kr
    public final void a() {
        this.f = false;
        this.d.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    @Override // defpackage.md0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.util.List r6, java.util.List r7) {
        /*
            r5 = this;
            r7 = 0
            r0 = 0
        L2:
            r1 = r6
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r2 = r1.size()
            if (r0 >= r2) goto L42
            java.lang.Object r1 = r1.get(r0)
            md0 r1 = (defpackage.md0) r1
            boolean r2 = r1 instanceof defpackage.o34
            if (r2 == 0) goto L2a
            r2 = r1
            o34 r2 = (defpackage.o34) r2
            int r3 = r2.c
            r4 = 1
            if (r3 != r4) goto L2a
            b93 r1 = r5.g
            java.lang.Object r1 = r1.b
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r2)
            r2.c(r5)
            goto L3f
        L2a:
            boolean r2 = r1 instanceof defpackage.l93
            if (r2 == 0) goto L3f
            if (r7 != 0) goto L35
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L35:
            l93 r1 = (defpackage.l93) r1
            or r2 = r1.b
            r2.a(r5)
            r7.add(r1)
        L3f:
            int r0 = r0 + 1
            goto L2
        L42:
            yi3 r5 = r5.e
            r5.m = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ri3.b(java.util.List, java.util.List):void");
    }

    @Override // defpackage.vr1
    public final void c(xg0 xg0Var, Object obj) {
        if (obj == z12.N) {
            this.e.j(xg0Var);
        }
    }

    @Override // defpackage.vr1
    public final void d(ur1 ur1Var, int i, ArrayList arrayList, ur1 ur1Var2) {
        r92.g(ur1Var, i, arrayList, ur1Var2, this);
    }

    @Override // defpackage.yq2
    public final Path g() {
        boolean z = this.f;
        yi3 yi3Var = this.e;
        Path path = this.a;
        if (z && yi3Var.e == null) {
            return path;
        }
        path.reset();
        if (this.c) {
            this.f = true;
            return path;
        }
        Path path2 = (Path) yi3Var.e();
        if (path2 == null) {
            return path;
        }
        path.set(path2);
        path.setFillType(Path.FillType.EVEN_ODD);
        this.g.j(path);
        this.f = true;
        return path;
    }

    @Override // defpackage.md0
    public final String getName() {
        return this.b;
    }
}
