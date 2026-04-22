package defpackage;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wm0 {
    public final String a;
    public final wa1 b;

    public wm0(Set set, wa1 wa1Var) {
        this.a = a(set);
        this.b = wa1Var;
    }

    public static String a(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            no noVar = (no) it.next();
            sb.append(noVar.a);
            sb.append('/');
            sb.append(noVar.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }
}
