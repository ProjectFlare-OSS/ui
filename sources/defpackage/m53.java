package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m53 implements jr0, yq2, vc1, kr, wr1 {
    public final Matrix a = new Matrix();
    public final Path b = new Path();
    public final u12 c;
    public final pr d;
    public final String e;
    public final boolean f;
    public final w21 g;
    public final w21 h;
    public final v14 i;
    public qd0 j;

    public m53(u12 u12Var, pr prVar, j23 j23Var) {
        this.c = u12Var;
        this.d = prVar;
        this.e = j23Var.b;
        this.f = j23Var.d;
        w21 w21VarG = j23Var.c.g();
        this.g = w21VarG;
        prVar.f(w21VarG);
        w21VarG.a(this);
        w21 w21VarG2 = ((dg) j23Var.e).g();
        this.h = w21VarG2;
        prVar.f(w21VarG2);
        w21VarG2.a(this);
        kg kgVar = (kg) j23Var.f;
        kgVar.getClass();
        v14 v14Var = new v14(kgVar);
        this.i = v14Var;
        v14Var.a(prVar);
        v14Var.b(this);
    }

    @Override // defpackage.kr
    public final void a() {
        this.c.invalidateSelf();
    }

    @Override // defpackage.md0
    public final void b(List list, List list2) {
        this.j.b(list, list2);
    }

    @Override // defpackage.vr1
    public final void c(xg0 xg0Var, Object obj) {
        if (this.i.c(xg0Var, obj)) {
            return;
        }
        if (obj == z12.s) {
            this.g.j(xg0Var);
        } else if (obj == z12.t) {
            this.h.j(xg0Var);
        }
    }

    @Override // defpackage.vr1
    public final void d(ur1 ur1Var, int i, ArrayList arrayList, ur1 ur1Var2) {
        r92.g(ur1Var, i, arrayList, ur1Var2, this);
        for (int i2 = 0; i2 < this.j.i.size(); i2++) {
            md0 md0Var = (md0) this.j.i.get(i2);
            if (md0Var instanceof wr1) {
                r92.g(ur1Var, i, arrayList, ur1Var2, (wr1) md0Var);
            }
        }
    }

    @Override // defpackage.jr0
    public final void e(RectF rectF, Matrix matrix, boolean z) {
        this.j.e(rectF, matrix, z);
    }

    @Override // defpackage.vc1
    public final void f(ListIterator listIterator) {
        if (this.j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((md0) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.j = new qd0(this.c, this.d, "Repeater", this.f, arrayList, null);
    }

    @Override // defpackage.yq2
    public final Path g() {
        Path pathG = this.j.g();
        Path path = this.b;
        path.reset();
        float fFloatValue = ((Float) this.g.e()).floatValue();
        float fFloatValue2 = ((Float) this.h.e()).floatValue();
        for (int i = ((int) fFloatValue) - 1; i >= 0; i--) {
            Matrix matrixF = this.i.f(i + fFloatValue2);
            Matrix matrix = this.a;
            matrix.set(matrixF);
            path.addPath(pathG, matrix);
        }
        return path;
    }

    @Override // defpackage.md0
    public final String getName() {
        return this.e;
    }

    @Override // defpackage.jr0
    public final void h(Canvas canvas, Matrix matrix, int i, wr0 wr0Var) {
        float fFloatValue = ((Float) this.g.e()).floatValue();
        float fFloatValue2 = ((Float) this.h.e()).floatValue();
        v14 v14Var = this.i;
        float fFloatValue3 = ((Float) v14Var.v.e()).floatValue() / 100.0f;
        float fFloatValue4 = ((Float) v14Var.w.e()).floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            Matrix matrix2 = this.a;
            matrix2.set(matrix);
            float f = i2;
            matrix2.preConcat(v14Var.f(f + fFloatValue2));
            this.j.h(canvas, matrix2, (int) (r92.f(fFloatValue3, fFloatValue4, f / fFloatValue) * i), wr0Var);
        }
    }
}
