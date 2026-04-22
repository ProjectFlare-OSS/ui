package defpackage;

import android.view.ViewGroup;
import com.tombayley.volumepanel.app.ui.premium.FrameLayoutOverlay;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ql2 {
    public boolean a = false;
    public ViewGroup b;
    public final rl2 c;

    public ql2(FrameLayoutOverlay frameLayoutOverlay, rl2 rl2Var) {
        this.b = frameLayoutOverlay;
        this.c = rl2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ql2)) {
            return false;
        }
        ql2 ql2Var = (ql2) obj;
        return this.a == ql2Var.a && um1.d(this.b, ql2Var.b) && this.c == ql2Var.c;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        ViewGroup viewGroup = this.b;
        return this.c.hashCode() + ((iHashCode + (viewGroup == null ? 0 : viewGroup.hashCode())) * 31);
    }

    public final String toString() {
        return "OverlayData(isLocked=" + this.a + ", rootView=" + this.b + ", overlayType=" + this.c + ")";
    }
}
