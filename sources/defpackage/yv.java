package defpackage;

import android.widget.CompoundButton;
import com.google.android.material.chip.Chip;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yv implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yv(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                x43 x43Var = (x43) obj;
                compoundButton.getClass();
                if (z) {
                    ((Chip) x43Var.f).setChecked(false);
                }
                break;
            case 1:
                x43 x43Var2 = (x43) obj;
                compoundButton.getClass();
                if (z) {
                    ((Chip) x43Var2.j).setChecked(false);
                }
                break;
            default:
                Chip chip = (Chip) obj;
                d52 d52Var = chip.j;
                if (d52Var != null) {
                    j20 j20Var = (j20) ((wa1) d52Var).b;
                    if (!z ? j20Var.e(chip, j20Var.c) : j20Var.a(chip)) {
                        j20Var.d();
                    }
                }
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.i;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z);
                }
                break;
        }
    }
}
