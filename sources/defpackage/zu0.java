package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.a;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zu0 {
    public int a;
    public final Object b;
    public final Object c;

    public zu0(a aVar) {
        this.a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.b = aVar;
    }

    public static zu0 b(a aVar, int i) {
        if (i == 0) {
            return new il2(aVar, 0);
        }
        int i2 = 1;
        if (i == 1) {
            return new il2(aVar, i2);
        }
        xw.l("invalid orientation");
        return null;
    }

    public abstract void a(lb3 lb3Var);

    public abstract void c(lb3 lb3Var);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public int o() {
        if (Integer.MIN_VALUE == this.a) {
            return 0;
        }
        return n() - this.a;
    }

    public abstract int p(View view);

    public abstract int q(View view);

    public abstract void r(int i);

    public abstract void s(lb3 lb3Var);

    public abstract void t(lb3 lb3Var);

    public abstract void u(lb3 lb3Var);

    public abstract void v(lb3 lb3Var);

    public abstract v83 w(lb3 lb3Var);

    public zu0(int i, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public zu0(bv0 bv0Var) {
        this.a = 0;
        this.c = new vl0();
        this.b = bv0Var;
    }
}
