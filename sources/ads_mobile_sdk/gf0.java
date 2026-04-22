package ads_mobile_sdk;

import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gf0 {
    public final PowerManager a;
    public final KeyguardManager b;

    public gf0(Context context) {
        context.getClass();
        this.a = (PowerManager) context.getSystemService(PowerManager.class);
        this.b = (KeyguardManager) context.getSystemService(KeyguardManager.class);
    }

    public final boolean a(View view, boolean z) {
        view.getClass();
        if (this.a.isInteractive() && view.getVisibility() == 0 && view.isShown() && view.getLocalVisibleRect(new Rect()) && view.getGlobalVisibleRect(new Rect())) {
            return z || !this.b.isKeyguardLocked();
        }
        return false;
    }
}
