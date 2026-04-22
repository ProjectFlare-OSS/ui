package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class me3 implements ul2 {
    public final int b;
    public final List c;

    public me3(int i, ArrayList arrayList) {
        this.b = i;
        this.c = arrayList;
    }

    @Override // defpackage.ul2
    public final boolean f() {
        return this.c.contains(this);
    }
}
