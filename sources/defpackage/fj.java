package defpackage;

import androidx.appcompat.widget.AppCompatSpinner;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fj extends o61 {
    public final /* synthetic */ mj j;
    public final /* synthetic */ AppCompatSpinner k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj(AppCompatSpinner appCompatSpinner, AppCompatSpinner appCompatSpinner2, mj mjVar) {
        super(appCompatSpinner2);
        this.k = appCompatSpinner;
        this.j = mjVar;
    }

    @Override // defpackage.o61
    public final gl3 b() {
        return this.j;
    }

    @Override // defpackage.o61
    public final boolean c() {
        AppCompatSpinner appCompatSpinner = this.k;
        if (appCompatSpinner.getInternalPopup().a()) {
            return true;
        }
        appCompatSpinner.f.n(appCompatSpinner.getTextDirection(), appCompatSpinner.getTextAlignment());
        return true;
    }
}
