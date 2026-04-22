package defpackage;

import android.app.Application;
import android.app.Dialog;
import android.os.Handler;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o55 {
    public final Application a;
    public final o65 b;
    public final j45 c;
    public final d65 d;
    public final ps3 e;
    public final h85 f;
    public Dialog g;
    public n65 h;
    public final AtomicBoolean i = new AtomicBoolean();
    public final AtomicReference j = new AtomicReference();
    public final AtomicReference k = new AtomicReference();
    public final AtomicReference l = new AtomicReference();
    public boolean m = false;
    public boolean n = false;

    public o55(Application application, o65 o65Var, j45 j45Var, d65 d65Var, ps3 ps3Var, h85 h85Var) {
        this.a = application;
        this.b = o65Var;
        this.c = j45Var;
        this.d = d65Var;
        this.e = ps3Var;
        this.f = h85Var;
    }

    public final void a(z64 z64Var, y64 y64Var) {
        ps3 ps3Var = this.e;
        o65 o65Var = (o65) ((yx5) ps3Var.b).g();
        Handler handler = w85.a;
        rd.K(handler);
        this.h = new n65(o65Var, handler, ((q7) ps3Var.c).g());
        boolean z = this.m;
        h85 h85Var = this.f;
        if (!z) {
            ((Queue) h85Var.j.get()).add(Long.valueOf(System.currentTimeMillis()));
        }
        n65 n65Var = this.h;
        n65Var.setBackgroundColor(0);
        n65Var.getSettings().setJavaScriptEnabled(true);
        n65Var.getSettings().setAllowFileAccess(false);
        n65Var.getSettings().setAllowContentAccess(false);
        n65Var.setWebViewClient(new i65(n65Var));
        int i = 3;
        if (!this.m) {
            h85Var.a((Queue) h85Var.j.get(), 3, 2, null);
        }
        this.j.set(new l55(z64Var, y64Var));
        n65 n65Var2 = this.h;
        d65 d65Var = this.d;
        n65Var2.loadDataWithBaseURL(d65Var.a, d65Var.b, "text/html", "UTF-8", null);
        handler.postDelayed(new wz4(i, this), 10000L);
    }

    public final void b(td5 td5Var) {
        l55 l55Var = (l55) this.j.getAndSet(null);
        if (l55Var == null) {
            return;
        }
        if (!this.m) {
            String message = td5Var.getMessage();
            boolean z = this.n;
            h85 h85Var = this.f;
            if (z) {
                h85Var.a((Queue) h85Var.i.get(), 10, 11, message);
            } else {
                h85Var.a((Queue) h85Var.g.get(), 4, 5, message);
            }
        }
        l55Var.a(td5Var.a());
    }

    public final void c(td5 td5Var) {
        if (this.m) {
            return;
        }
        String message = td5Var == null ? null : td5Var.getMessage();
        boolean z = this.n;
        h85 h85Var = this.f;
        if (z) {
            h85Var.a((Queue) h85Var.i.get(), 10, 11, message);
        } else {
            h85Var.a((Queue) h85Var.h.get(), 6, 7, message);
        }
    }
}
