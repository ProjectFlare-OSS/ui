package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class td1 extends bf0 implements dn0 {
    public final Handler c;
    public final String d;
    public final boolean e;
    public final td1 f;

    public td1(Handler handler, String str, boolean z) {
        this.c = handler;
        this.d = str;
        this.e = z;
        this.f = z ? this : new td1(handler, str, true);
    }

    @Override // defpackage.dn0
    public final void E(long j, rz rzVar) {
        ma maVar = new ma(14, rzVar, this);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(maVar, j)) {
            rzVar.v(new i(2, this, maVar));
        } else {
            Y(rzVar.e, maVar);
        }
    }

    @Override // defpackage.bf0
    public final void U(ye0 ye0Var, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        Y(ye0Var, runnable);
    }

    @Override // defpackage.bf0
    public final boolean W(ye0 ye0Var) {
        return (this.e && um1.d(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    @Override // defpackage.bf0
    public final bf0 X(int i, String str) {
        z34.j(i);
        return str != null ? new gd2(this, str) : this;
    }

    public final void Y(ye0 ye0Var, Runnable runnable) {
        vl5.k(ye0Var, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        nm0 nm0Var = pp0.a;
        am0.c.U(ye0Var, runnable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof td1)) {
            return false;
        }
        td1 td1Var = (td1) obj;
        return td1Var.c == this.c && td1Var.e == this.e;
    }

    public final int hashCode() {
        return (this.e ? 1231 : 1237) ^ System.identityHashCode(this.c);
    }

    @Override // defpackage.bf0
    public final String toString() {
        td1 td1Var;
        String str;
        nm0 nm0Var = pp0.a;
        td1 td1Var2 = v22.a;
        if (this == td1Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                td1Var = td1Var2.f;
            } catch (UnsupportedOperationException unused) {
                td1Var = null;
            }
            str = this == td1Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.d;
        if (string == null) {
            string = this.c.toString();
        }
        if (!this.e) {
            return string;
        }
        return string + ".immediate";
    }

    @Override // defpackage.dn0
    public final vp0 u(long j, Runnable runnable, ye0 ye0Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(runnable, j)) {
            return new sd1(0, this, runnable);
        }
        Y(ye0Var, runnable);
        return dg2.a;
    }

    public td1(Handler handler) {
        this(handler, null, false);
    }
}
