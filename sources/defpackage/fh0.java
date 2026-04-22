package defpackage;

import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fh0 extends sw0 {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fh0(rw0 rw0Var, int i) {
        super(rw0Var);
        this.e = i;
    }

    @Override // defpackage.sw0
    public void q() {
        switch (this.e) {
            case 0:
                rw0 rw0Var = this.b;
                rw0Var.o = null;
                CheckableImageButton checkableImageButton = rw0Var.g;
                checkableImageButton.setOnLongClickListener(null);
                ll0.M(checkableImageButton, null);
                break;
        }
    }
}
