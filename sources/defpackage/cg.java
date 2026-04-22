package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cg extends wq {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cg(int i, List list) {
        super(list);
        this.c = i;
    }

    @Override // defpackage.mg
    public final or g() {
        switch (this.c) {
            case 0:
                return new x50(0, (List) this.b);
            case 1:
                return new dc1(0, (List) this.b);
            case 2:
                return new x50(1, (List) this.b);
            case 3:
                return new dc1(1, (List) this.b);
            case 4:
                return new dc1(2, (List) this.b);
            case 5:
                return new yi3((List) this.b);
            default:
                return new x50(2, (List) this.b);
        }
    }
}
