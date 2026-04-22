package defpackage;

import android.view.View;
import com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gh4 extends SliderMaster implements mi1 {
    public o44 d0;
    public rn2 e0;
    public int f0;
    public int g0;

    public rn2 getPanelActions() {
        return this.e0;
    }

    @Override // defpackage.mi1
    public ii1 getSlider() {
        return this;
    }

    public final int getSliderBackgroundColor() {
        return this.g0;
    }

    public final int getSliderProgressColor() {
        return this.f0;
    }

    public o44 getType() {
        return this.d0;
    }

    @Override // defpackage.mi1
    public View getView() {
        return this;
    }

    public final void m() {
        setSliderIconColor(x60.c(this.f0) > 0.4d ? -16777216 : -1);
    }

    @Override // com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster, defpackage.ii1
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        this.f0 = v50Var.b;
        super.setAccentColorData(v50Var);
        m();
    }

    public final void setExternalSliderListener(om3 om3Var) {
        om3Var.getClass();
        setSliderListener(om3Var);
    }

    public void setPanelActions(rn2 rn2Var) {
        this.e0 = rn2Var;
    }

    @Override // com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster, defpackage.ii1
    public void setPanelBackgroundColor(int i) {
        this.g0 = i;
    }

    public final void setSliderBackgroundColor(int i) {
        this.g0 = i;
    }

    @Override // defpackage.mi1
    public void setSliderHeight(int i) {
        getLayoutParams().height = i;
        requestLayout();
    }

    @Override // defpackage.mi1
    public void setSliderIcon(int i) {
        setSliderIconDrawable(getContext().getDrawable(i));
        m();
    }

    public final void setSliderProgressColor(int i) {
        this.f0 = i;
    }

    public void setType(o44 o44Var) {
        this.d0 = o44Var;
    }

    @Override // defpackage.mi1
    public /* bridge */ void setWrapperWidth(int i) {
        super.setWrapperWidth(i);
    }
}
