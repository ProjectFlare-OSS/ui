package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mv2 extends q33 {
    public final RecyclerView f;
    public final p33 g;
    public final gs h;

    public mv2(RecyclerView recyclerView) {
        super(recyclerView);
        this.g = this.e;
        this.h = new gs(4, this);
        this.f = recyclerView;
    }

    @Override // defpackage.q33
    public final d3 j() {
        return this.h;
    }
}
