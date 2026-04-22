package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class me4 extends le4 {
    public me4(ue4 ue4Var, WindowInsets windowInsets) {
        super(ue4Var, windowInsets);
    }

    @Override // defpackage.re4
    public ue4 a() {
        return ue4.g(this.c.consumeDisplayCutout(), null);
    }

    @Override // defpackage.re4
    public qp0 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new qp0(displayCutout);
    }

    @Override // defpackage.ke4, defpackage.re4
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof me4)) {
            return false;
        }
        me4 me4Var = (me4) obj;
        return Objects.equals(this.c, me4Var.c) && Objects.equals(this.g, me4Var.g) && ke4.B(this.h, me4Var.h);
    }

    @Override // defpackage.re4
    public int hashCode() {
        return this.c.hashCode();
    }
}
