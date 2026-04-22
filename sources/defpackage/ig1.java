package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ig1 implements tx0 {
    public final sh2 a;
    public final t13 b;
    public final px c;
    public final ox d;
    public int e;
    public final r20 f;
    public ge1 g;

    public ig1(sh2 sh2Var, t13 t13Var, m13 m13Var, l13 l13Var) {
        m13Var.getClass();
        l13Var.getClass();
        this.a = sh2Var;
        this.b = t13Var;
        this.c = m13Var;
        this.d = l13Var;
        this.f = new r20(m13Var);
    }

    @Override // defpackage.tx0
    public final ap3 a(a73 a73Var) {
        if (!dh1.a(a73Var)) {
            return i(0L);
        }
        if ("chunked".equalsIgnoreCase(a73.b(a73Var, "Transfer-Encoding"))) {
            ih1 ih1Var = a73Var.a.a;
            if (this.e == 4) {
                this.e = 5;
                return new eg1(this, ih1Var);
            }
            m23.i(this.e, "state: ");
            return null;
        }
        long jI = k74.i(a73Var);
        if (jI != -1) {
            return i(jI);
        }
        if (this.e != 4) {
            m23.i(this.e, "state: ");
            return null;
        }
        this.e = 5;
        this.b.k();
        return new hg1(this);
    }

    @Override // defpackage.tx0
    public final void b() {
        this.d.flush();
    }

    @Override // defpackage.tx0
    public final dm3 c(s53 s53Var, long j) {
        s53Var.getClass();
        if ("chunked".equalsIgnoreCase(s53Var.c.a("Transfer-Encoding"))) {
            if (this.e == 1) {
                this.e = 2;
                return new dg1(this);
            }
            m23.i(this.e, "state: ");
            return null;
        }
        if (j == -1) {
            xw.p("Cannot stream a request body without chunked encoding or a known content length!");
            return null;
        }
        if (this.e == 1) {
            this.e = 2;
            return new gg1(this);
        }
        m23.i(this.e, "state: ");
        return null;
    }

    @Override // defpackage.tx0
    public final void cancel() {
        Socket socket = this.b.c;
        if (socket != null) {
            k74.d(socket);
        }
    }

    @Override // defpackage.tx0
    public final long d(a73 a73Var) {
        if (!dh1.a(a73Var)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(a73.b(a73Var, "Transfer-Encoding"))) {
            return -1L;
        }
        return k74.i(a73Var);
    }

    @Override // defpackage.tx0
    public final y63 e(boolean z) {
        r20 r20Var = this.f;
        int i = this.e;
        if (i != 1 && i != 2 && i != 3) {
            m23.i(this.e, "state: ");
            return null;
        }
        try {
            String strS = ((px) r20Var.c).s(r20Var.b);
            r20Var.b -= (long) strS.length();
            ve veVarF = rx.F(strS);
            int i2 = veVarF.b;
            y63 y63Var = new y63();
            y63Var.b = (wy2) veVarF.c;
            y63Var.c = i2;
            y63Var.d = (String) veVarF.d;
            y63Var.f = r20Var.g().c();
            if (z && i2 == 100) {
                return null;
            }
            if (i2 == 100) {
                this.e = 3;
                return y63Var;
            }
            if (102 > i2 || i2 >= 200) {
                this.e = 4;
                return y63Var;
            }
            this.e = 3;
            return y63Var;
        } catch (EOFException e) {
            throw new IOException("unexpected end of stream on ".concat(this.b.b.a.h.f()), e);
        }
    }

    @Override // defpackage.tx0
    public final t13 f() {
        return this.b;
    }

    @Override // defpackage.tx0
    public final void g(s53 s53Var) {
        s53Var.getClass();
        Proxy.Type type = this.b.b.b.type();
        type.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(s53Var.b);
        sb.append(' ');
        ih1 ih1Var = s53Var.a;
        if (ih1Var.j || type != Proxy.Type.HTTP) {
            String strB = ih1Var.b();
            String strD = ih1Var.d();
            if (strD != null) {
                strB = strB + '?' + strD;
            }
            sb.append(strB);
        } else {
            sb.append(ih1Var);
        }
        sb.append(" HTTP/1.1");
        j(s53Var.c, sb.toString());
    }

    @Override // defpackage.tx0
    public final void h() {
        this.d.flush();
    }

    public final fg1 i(long j) {
        if (this.e == 4) {
            this.e = 5;
            return new fg1(this, j);
        }
        m23.i(this.e, "state: ");
        return null;
    }

    public final void j(ge1 ge1Var, String str) {
        if (this.e != 0) {
            m23.i(this.e, "state: ");
            return;
        }
        ox oxVar = this.d;
        oxVar.x(str).x("\r\n");
        int size = ge1Var.size();
        for (int i = 0; i < size; i++) {
            oxVar.x(ge1Var.b(i)).x(": ").x(ge1Var.d(i)).x("\r\n");
        }
        oxVar.x("\r\n");
        this.e = 1;
    }
}
