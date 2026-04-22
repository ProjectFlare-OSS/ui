package defpackage;

import android.content.ActivityNotFoundException;
import android.media.projection.MediaProjectionManager;
import android.util.Log;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.TransparentActivity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n24 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ TransparentActivity b;

    public /* synthetic */ n24(TransparentActivity transparentActivity, int i) {
        this.a = i;
        this.b = transparentActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        TransparentActivity transparentActivity = this.b;
        switch (i) {
            case 0:
                int i2 = TransparentActivity.A;
                rj2.E(transparentActivity, -1);
                break;
            default:
                int i3 = TransparentActivity.A;
                Object systemService = transparentActivity.getSystemService("media_projection");
                systemService.getClass();
                try {
                    transparentActivity.startActivityForResult(((MediaProjectionManager) systemService).createScreenCaptureIntent(), 1);
                } catch (ActivityNotFoundException e) {
                    Log.e("VolumeStyles", "", e);
                    FirebaseCrashlytics.getInstance().recordException(e);
                    q04.c(transparentActivity, R.string.error_message, 0).show();
                }
                break;
        }
    }
}
