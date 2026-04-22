package defpackage;

import android.hardware.camera2.CameraManager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j14 extends CameraManager.TorchCallback {
    public final /* synthetic */ oe a;

    public j14(oe oeVar) {
        this.a = oeVar;
    }

    @Override // android.hardware.camera2.CameraManager.TorchCallback
    public final void onTorchModeChanged(String str, boolean z) {
        str.getClass();
        oe oeVar = this.a;
        oeVar.a = z;
        Iterator it = ((CopyOnWriteArrayList) oeVar.c).iterator();
        if (it.hasNext()) {
            throw pk4.i(it);
        }
    }

    @Override // android.hardware.camera2.CameraManager.TorchCallback
    public final void onTorchModeUnavailable(String str) {
        str.getClass();
        Iterator it = ((CopyOnWriteArrayList) this.a.c).iterator();
        if (it.hasNext()) {
            throw pk4.i(it);
        }
    }
}
