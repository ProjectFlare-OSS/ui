package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zf4 {
    public static final String f = g02.g("WorkContinuationImpl");
    public final ig4 a;
    public final List b;
    public final ArrayList c;
    public final ArrayList d = new ArrayList();
    public boolean e;

    public zf4(ig4 ig4Var, List list) {
        this.a = ig4Var;
        this.b = list;
        this.c = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            String string = ((zi2) list.get(i)).a.toString();
            this.c.add(string);
            this.d.add(string);
        }
    }

    public static HashSet a(zf4 zf4Var) {
        HashSet hashSet = new HashSet();
        zf4Var.getClass();
        return hashSet;
    }
}
