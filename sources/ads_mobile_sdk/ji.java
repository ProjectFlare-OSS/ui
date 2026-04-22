package ads_mobile_sdk;

import defpackage.as4;
import defpackage.d25;
import defpackage.pl3;
import defpackage.s82;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ji implements d25 {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final defpackage.gm2 e;
    public final int f;
    public final int g;
    public final float h;
    public final boolean i;
    public final Double j;

    public ji(int i, boolean z, boolean z2, int i2, defpackage.gm2 gm2Var, int i3, int i4, float f, boolean z3, Double d) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = i2;
        this.e = gm2Var;
        this.f = i3;
        this.g = i4;
        this.h = f;
        this.i = z3;
        this.j = d;
    }

    @Override // defpackage.d25
    public final void a(pl3 pl3Var) {
        pl3Var.getClass();
        pl3Var.U = this.a;
        pl3Var.V = this.b;
        pl3Var.W = this.c;
        pl3Var.X = this.d;
        defpackage.gm2 gm2Var = this.e;
        if (gm2Var != null) {
            pl3Var.Y = (Integer) gm2Var.a;
            pl3Var.Z = (Integer) gm2Var.b;
        }
        pl3Var.b0 = this.f;
        pl3Var.c0 = this.g;
        pl3Var.d0 = this.h;
        pl3Var.e0 = this.i;
        pl3Var.a0 = this.j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ji)) {
            return false;
        }
        ji jiVar = (ji) obj;
        return this.a == jiVar.a && this.b == jiVar.b && this.c == jiVar.c && this.d == jiVar.d && defpackage.um1.d(this.e, jiVar.e) && this.f == jiVar.f && this.g == jiVar.g && Float.compare(this.h, jiVar.h) == 0 && this.i == jiVar.i && defpackage.um1.d(this.j, jiVar.j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        boolean z = this.b;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iHashCode + r2) * 31;
        boolean z2 = this.c;
        ?? r22 = z2;
        if (z2) {
            r22 = 1;
        }
        int iB = as4.b(this.d, (i + r22) * 31);
        defpackage.gm2 gm2Var = this.e;
        int iJ = s82.j(as4.b(this.g, as4.b(this.f, (iB + (gm2Var == null ? 0 : gm2Var.hashCode())) * 31)), this.h, 31);
        boolean z3 = this.i;
        int i2 = (iJ + (z3 ? 1 : z3)) * 31;
        Double d = this.j;
        return i2 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        return "AudioSignal(audioMode=" + this.a + ", isMusicActive=" + this.b + ", isSpeakerPhoneOn=" + this.c + ", musicVolume=" + this.d + ", minMaxMusicVolume=" + this.e + ", ringerMode=" + this.f + ", ringerVolume=" + this.g + ", appVolume=" + this.h + ", isAppMuted=" + this.i + ", musicVolumePercent=" + this.j + ")";
    }
}
