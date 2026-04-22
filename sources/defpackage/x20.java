package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.chip.Chip;
import com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x20 extends ViewOutlineProvider {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;

    public /* synthetic */ x20(View view, int i) {
        this.a = i;
        this.b = view;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int i = this.a;
        View view2 = this.b;
        switch (i) {
            case 0:
                a30 a30Var = ((Chip) view2).e;
                if (a30Var == null) {
                    outline.setAlpha(0.0f);
                } else {
                    a30Var.getOutline(outline);
                }
                break;
            default:
                view.getClass();
                outline.getClass();
                SliderMaster sliderMaster = (SliderMaster) view2;
                RectF rectF = sliderMaster.l;
                Rect rect = new Rect();
                rectF.roundOut(rect);
                outline.setRoundRect(rect, sliderMaster.O);
                break;
        }
    }
}
