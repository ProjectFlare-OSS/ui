package defpackage;

import android.os.Bundle;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d95 implements vk {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d95(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.dl5
    public final void a(String str, String str2, Bundle bundle, long j) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ps3 ps3Var = (ps3) obj;
                if (((HashSet) ps3Var.b).contains(str2)) {
                    Bundle bundle2 = new Bundle();
                    uj1 uj1Var = t65.a;
                    String strH = vk5.H(str2, sg0.j, sg0.h);
                    if (strH != null) {
                        str2 = strH;
                    }
                    bundle2.putString("events", str2);
                    ((kb) ps3Var.c).onMessageTriggered(2, bundle2);
                    break;
                }
                break;
            default:
                if (str != null && !t65.a.contains(str2)) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("name", str2);
                    bundle3.putLong("timestampInMillis", j);
                    bundle3.putBundle("params", bundle);
                    ((kb) ((v15) obj).a).onMessageTriggered(3, bundle3);
                    break;
                }
                break;
        }
    }
}
