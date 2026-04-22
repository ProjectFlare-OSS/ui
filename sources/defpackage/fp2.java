package defpackage;

import android.content.Context;
import com.tombayley.volumepanel.service.ui.panels.PanelVivo;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fp2 extends ui2 {
    public final /* synthetic */ PanelVivo b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fp2(PanelVivo panelVivo, Context context) {
        super(context);
        this.b = panelVivo;
        context.getClass();
    }

    @Override // defpackage.ui2
    public final void a() {
        this.b.z();
    }

    @Override // defpackage.ui2
    public final void c() {
        PanelVivo panelVivo = this.b;
        int iOrdinal = panelVivo.getPanelPosition().ordinal();
        if (iOrdinal == 0) {
            panelVivo.s(false, true);
            return;
        }
        if (iOrdinal == 1) {
            panelVivo.s(true, true);
        } else {
            if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
                return;
            }
            ki4.a();
        }
    }

    @Override // defpackage.ui2
    public final void d() {
        PanelVivo panelVivo = this.b;
        int iOrdinal = panelVivo.getPanelPosition().ordinal();
        if (iOrdinal == 0) {
            panelVivo.s(true, true);
            return;
        }
        if (iOrdinal == 1) {
            panelVivo.s(false, true);
        } else {
            if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
                return;
            }
            ki4.a();
        }
    }
}
