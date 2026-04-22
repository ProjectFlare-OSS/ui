package defpackage;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class ye4 extends mk5 {
    public final WindowInsetsController j;
    public final gj2 k;
    public final Window l;

    public ye4(Window window, gj2 gj2Var) {
        this.j = window.getInsetsController();
        this.k = gj2Var;
        this.l = window;
    }

    @Override // defpackage.mk5
    public final void L(int i) {
        if ((i & 8) != 0) {
            ((vm2) this.k.a).o();
        }
        this.j.hide(i & (-9));
    }

    @Override // defpackage.mk5
    public boolean M() {
        this.j.setSystemBarsAppearance(0, 0);
        return (this.j.getSystemBarsAppearance() & 8) != 0;
    }

    @Override // defpackage.mk5
    public final void f0(boolean z) {
        Window window = this.l;
        if (z) {
            if (window != null) {
                s0(16);
            }
            this.j.setSystemBarsAppearance(16, 16);
        } else {
            if (window != null) {
                t0(16);
            }
            this.j.setSystemBarsAppearance(0, 16);
        }
    }

    @Override // defpackage.mk5
    public final void g0(boolean z) {
        Window window = this.l;
        if (z) {
            if (window != null) {
                s0(UserMetadata.MAX_INTERNAL_KEY_SIZE);
            }
            this.j.setSystemBarsAppearance(8, 8);
        } else {
            if (window != null) {
                t0(UserMetadata.MAX_INTERNAL_KEY_SIZE);
            }
            this.j.setSystemBarsAppearance(0, 8);
        }
    }

    @Override // defpackage.mk5
    public void h0() {
        Window window = this.l;
        if (window == null) {
            this.j.setSystemBarsBehavior(2);
            return;
        }
        window.getDecorView().setTag(356039078, 2);
        t0(2048);
        s0(4096);
    }

    public final void s0(int i) {
        View decorView = this.l.getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }

    public final void t0(int i) {
        View decorView = this.l.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }
}
