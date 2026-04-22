package defpackage;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w20 extends d55 {
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;

    public /* synthetic */ w20(int i, Object obj) {
        this.i = i;
        this.j = obj;
    }

    private final void J(int i) {
    }

    @Override // defpackage.d55
    public final void A(Typeface typeface, boolean z) {
        int i = this.i;
        Object obj = this.j;
        switch (i) {
            case 0:
                Chip chip = (Chip) obj;
                a30 a30Var = chip.e;
                chip.setText(a30Var.M0 ? a30Var.O : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
            default:
                if (!z) {
                    by3 by3Var = (by3) obj;
                    by3Var.e = true;
                    ay3 ay3Var = (ay3) by3Var.f.get();
                    if (ay3Var != null) {
                        ay3Var.a();
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.d55
    public final void z(int i) {
        switch (this.i) {
            case 0:
                break;
            default:
                by3 by3Var = (by3) this.j;
                by3Var.e = true;
                ay3 ay3Var = (ay3) by3Var.f.get();
                if (ay3Var != null) {
                    ay3Var.a();
                }
                break;
        }
    }
}
