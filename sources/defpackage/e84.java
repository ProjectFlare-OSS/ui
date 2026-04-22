package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e84 extends f84 {
    public final Matrix a;
    public final ArrayList b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public final Matrix j;
    public String k;

    public e84(e84 e84Var, xl xlVar) {
        g84 c84Var;
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        Matrix matrix = new Matrix();
        this.j = matrix;
        this.k = null;
        this.c = e84Var.c;
        this.d = e84Var.d;
        this.e = e84Var.e;
        this.f = e84Var.f;
        this.g = e84Var.g;
        this.h = e84Var.h;
        this.i = e84Var.i;
        String str = e84Var.k;
        this.k = str;
        if (str != null) {
            xlVar.put(str, this);
        }
        matrix.set(e84Var.j);
        ArrayList arrayList = e84Var.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof e84) {
                this.b.add(new e84((e84) obj, xlVar));
            } else {
                if (obj instanceof d84) {
                    d84 d84Var = (d84) obj;
                    d84 d84Var2 = new d84(d84Var);
                    d84Var2.e = 0.0f;
                    d84Var2.g = 1.0f;
                    d84Var2.h = 1.0f;
                    d84Var2.i = 0.0f;
                    d84Var2.j = 1.0f;
                    d84Var2.k = 0.0f;
                    d84Var2.l = Paint.Cap.BUTT;
                    d84Var2.m = Paint.Join.MITER;
                    d84Var2.n = 4.0f;
                    d84Var2.d = d84Var.d;
                    d84Var2.e = d84Var.e;
                    d84Var2.g = d84Var.g;
                    d84Var2.f = d84Var.f;
                    d84Var2.c = d84Var.c;
                    d84Var2.h = d84Var.h;
                    d84Var2.i = d84Var.i;
                    d84Var2.j = d84Var.j;
                    d84Var2.k = d84Var.k;
                    d84Var2.l = d84Var.l;
                    d84Var2.m = d84Var.m;
                    d84Var2.n = d84Var.n;
                    c84Var = d84Var2;
                } else {
                    if (!(obj instanceof c84)) {
                        xw.p("Unknown object in the tree!");
                        throw null;
                    }
                    c84Var = new c84((c84) obj);
                }
                this.b.add(c84Var);
                Object obj2 = c84Var.b;
                if (obj2 != null) {
                    xlVar.put(obj2, c84Var);
                }
            }
        }
    }

    @Override // defpackage.f84
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((f84) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // defpackage.f84
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean zB = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return zB;
            }
            zB |= ((f84) arrayList.get(i)).b(iArr);
            i++;
        }
    }

    public final void c() {
        Matrix matrix = this.j;
        matrix.reset();
        matrix.postTranslate(-this.d, -this.e);
        matrix.postScale(this.f, this.g);
        matrix.postRotate(this.c, 0.0f, 0.0f);
        matrix.postTranslate(this.h + this.d, this.i + this.e);
    }

    public String getGroupName() {
        return this.k;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.d;
    }

    public float getPivotY() {
        return this.e;
    }

    public float getRotation() {
        return this.c;
    }

    public float getScaleX() {
        return this.f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.h;
    }

    public float getTranslateY() {
        return this.i;
    }

    public void setPivotX(float f) {
        if (f != this.d) {
            this.d = f;
            c();
        }
    }

    public void setPivotY(float f) {
        if (f != this.e) {
            this.e = f;
            c();
        }
    }

    public void setRotation(float f) {
        if (f != this.c) {
            this.c = f;
            c();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f) {
            this.f = f;
            c();
        }
    }

    public void setScaleY(float f) {
        if (f != this.g) {
            this.g = f;
            c();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.h) {
            this.h = f;
            c();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.i) {
            this.i = f;
            c();
        }
    }

    public e84() {
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = new Matrix();
        this.k = null;
    }
}
