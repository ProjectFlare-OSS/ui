package defpackage;

import com.tombayley.volumepanel.service.ui.wrappers.WrapperCustom;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qm2 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ WrapperCustom b;

    public /* synthetic */ qm2(WrapperCustom wrapperCustom, int i) {
        this.a = i;
        this.b = wrapperCustom;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        WrapperCustom wrapperCustom = this.b;
        switch (i) {
            case 0:
                wrapperCustom.k();
                break;
            default:
                int i2 = WrapperCustom.M;
                wrapperCustom.k();
                break;
        }
    }
}
