package defpackage;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sv0 extends vl5 {
    public final rv0 h;

    public sv0(TextView textView) {
        this.h = new rv0(textView);
    }

    @Override // defpackage.vl5
    public final boolean A() {
        return this.h.j;
    }

    @Override // defpackage.vl5
    public final void D(boolean z) {
        if (cv0.c()) {
            this.h.D(z);
        }
    }

    @Override // defpackage.vl5
    public final void E(boolean z) {
        boolean zC = cv0.c();
        rv0 rv0Var = this.h;
        if (zC) {
            rv0Var.E(z);
        } else {
            rv0Var.j = z;
        }
    }

    @Override // defpackage.vl5
    public final TransformationMethod H(TransformationMethod transformationMethod) {
        return !cv0.c() ? transformationMethod : this.h.H(transformationMethod);
    }

    @Override // defpackage.vl5
    public final InputFilter[] r(InputFilter[] inputFilterArr) {
        return !cv0.c() ? inputFilterArr : this.h.r(inputFilterArr);
    }
}
