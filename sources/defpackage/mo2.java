package defpackage;

import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mo2 extends ConstraintLayout {
    public us3 q;

    public final us3 getBinding() {
        return this.q;
    }

    public final void setBinding(us3 us3Var) {
        us3Var.getClass();
        this.q = us3Var;
    }

    public final void setRewardedBadgeVisible(boolean z) {
        ((FrameLayout) this.q.c.b).setVisibility(z ? 0 : 8);
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        super.setSelected(z);
        this.q.b.setVisibility(z ? 0 : 4);
    }

    public final void setTitle(String str) {
        str.getClass();
        this.q.d.setText(str);
    }
}
