package ads_mobile_sdk;

import android.content.Context;
import android.view.View;
import defpackage.sw4;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ow2 implements sw4 {
    public final ArrayList a = new ArrayList();

    @Override // defpackage.sw4
    public final synchronized void a(HashMap map, Context context, View view) {
        map.put("vst", new ArrayList(this.a));
        this.a.clear();
    }

    @Override // defpackage.sw4
    public final void b(HashMap map) {
    }

    @Override // defpackage.sw4
    public final void a(HashMap map) {
    }
}
