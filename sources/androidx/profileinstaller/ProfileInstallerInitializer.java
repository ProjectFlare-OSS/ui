package androidx.profileinstaller;

import android.content.Context;
import android.view.Choreographer;
import defpackage.lk1;
import defpackage.u11;
import defpackage.ug;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements lk1 {
    @Override // defpackage.lk1
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.lk1
    public final Object b(Context context) {
        Choreographer.getInstance().postFrameCallback(new ug(this, context.getApplicationContext()));
        return new u11(20);
    }
}
