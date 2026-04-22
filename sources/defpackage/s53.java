package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class s53 {
    public final ih1 a;
    public final String b;
    public final ge1 c;
    public final v53 d;
    public final Map e;
    public oy f;

    public s53(ih1 ih1Var, String str, ge1 ge1Var, v53 v53Var, Map map) {
        ih1Var.getClass();
        str.getClass();
        this.a = ih1Var;
        this.b = str;
        this.c = ge1Var;
        this.d = v53Var;
        this.e = map;
    }

    public final r53 a() {
        r53 r53Var = new r53();
        r53Var.e = new LinkedHashMap();
        r53Var.a = this.a;
        r53Var.b = this.b;
        r53Var.d = this.d;
        Map map = this.e;
        r53Var.e = map.isEmpty() ? new LinkedHashMap() : new LinkedHashMap(map);
        r53Var.c = this.c.c();
        return r53Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.b);
        sb.append(", url=");
        sb.append(this.a);
        ge1 ge1Var = this.c;
        if (ge1Var.size() != 0) {
            sb.append(", headers=[");
            Iterator it = ge1Var.iterator();
            int i = 0;
            while (true) {
                p1 p1Var = (p1) it;
                if (!p1Var.hasNext()) {
                    sb.append(']');
                    break;
                }
                Object next = p1Var.next();
                int i2 = i + 1;
                if (i < 0) {
                    ei4.A();
                    throw null;
                }
                gm2 gm2Var = (gm2) next;
                String str = (String) gm2Var.a;
                String str2 = (String) gm2Var.b;
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                sb.append(str2);
                i = i2;
            }
        }
        Map map = this.e;
        if (!map.isEmpty()) {
            sb.append(", tags=");
            sb.append(map);
        }
        sb.append('}');
        return sb.toString();
    }
}
