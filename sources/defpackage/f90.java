package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f90 {
    public final List a;

    public f90(List list) {
        this.a = list;
    }

    public final boolean a() {
        List list = this.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((g90) list.get(i)).getClass();
        }
        return false;
    }
}
