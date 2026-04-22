package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qd0 implements jr0, yq2, kr, vr1 {
    public final y75 a;
    public final RectF b;
    public final gh2 c;
    public final Matrix d;
    public final Path e;
    public final RectF f;
    public final String g;
    public final boolean h;
    public final ArrayList i;
    public final u12 j;
    public ArrayList k;
    public final v14 l;

    public qd0(u12 u12Var, pr prVar, String str, boolean z, ArrayList arrayList, kg kgVar) {
        this.a = new y75();
        this.b = new RectF();
        this.c = new gh2();
        this.d = new Matrix();
        this.e = new Path();
        this.f = new RectF();
        this.g = str;
        this.j = u12Var;
        this.h = z;
        this.i = arrayList;
        if (kgVar != null) {
            v14 v14Var = new v14(kgVar);
            this.l = v14Var;
            v14Var.a(prVar);
            v14Var.b(this);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            md0 md0Var = (md0) arrayList.get(size);
            if (md0Var instanceof vc1) {
                arrayList2.add((vc1) md0Var);
            }
        }
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ((vc1) arrayList2.get(size2)).f(arrayList.listIterator(arrayList.size()));
        }
    }

    @Override // defpackage.kr
    public final void a() {
        this.j.invalidateSelf();
    }

    @Override // defpackage.md0
    public final void b(List list, List list2) {
        int size = list.size();
        ArrayList arrayList = this.i;
        ArrayList arrayList2 = new ArrayList(arrayList.size() + size);
        arrayList2.addAll(list);
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            md0 md0Var = (md0) arrayList.get(size2);
            md0Var.b(arrayList2, arrayList.subList(0, size2));
            arrayList2.add(md0Var);
        }
    }

    @Override // defpackage.vr1
    public final void c(xg0 xg0Var, Object obj) {
        v14 v14Var = this.l;
        if (v14Var != null) {
            v14Var.c(xg0Var, obj);
        }
    }

    @Override // defpackage.vr1
    public final void d(ur1 ur1Var, int i, ArrayList arrayList, ur1 ur1Var2) {
        String str = this.g;
        if (!ur1Var.c(i, str) && !"__container".equals(str)) {
            return;
        }
        if (!"__container".equals(str)) {
            ur1 ur1Var3 = new ur1(ur1Var2);
            ur1Var3.a.add(str);
            if (ur1Var.a(i, str)) {
                ur1 ur1Var4 = new ur1(ur1Var3);
                ur1Var4.b = this;
                arrayList.add(ur1Var4);
            }
            ur1Var2 = ur1Var3;
        }
        if (!ur1Var.d(i, str)) {
            return;
        }
        int iB = ur1Var.b(i, str) + i;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.i;
            if (i2 >= arrayList2.size()) {
                return;
            }
            md0 md0Var = (md0) arrayList2.get(i2);
            if (md0Var instanceof vr1) {
                ((vr1) md0Var).d(ur1Var, iB, arrayList, ur1Var2);
            }
            i2++;
        }
    }

    @Override // defpackage.jr0
    public final void e(RectF rectF, Matrix matrix, boolean z) {
        Matrix matrix2 = this.d;
        matrix2.set(matrix);
        v14 v14Var = this.l;
        if (v14Var != null) {
            matrix2.preConcat(v14Var.e());
        }
        RectF rectF2 = this.f;
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        ArrayList arrayList = this.i;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            md0 md0Var = (md0) arrayList.get(size);
            if (md0Var instanceof jr0) {
                ((jr0) md0Var).e(rectF2, matrix2, z);
                rectF.union(rectF2);
            }
        }
    }

    public final List f() {
        if (this.k == null) {
            this.k = new ArrayList();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.i;
                if (i >= arrayList.size()) {
                    break;
                }
                md0 md0Var = (md0) arrayList.get(i);
                if (md0Var instanceof yq2) {
                    this.k.add((yq2) md0Var);
                }
                i++;
            }
        }
        return this.k;
    }

    @Override // defpackage.yq2
    public final Path g() {
        Matrix matrix = this.d;
        matrix.reset();
        v14 v14Var = this.l;
        if (v14Var != null) {
            matrix.set(v14Var.e());
        }
        Path path = this.e;
        path.reset();
        if (!this.h) {
            ArrayList arrayList = this.i;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                md0 md0Var = (md0) arrayList.get(size);
                if (md0Var instanceof yq2) {
                    path.addPath(((yq2) md0Var).g(), matrix);
                }
            }
        }
        return path;
    }

    @Override // defpackage.md0
    public final String getName() {
        throw null;
    }

    @Override // defpackage.jr0
    public final void h(Canvas canvas, Matrix matrix, int i, wr0 wr0Var) {
        if (this.h) {
            return;
        }
        Matrix matrix2 = this.d;
        matrix2.set(matrix);
        v14 v14Var = this.l;
        if (v14Var != null) {
            matrix2.preConcat(v14Var.e());
            i = (int) (((((v14Var.p == null ? 100 : ((Integer) r1.e()).intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
        }
        u12 u12Var = this.j;
        boolean z = (u12Var.s && i() && i != 255) || (wr0Var != null && u12Var.t && i());
        int i2 = z ? 255 : i;
        gh2 gh2Var = this.c;
        if (z) {
            RectF rectF = this.b;
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            e(rectF, matrix, true);
            y75 y75Var = this.a;
            y75Var.b = i;
            if (wr0Var != null) {
                if (Color.alpha(wr0Var.d) > 0) {
                    y75Var.c = wr0Var;
                } else {
                    y75Var.c = null;
                }
                wr0Var = null;
            } else {
                y75Var.c = null;
            }
            canvas = gh2Var.e(canvas, rectF, y75Var);
        } else if (wr0Var != null) {
            wr0 wr0Var2 = new wr0(wr0Var);
            wr0Var2.b(i2);
            wr0Var = wr0Var2;
        }
        ArrayList arrayList = this.i;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Object obj = arrayList.get(size);
            if (obj instanceof jr0) {
                ((jr0) obj).h(canvas, matrix2, i2, wr0Var);
            }
        }
        if (z) {
            gh2Var.c();
        }
    }

    public final boolean i() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i >= arrayList.size()) {
                return false;
            }
            if ((arrayList.get(i) instanceof jr0) && (i2 = i2 + 1) >= 2) {
                return true;
            }
            i++;
        }
    }

    public qd0(u12 u12Var, pr prVar, wi3 wi3Var, f12 f12Var) {
        kg kgVar;
        String str = wi3Var.a;
        boolean z = wi3Var.c;
        List list = wi3Var.b;
        ArrayList arrayList = new ArrayList(list.size());
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            md0 md0VarA = ((vd0) list.get(i2)).a(u12Var, f12Var, prVar);
            if (md0VarA != null) {
                arrayList.add(md0VarA);
            }
        }
        while (true) {
            if (i >= list.size()) {
                kgVar = null;
                break;
            }
            vd0 vd0Var = (vd0) list.get(i);
            if (vd0Var instanceof kg) {
                kgVar = (kg) vd0Var;
                break;
            }
            i++;
        }
        this(u12Var, prVar, str, z, arrayList, kgVar);
    }
}
