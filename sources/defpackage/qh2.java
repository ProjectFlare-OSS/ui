package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qh2 implements vy {
    public final g63 a;
    public final Object b;
    public final Object[] c;
    public final sh2 d;
    public final je0 e;
    public volatile boolean f;
    public q13 g;
    public Throwable h;
    public boolean i;

    public qh2(g63 g63Var, Object obj, Object[] objArr, sh2 sh2Var, je0 je0Var) {
        this.a = g63Var;
        this.b = obj;
        this.c = objArr;
        this.d = sh2Var;
        this.e = je0Var;
    }

    public final q13 a() {
        hh1 hh1Var;
        ih1 ih1VarB;
        g63 g63Var = this.a;
        ll0[] ll0VarArr = g63Var.j;
        Object[] objArr = this.c;
        int length = objArr.length;
        if (length != ll0VarArr.length) {
            xw.l(pk4.n(pk4.r(length, "Argument count (", ") doesn't match expected count ("), ll0VarArr.length, ")"));
            return null;
        }
        y53 y53Var = new y53(g63Var.c, g63Var.b, g63Var.d, g63Var.e, g63Var.f, g63Var.g, g63Var.h, g63Var.i);
        if (g63Var.k) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(objArr[i]);
            ll0VarArr[i].d(y53Var, objArr[i]);
        }
        hh1 hh1Var2 = y53Var.d;
        if (hh1Var2 != null) {
            ih1VarB = hh1Var2.b();
        } else {
            String str = y53Var.c;
            ih1 ih1Var = y53Var.b;
            ih1Var.getClass();
            str.getClass();
            try {
                hh1Var = new hh1(0);
                hh1Var.e(ih1Var, str);
            } catch (IllegalArgumentException unused) {
                hh1Var = null;
            }
            ih1VarB = hh1Var != null ? hh1Var.b() : null;
            if (ih1VarB == null) {
                StringBuilder sb = new StringBuilder("Malformed URL. Base: ");
                sb.append(ih1Var);
                tk3.n(sb, ", Relative: ", y53Var.c);
                return null;
            }
        }
        v53 t53Var = y53Var.k;
        if (t53Var == null) {
            xg0 xg0Var = y53Var.j;
            if (xg0Var != null) {
                t53Var = new j61((ArrayList) xg0Var.b, (ArrayList) xg0Var.c);
            } else {
                bk1 bk1Var = y53Var.i;
                if (bk1Var != null) {
                    ArrayList arrayList2 = (ArrayList) bk1Var.d;
                    if (arrayList2.isEmpty()) {
                        xw.p("Multipart body must have at least one part.");
                        return null;
                    }
                    t53Var = new ob2((ly) bk1Var.b, (e72) bk1Var.c, k74.v(arrayList2));
                } else if (y53Var.h) {
                    k74.b(0L, 0L, 0L);
                    t53Var = new u53(0, new byte[0]);
                }
            }
        }
        e72 e72Var = y53Var.g;
        te2 te2Var = y53Var.f;
        if (e72Var != null) {
            if (t53Var != null) {
                t53Var = new t53(t53Var, e72Var);
            } else {
                te2Var.c("Content-Type", e72Var.a);
            }
        }
        r53 r53Var = y53Var.e;
        r53Var.getClass();
        r53Var.a = ih1VarB;
        r53Var.c = te2Var.q().c();
        r53Var.c(y53Var.a, t53Var);
        r53Var.d(ln1.class, new ln1(this.b, g63Var.a, arrayList));
        s53 s53VarA = r53Var.a();
        sh2 sh2Var = this.d;
        sh2Var.getClass();
        return new q13(sh2Var, s53VarA);
    }

    @Override // defpackage.vy
    public final void b(bz bzVar) {
        q13 q13Var;
        Throwable th;
        synchronized (this) {
            try {
                if (this.i) {
                    throw new IllegalStateException("Already executed.");
                }
                this.i = true;
                q13Var = this.g;
                th = this.h;
                if (q13Var == null && th == null) {
                    try {
                        q13 q13VarA = a();
                        this.g = q13VarA;
                        q13Var = q13VarA;
                    } catch (Throwable th2) {
                        th = th2;
                        qg0.N(th);
                        this.h = th;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (th != null) {
            bzVar.p(this, th);
            return;
        }
        if (this.f) {
            q13Var.cancel();
        }
        q13Var.f(new l92(6, this, bzVar, false));
    }

    public final wy c() throws IOException {
        q13 q13Var = this.g;
        if (q13Var != null) {
            return q13Var;
        }
        Throwable th = this.h;
        if (th != null) {
            if (th instanceof IOException) {
                throw ((IOException) th);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            q13 q13VarA = a();
            this.g = q13VarA;
            return q13VarA;
        } catch (IOException | Error | RuntimeException e) {
            qg0.N(e);
            this.h = e;
            throw e;
        }
    }

    @Override // defpackage.vy
    public final void cancel() {
        q13 q13Var;
        this.f = true;
        synchronized (this) {
            q13Var = this.g;
        }
        if (q13Var != null) {
            q13Var.cancel();
        }
    }

    @Override // defpackage.vy
    /* JADX INFO: renamed from: clone */
    public final vy mo23clone() {
        return new qh2(this.a, this.b, this.c, this.d, this.e);
    }

    @Override // defpackage.vy
    public final boolean d() {
        boolean z = true;
        if (this.f) {
            return true;
        }
        synchronized (this) {
            try {
                q13 q13Var = this.g;
                if (q13Var == null || !q13Var.m) {
                    z = false;
                }
            } finally {
            }
        }
        return z;
    }

    public final z63 e(a73 a73Var) throws IOException {
        c73 c73Var = a73Var.g;
        y63 y63VarD = a73Var.d();
        y63VarD.g = new ph2(c73Var.e(), c73Var.d());
        a73 a73VarA = y63VarD.a();
        int i = a73VarA.d;
        if (i < 200 || i >= 300) {
            try {
                c73Var.h().F(new ex());
                c73Var.e();
                c73Var.d();
                if (a73VarA.c()) {
                    throw new IllegalArgumentException("rawResponse should not be successful response");
                }
                return new z63(a73VarA, null);
            } finally {
                c73Var.close();
            }
        }
        if (i == 204 || i == 205) {
            c73Var.close();
            if (a73VarA.c()) {
                return new z63(a73VarA, null);
            }
            xw.l("rawResponse must be successful response");
            return null;
        }
        oh2 oh2Var = new oh2(c73Var);
        try {
            Object objI = this.e.i(oh2Var);
            if (a73VarA.c()) {
                return new z63(a73VarA, objI);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        } catch (RuntimeException e) {
            IOException iOException = oh2Var.d;
            if (iOException == null) {
                throw e;
            }
            throw iOException;
        }
    }

    @Override // defpackage.vy
    public final synchronized s53 p() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return ((q13) c()).b;
    }

    public final Object clone() {
        return new qh2(this.a, this.b, this.c, this.d, this.e);
    }
}
