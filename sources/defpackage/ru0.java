package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ru0 implements yq2, kr, wr1 {
    public final String b;
    public final u12 c;
    public final dc1 d;
    public final or e;
    public final k30 f;
    public boolean h;
    public final Path a = new Path();
    public final b93 g = new b93(16);

    public ru0(u12 u12Var, pr prVar, k30 k30Var) {
        this.b = k30Var.a;
        this.c = u12Var;
        or orVarG = k30Var.c.g();
        this.d = (dc1) orVarG;
        or orVarG2 = k30Var.b.g();
        this.e = orVarG2;
        this.f = k30Var;
        prVar.f(orVarG);
        prVar.f(orVarG2);
        orVarG.a(this);
        orVarG2.a(this);
    }

    @Override // defpackage.kr
    public final void a() {
        this.h = false;
        this.c.invalidateSelf();
    }

    @Override // defpackage.md0
    public final void b(List list, List list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                return;
            }
            md0 md0Var = (md0) arrayList.get(i);
            if (md0Var instanceof o34) {
                o34 o34Var = (o34) md0Var;
                if (o34Var.c == 1) {
                    ((ArrayList) this.g.b).add(o34Var);
                    o34Var.c(this);
                }
            }
            i++;
        }
    }

    @Override // defpackage.vr1
    public final void c(xg0 xg0Var, Object obj) {
        if (obj == z12.f) {
            this.d.j(xg0Var);
        } else if (obj == z12.i) {
            this.e.j(xg0Var);
        }
    }

    @Override // defpackage.vr1
    public final void d(ur1 ur1Var, int i, ArrayList arrayList, ur1 ur1Var2) {
        r92.g(ur1Var, i, arrayList, ur1Var2, this);
    }

    @Override // defpackage.yq2
    public final Path g() {
        boolean z = this.h;
        Path path = this.a;
        if (z) {
            return path;
        }
        path.reset();
        k30 k30Var = this.f;
        if (k30Var.e) {
            this.h = true;
            return path;
        }
        PointF pointF = (PointF) this.d.e();
        float f = pointF.x / 2.0f;
        float f2 = pointF.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = f2 * 0.55228f;
        path.reset();
        if (k30Var.d) {
            float f5 = -f2;
            path.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            path.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            path.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            path.cubicTo(f10, f2, f, f9, f, 0.0f);
            path.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            path.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            path.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            path.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            path.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            path.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF pointF2 = (PointF) this.e.e();
        path.offset(pointF2.x, pointF2.y);
        path.close();
        this.g.j(path);
        this.h = true;
        return path;
    }

    @Override // defpackage.md0
    public final String getName() {
        return this.b;
    }
}
