package defpackage;

import com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class um3 {
    public SliderMaster a;

    public abstract String a();

    public final SliderMaster b() {
        SliderMaster sliderMaster = this.a;
        if (sliderMaster != null) {
            return sliderMaster;
        }
        um1.w("sliderMaster");
        throw null;
    }

    public abstract void c();

    public abstract void d();
}
