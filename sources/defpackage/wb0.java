package defpackage;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wb0 implements lb3, yc2 {
    public final lb3 a;
    public final yc2 b;
    public ye0 c;
    public Throwable d;
    public final vb0 e;

    public wb0(lb3 lb3Var) {
        ad2 ad2VarA = ll0.a();
        lb3Var.getClass();
        this.a = lb3Var;
        this.b = ad2VarA;
        this.e = new vb0(this);
    }

    @Override // defpackage.lb3
    public final boolean I() {
        return this.a.I();
    }

    @Override // defpackage.lb3
    public final rb3 R(String str) {
        str.getClass();
        vb0 vb0Var = this.e;
        if (vb0Var == null) {
            return this.a.R(str);
        }
        Object objH = vb0Var.h(str);
        objH.getClass();
        return new ub0((rb3) objH);
    }

    @Override // defpackage.yc2
    public final Object b(ee0 ee0Var) {
        return this.b.b(ee0Var);
    }

    @Override // defpackage.yc2
    public final void c(Object obj) {
        this.b.c(null);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        vb0 vb0Var = this.e;
        if (vb0Var != null) {
            vb0Var.n(-1);
        }
        this.a.close();
    }

    public final void d(StringBuilder sb) {
        int i;
        if (this.c == null && this.d == null) {
            sb.append("\t\tStatus: Free connection");
            sb.append('\n');
        } else {
            sb.append("\t\tStatus: Acquired connection");
            sb.append('\n');
            ye0 ye0Var = this.c;
            if (ye0Var != null) {
                sb.append("\t\tCoroutine: " + ye0Var);
                sb.append('\n');
            }
            Throwable th = this.d;
            if (th != null) {
                sb.append("\t\tAcquired:");
                sb.append('\n');
                StringWriter stringWriter = new StringWriter();
                PrintWriter printWriter = new PrintWriter(stringWriter);
                th.printStackTrace(printWriter);
                printWriter.flush();
                String string = stringWriter.toString();
                string.getClass();
                Iterator it = l50.M(bs3.Y(string)).iterator();
                while (it.hasNext()) {
                    sb.append("\t\t" + ((String) it.next()));
                    sb.append('\n');
                }
            }
        }
        if (this.e != null) {
            StringBuilder sb2 = new StringBuilder("\t\tPrepared Statement Cache Size: ");
            vb0 vb0Var = this.e;
            synchronized (((m51) vb0Var.g)) {
                i = vb0Var.c;
            }
            sb2.append(i);
            sb.append(sb2.toString());
            sb.append('\n');
        }
    }

    public final String toString() {
        return this.a.toString();
    }
}
