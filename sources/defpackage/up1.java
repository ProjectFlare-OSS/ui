package defpackage;

import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class up1 implements jw0 {
    public static final sp1 f;
    public static final sp1 g;
    public final HashMap a;
    public final HashMap b;
    public final rp1 c;
    public boolean d;
    public static final rp1 e = new rp1(0);
    public static final tp1 h = new tp1();

    /* JADX WARN: Type inference failed for: r0v1, types: [sp1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [sp1] */
    static {
        final int i = 0;
        f = new w74() { // from class: sp1
            @Override // defpackage.iw0
            public final void encode(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        ((x74) obj2).b((String) obj);
                        break;
                    default:
                        ((x74) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final int i2 = 1;
        g = new w74() { // from class: sp1
            @Override // defpackage.iw0
            public final void encode(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        ((x74) obj2).b((String) obj);
                        break;
                    default:
                        ((x74) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public up1() {
        HashMap map = new HashMap();
        this.a = map;
        HashMap map2 = new HashMap();
        this.b = map2;
        this.c = e;
        this.d = false;
        map2.put(String.class, f);
        map.remove(String.class);
        map2.put(Boolean.class, g);
        map.remove(Boolean.class);
        map2.put(Date.class, h);
        map.remove(Date.class);
    }

    @Override // defpackage.jw0
    public final jw0 a(Class cls, ug2 ug2Var) {
        this.a.put(cls, ug2Var);
        this.b.remove(cls);
        return this;
    }
}
