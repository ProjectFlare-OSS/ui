package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hj3 {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public hj3() {
        d(0.0f, 0.0f, 270.0f, 0.0f);
    }

    public final void a(float f) {
        float f2 = this.e;
        if (f2 == f) {
            return;
        }
        float f3 = ((f - f2) + 360.0f) % 360.0f;
        if (f3 > 180.0f) {
            return;
        }
        float f4 = this.c;
        float f5 = this.d;
        dj3 dj3Var = new dj3(f4, f5, f4, f5);
        dj3Var.f = this.e;
        dj3Var.g = f3;
        this.h.add(new bj3(dj3Var));
        this.e = f;
    }

    public final void b(Matrix matrix, Path path) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((fj3) arrayList.get(i)).a(matrix, path);
        }
    }

    public final void c(float f, float f2) {
        ej3 ej3Var = new ej3();
        ej3Var.b = f;
        ej3Var.c = f2;
        this.g.add(ej3Var);
        cj3 cj3Var = new cj3(ej3Var, this.c, this.d);
        float fB = cj3Var.b() + 270.0f;
        float fB2 = cj3Var.b() + 270.0f;
        a(fB);
        this.h.add(cj3Var);
        this.e = fB2;
        this.c = f;
        this.d = f2;
    }

    public final void d(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = (f3 + f4) % 360.0f;
        this.g.clear();
        this.h.clear();
    }
}
