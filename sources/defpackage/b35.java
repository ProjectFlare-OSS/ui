package defpackage;

import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b35 implements si2, oi2, ji2 {
    public final Object a = new Object();
    public final int b;
    public final ey5 c;
    public int d;
    public int e;
    public int f;
    public Exception g;
    public boolean h;

    public b35(int i, ey5 ey5Var) {
        this.b = i;
        this.c = ey5Var;
    }

    public final void a() {
        int i = this.d;
        int i2 = this.e;
        int i3 = i + i2 + this.f;
        int i4 = this.b;
        if (i3 == i4) {
            Exception exc = this.g;
            ey5 ey5Var = this.c;
            if (exc == null) {
                if (this.h) {
                    ey5Var.p();
                    return;
                } else {
                    ey5Var.m(null);
                    return;
                }
            }
            int length = String.valueOf(i2).length();
            StringBuilder sb = new StringBuilder(String.valueOf(i4).length() + length + 8 + 24);
            sb.append(i2);
            sb.append(" out of ");
            sb.append(i4);
            sb.append(" underlying tasks failed");
            ey5Var.o(new ExecutionException(sb.toString(), this.g));
        }
    }

    @Override // defpackage.ji2
    public final void b() {
        synchronized (this.a) {
            this.f++;
            this.h = true;
            a();
        }
    }

    @Override // defpackage.oi2
    public final void c(Exception exc) {
        synchronized (this.a) {
            this.e++;
            this.g = exc;
            a();
        }
    }

    @Override // defpackage.si2
    public final void onSuccess(Object obj) {
        synchronized (this.a) {
            this.d++;
            a();
        }
    }
}
