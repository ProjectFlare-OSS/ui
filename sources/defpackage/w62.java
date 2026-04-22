package defpackage;

import android.content.ComponentName;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w62 {
    public final r62 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final ye2 d;
    public gv e;

    public w62(r62 r62Var, boolean z) {
        this.a = r62Var;
        this.d = r62Var.b;
        this.c = z;
    }

    public final x62 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            x62 x62Var = (x62) obj;
            if (x62Var.b.equals(str)) {
                return x62Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
