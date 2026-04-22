package ads_mobile_sdk;

import android.content.Context;
import android.hardware.display.DisplayManager;
import defpackage.zi4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class df0 implements zi4 {
    public final Context a;

    public df0(Context context) {
        context.getClass();
        this.a = context;
    }

    @Override // defpackage.zi4
    public final oq0 a() {
        return oq0.DISPLAY_COUNT;
    }

    @Override // defpackage.zi4
    public final Object c(defpackage.ee0 ee0Var) {
        DisplayManager displayManager = (DisplayManager) this.a.getSystemService(DisplayManager.class);
        return displayManager != null ? new op0(new cf0(displayManager.getDisplays().length)) : new mp0("Unable to get display service", h61.INTERNAL_ERROR);
    }
}
