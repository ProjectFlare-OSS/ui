package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kn1 {
    public final s83 a;
    public final n34 b;
    public final LinkedHashMap c;
    public final ReentrantLock d;
    public final r5 e;
    public final r5 f;
    public final Object g;

    public kn1(s83 s83Var, HashMap map, HashMap map2, String... strArr) {
        this.a = s83Var;
        n34 n34Var = new n34(s83Var, map, map2, strArr, s83Var.j, new jn1(1, this, kn1.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0, 0));
        this.b = n34Var;
        this.c = new LinkedHashMap();
        this.d = new ReentrantLock();
        this.e = new r5(10, this);
        this.f = new r5(11, this);
        Collections.newSetFromMap(new IdentityHashMap()).getClass();
        this.g = new Object();
        n34Var.j = new b7(5, this);
    }
}
