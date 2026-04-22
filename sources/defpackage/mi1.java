package defpackage;

import android.view.View;
import com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface mi1 {
    default void a(int i, boolean z) {
        if (z) {
            getSlider().setSliderProgressSilent(i);
        } else {
            getSlider().setSliderProgressSilentNow(i);
        }
    }

    ii1 getSlider();

    o44 getType();

    View getView();

    default void h(boolean z) {
        ii1 slider = getSlider();
        if (slider instanceof SliderMaster) {
            ((SliderMaster) slider).h(z);
        }
    }

    void setAccentColorData(v50 v50Var);

    void setCornerRadius(float f);

    void setPanelBackgroundColor(int i);

    void setSliderHeight(int i);

    void setSliderIcon(int i);

    default void setWrapperWidth(int i) {
        getView().getLayoutParams().width = i;
        getView().requestLayout();
    }
}
