package defpackage;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tz4 extends uv1 implements DialogInterface.OnCancelListener {
    public volatile boolean b;
    public final AtomicReference c;
    public final i43 d;
    public final mb1 e;
    public final am f;
    public final qb1 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz4(zv1 zv1Var, qb1 qb1Var) {
        super(zv1Var);
        mb1 mb1Var = mb1.d;
        this.c = new AtomicReference(null);
        this.d = new i43(Looper.getMainLooper(), 1);
        this.e = mb1Var;
        this.f = new am(0);
        this.g = qb1Var;
        zv1Var.a("ConnectionlessLifecycleHelper", this);
    }

    @Override // defpackage.uv1
    public final void c(int i, int i2, Intent intent) {
        AtomicReference atomicReference = this.c;
        v05 v05Var = (v05) atomicReference.get();
        qb1 qb1Var = this.g;
        if (i != 1) {
            if (i == 2) {
                int iB = this.e.b(a(), nb1.a);
                if (iB == 0) {
                    atomicReference.set(null);
                    i43 i43Var = qb1Var.n;
                    i43Var.sendMessage(i43Var.obtainMessage(3));
                    return;
                } else {
                    if (v05Var == null) {
                        return;
                    }
                    if (v05Var.b.g == 18 && iB == 18) {
                        return;
                    }
                }
            }
        } else if (i2 == -1) {
            atomicReference.set(null);
            i43 i43Var2 = qb1Var.n;
            i43Var2.sendMessage(i43Var2.obtainMessage(3));
            return;
        } else if (i2 == 0) {
            if (v05Var != null) {
                pb0 pb0Var = new pb0(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, v05Var.b.toString());
                int i3 = v05Var.a;
                atomicReference.set(null);
                qb1Var.g(pb0Var, i3);
                return;
            }
            return;
        }
        if (v05Var != null) {
            pb0 pb0Var2 = v05Var.b;
            int i4 = v05Var.a;
            atomicReference.set(null);
            qb1Var.g(pb0Var2, i4);
        }
    }

    @Override // defpackage.uv1
    public final void d(Bundle bundle) {
        if (bundle != null) {
            this.c.set(bundle.getBoolean("resolving_error", false) ? new v05(new pb0(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution"), null), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // defpackage.uv1
    public final void e() {
        if (this.f.isEmpty()) {
            return;
        }
        this.g.a(this);
    }

    @Override // defpackage.uv1
    public final void f(Bundle bundle) {
        v05 v05Var = (v05) this.c.get();
        if (v05Var == null) {
            return;
        }
        pb0 pb0Var = v05Var.b;
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", v05Var.a);
        bundle.putInt("failed_status", pb0Var.g);
        bundle.putParcelable("failed_resolution", pb0Var.h);
    }

    @Override // defpackage.uv1
    public final void g() {
        this.b = true;
        if (this.f.isEmpty()) {
            return;
        }
        this.g.a(this);
    }

    @Override // defpackage.uv1
    public final void h() {
        this.b = false;
        qb1 qb1Var = this.g;
        qb1Var.getClass();
        synchronized (qb1.r) {
            try {
                if (qb1Var.k == this) {
                    qb1Var.k = null;
                    qb1Var.l.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        pb0 pb0Var = new pb0(13, null, null);
        AtomicReference atomicReference = this.c;
        v05 v05Var = (v05) atomicReference.get();
        int i = v05Var == null ? -1 : v05Var.a;
        atomicReference.set(null);
        this.g.g(pb0Var, i);
    }
}
