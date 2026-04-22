package defpackage;

import com.tombayley.bottomnav.BottomNav;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r50 implements hg3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r50(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.hg3
    public final Iterator iterator() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return ((Iterable) obj).iterator();
            case 1:
                return (Iterator) obj;
            case 2:
                return new ax1((String) obj);
            default:
                return new p1(3, (BottomNav) obj);
        }
    }
}
