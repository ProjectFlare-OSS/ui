package defpackage;

import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lp2 extends ll0 {
    public final /* synthetic */ int e;
    public final Method f;
    public final int g;
    public final boolean h;

    public /* synthetic */ lp2(Method method, int i, boolean z, int i2) {
        this.e = i2;
        this.f = method;
        this.g = i;
        this.h = z;
    }

    @Override // defpackage.ll0
    public final void d(y53 y53Var, Object obj) {
        int i = this.e;
        boolean z = this.h;
        Method method = this.f;
        int i2 = this.g;
        switch (i) {
            case 0:
                Map map = (Map) obj;
                if (map == null) {
                    throw qg0.H(method, i2, "Field map was null.", new Object[0]);
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str == null) {
                        throw qg0.H(method, i2, "Field map contained null key.", new Object[0]);
                    }
                    Object value = entry.getValue();
                    if (value == null) {
                        throw qg0.H(method, i2, s82.q("Field map contained null value for key '", str, "'."), new Object[0]);
                    }
                    String string = value.toString();
                    if (string == null) {
                        throw qg0.H(method, i2, "Field map value '" + value + "' converted to null by " + tx.class.getName() + " for key '" + str + "'.", new Object[0]);
                    }
                    y53Var.a(str, string, z);
                }
                return;
            case 1:
                Map map2 = (Map) obj;
                if (map2 == null) {
                    throw qg0.H(method, i2, "Header map was null.", new Object[0]);
                }
                for (Map.Entry entry2 : map2.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    if (str2 == null) {
                        throw qg0.H(method, i2, "Header map contained null key.", new Object[0]);
                    }
                    Object value2 = entry2.getValue();
                    if (value2 == null) {
                        throw qg0.H(method, i2, s82.q("Header map contained null value for key '", str2, "'."), new Object[0]);
                    }
                    y53Var.b(str2, value2.toString(), z);
                }
                return;
            default:
                Map map3 = (Map) obj;
                if (map3 == null) {
                    throw qg0.H(method, i2, "Query map was null", new Object[0]);
                }
                for (Map.Entry entry3 : map3.entrySet()) {
                    String str3 = (String) entry3.getKey();
                    if (str3 == null) {
                        throw qg0.H(method, i2, "Query map contained null key.", new Object[0]);
                    }
                    Object value3 = entry3.getValue();
                    if (value3 == null) {
                        throw qg0.H(method, i2, s82.q("Query map contained null value for key '", str3, "'."), new Object[0]);
                    }
                    String string2 = value3.toString();
                    if (string2 == null) {
                        throw qg0.H(method, i2, "Query map value '" + value3 + "' converted to null by " + tx.class.getName() + " for key '" + str3 + "'.", new Object[0]);
                    }
                    y53Var.d(str3, string2, z);
                }
                return;
        }
    }
}
