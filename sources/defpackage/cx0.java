package defpackage;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cx0 {
    public HashMap a;
    public HashMap b;

    public cx0(bx2 bx2Var) {
        this.a = new HashMap(bx2Var.a);
        this.b = new HashMap(bx2Var.b);
    }

    public void a(Enum r2, Object obj) {
        this.a.put(r2, obj);
        this.b.put(obj, r2);
    }

    public dx0 b() {
        return new dx0(Collections.unmodifiableMap(this.a), Collections.unmodifiableMap(this.b));
    }

    public void c(y7 y7Var) throws GeneralSecurityException {
        Object obj;
        HashMap map = this.b;
        switch (y7Var.a) {
            case 0:
                obj = t7.class;
                break;
            case 1:
                obj = f30.class;
                break;
            case 2:
                obj = uw2.class;
                break;
            case 3:
                obj = bz2.class;
                break;
            default:
                obj = cz2.class;
                break;
        }
        if (!map.containsKey(obj)) {
            map.put(obj, y7Var);
            return;
        }
        y7 y7Var2 = (y7) map.get(obj);
        if (y7Var2.equals(y7Var) && y7Var.equals(y7Var2)) {
            return;
        }
        ms1.l(obj, "Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type");
    }
}
