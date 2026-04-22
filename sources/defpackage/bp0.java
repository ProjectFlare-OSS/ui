package defpackage;

import com.tombayley.volumepanel.service.ui.multiwave.MultiWaveHeader;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bp0 implements n7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ MultiWaveHeader b;

    public /* synthetic */ bp0(MultiWaveHeader multiWaveHeader, int i) {
        this.a = i;
        this.b = multiWaveHeader;
    }

    @Override // defpackage.n7
    public final void b(int i, boolean z) {
        int i2 = this.a;
        MultiWaveHeader multiWaveHeader = this.b;
        switch (i2) {
            case 0:
                multiWaveHeader.setVelocity(i / 10.0f);
                break;
            case 1:
                multiWaveHeader.setWaveHeight(i);
                break;
            default:
                multiWaveHeader.setWaves(wx4.F(i));
                break;
        }
    }
}
