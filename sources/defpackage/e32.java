package defpackage;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e32 {
    public int a;
    public int b;
    public int c;
    public Object d;

    public e32() {
        if (p14.b == null) {
            p14.b = new p14(2);
        }
    }

    public int a(int i) {
        if (i < this.c) {
            return ((ByteBuffer) this.d).getShort(this.b + i);
        }
        return 0;
    }

    public void b() {
        if (((f32) this.d).h == this.c) {
            return;
        }
        y2.c();
    }

    public abstract Object c(View view);

    public abstract void d(View view, Object obj);

    public void f() {
        while (true) {
            int i = this.a;
            f32 f32Var = (f32) this.d;
            if (i >= f32Var.f || f32Var.c[i] >= 0) {
                return;
            } else {
                this.a = i + 1;
            }
        }
    }

    public void g(View view, Object obj) {
        Object tag;
        if (Build.VERSION.SDK_INT >= this.b) {
            d(view, obj);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.b) {
            tag = c(view);
        } else {
            tag = view.getTag(this.a);
            if (!((Class) this.d).isInstance(tag)) {
                tag = null;
            }
        }
        if (h(tag, obj)) {
            View.AccessibilityDelegate accessibilityDelegateE = s94.e(view);
            d3 d3Var = accessibilityDelegateE != null ? accessibilityDelegateE instanceof c3 ? ((c3) accessibilityDelegateE).a : new d3(accessibilityDelegateE) : null;
            if (d3Var == null) {
                d3Var = new d3();
            }
            s94.n(view, d3Var);
            view.setTag(this.a, obj);
            s94.i(view, this.c);
        }
    }

    public abstract boolean h(Object obj, Object obj2);

    public boolean hasNext() {
        return this.a < ((f32) this.d).f;
    }

    public void remove() {
        f32 f32Var = (f32) this.d;
        b();
        if (this.b == -1) {
            xw.p("Call next() before removing element from the iterator.");
            return;
        }
        f32Var.c();
        f32Var.l(this.b);
        this.b = -1;
        this.c = f32Var.h;
    }
}
