package defpackage;

import android.view.View;
import android.view.Window;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class ve4 extends mk5 {
    public final Window j;
    public final gj2 k;

    public ve4(Window window, gj2 gj2Var) {
        this.j = window;
        this.k = gj2Var;
    }

    @Override // defpackage.mk5
    public final void L(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                if (i2 == 1) {
                    s0(4);
                } else if (i2 == 2) {
                    s0(2);
                } else if (i2 == 8) {
                    ((vm2) this.k.a).o();
                }
            }
        }
    }

    @Override // defpackage.mk5
    public final boolean M() {
        return (this.j.getDecorView().getSystemUiVisibility() & UserMetadata.MAX_INTERNAL_KEY_SIZE) != 0;
    }

    @Override // defpackage.mk5
    public final void g0(boolean z) {
        if (!z) {
            t0(UserMetadata.MAX_INTERNAL_KEY_SIZE);
            return;
        }
        Window window = this.j;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        s0(UserMetadata.MAX_INTERNAL_KEY_SIZE);
    }

    @Override // defpackage.mk5
    public final void h0() {
        this.j.getDecorView().setTag(356039078, 2);
        t0(2048);
        s0(4096);
    }

    public final void s0(int i) {
        View decorView = this.j.getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }

    public final void t0(int i) {
        View decorView = this.j.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }
}
