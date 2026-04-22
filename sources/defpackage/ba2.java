package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ba2 {
    public static final ba2 b = new ba2(Collections.unmodifiableMap(new HashMap()));
    public final Map a;

    public ba2(Map map) {
        this.a = map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ba2) {
            return this.a.equals(((ba2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
