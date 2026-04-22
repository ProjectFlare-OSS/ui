package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pq extends lc0 {
    public int h;
    public int i;
    public qq j;

    public boolean getAllowsGoneWidget() {
        return this.j.s0;
    }

    public int getMargin() {
        return this.j.t0;
    }

    public int getType() {
        return this.h;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.j.s0 = z;
    }

    public void setDpMargin(int i) {
        this.j.t0 = (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i) {
        this.j.t0 = i;
    }

    public void setType(int i) {
        this.h = i;
    }
}
