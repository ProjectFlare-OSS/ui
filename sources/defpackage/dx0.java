package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dx0 {
    public final Map a;
    public final Map b;

    public dx0() {
        this.a = Collections.synchronizedMap(new WeakHashMap());
        this.b = Collections.synchronizedMap(new WeakHashMap());
    }

    public static cx0 a() {
        cx0 cx0Var = new cx0();
        cx0Var.a = new HashMap();
        cx0Var.b = new HashMap();
        return cx0Var;
    }

    public Object b(Enum r1) throws GeneralSecurityException {
        Object obj = this.a.get(r1);
        if (obj != null) {
            return obj;
        }
        ms1.l(r1, "Unable to convert proto enum: ");
        return null;
    }

    public Enum c(Object obj) throws GeneralSecurityException {
        Enum r0 = (Enum) this.b.get(obj);
        if (r0 != null) {
            return r0;
        }
        ms1.l(obj, "Unable to convert object enum: ");
        return null;
    }

    public void d(boolean z, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (this.a) {
            map = new HashMap(this.a);
        }
        synchronized (this.b) {
            map2 = new HashMap(this.b);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).W(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((hx3) entry2.getKey()).b(new kh(status));
            }
        }
    }

    public dx0(Map map, Map map2) {
        this.a = map;
        this.b = map2;
    }
}
