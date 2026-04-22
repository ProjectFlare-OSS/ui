package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ru {
    public final /* synthetic */ int a = 0;
    public int b;
    public int c;
    public int d;
    public int e;

    public ru(String str) {
        String[] strArrSplit = str.split("\\.");
        this.b = Integer.parseInt(strArrSplit[0]);
        this.c = Integer.parseInt(strArrSplit[1]);
        this.d = Integer.parseInt(strArrSplit[2]);
        this.e = Integer.parseInt(strArrSplit[3]);
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return this.b + "." + this.c + "." + this.d + "." + this.e;
            default:
                return super.toString();
        }
    }

    public ru(int i, int i2, int i3, int i4) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public /* synthetic */ ru() {
    }
}
