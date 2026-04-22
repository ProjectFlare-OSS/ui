package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c80 {
    public final String a;
    public final Set b;
    public final Set c;
    public final int d;
    public final int e;
    public final t80 f;
    public final Set g;

    public c80(String str, Set set, Set set2, int i, int i2, t80 t80Var, Set set3) {
        this.a = str;
        this.b = Collections.unmodifiableSet(set);
        this.c = Collections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = t80Var;
        this.g = Collections.unmodifiableSet(set3);
    }

    public static b80 a(kz2 kz2Var) {
        return new b80(kz2Var, new kz2[0]);
    }

    public static b80 b(Class cls) {
        return new b80(cls, new Class[0]);
    }

    public static c80 c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(kz2.a(cls));
        for (Class cls2 : clsArr) {
            vk5.e(cls2, "Null interface");
            hashSet.add(kz2.a(cls2));
        }
        return new c80(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new a80(1, obj), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + this.d + ", type=" + this.e + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
