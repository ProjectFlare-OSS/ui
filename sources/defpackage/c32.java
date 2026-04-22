package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c32 extends e32 implements Iterator, zq1 {
    public final /* synthetic */ int e;

    public c32(f32 f32Var, int i) {
        this.e = i;
        f32Var.getClass();
        this.d = f32Var;
        this.b = -1;
        this.c = f32Var.h;
        f();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.e) {
            case 0:
                b();
                int i = this.a;
                f32 f32Var = (f32) this.d;
                if (i >= f32Var.f) {
                    tk3.h();
                } else {
                    this.a = i + 1;
                    this.b = i;
                    d32 d32Var = new d32(f32Var, i);
                    f();
                }
                break;
            case 1:
                b();
                int i2 = this.a;
                f32 f32Var2 = (f32) this.d;
                if (i2 >= f32Var2.f) {
                    tk3.h();
                } else {
                    this.a = i2 + 1;
                    this.b = i2;
                    Object obj = f32Var2.a[i2];
                    f();
                }
                break;
            default:
                b();
                int i3 = this.a;
                f32 f32Var3 = (f32) this.d;
                if (i3 >= f32Var3.f) {
                    tk3.h();
                } else {
                    this.a = i3 + 1;
                    this.b = i3;
                    Object[] objArr = f32Var3.b;
                    objArr.getClass();
                    Object obj2 = objArr[this.b];
                    f();
                }
                break;
        }
        return null;
    }
}
