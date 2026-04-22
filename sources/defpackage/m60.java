package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.jaredrummler.android.colorpicker.ColorPanelView;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m60 implements View.OnClickListener {
    public final /* synthetic */ int a = 0;
    public final Object b;
    public final /* synthetic */ Object c;

    public m60(z04 z04Var) {
        this.c = z04Var;
        Context context = z04Var.a.getContext();
        CharSequence charSequence = z04Var.h;
        s4 s4Var = new s4();
        s4Var.e = 4096;
        s4Var.g = 4096;
        s4Var.l = null;
        s4Var.m = null;
        s4Var.n = false;
        s4Var.o = false;
        s4Var.p = 16;
        s4Var.i = context;
        s4Var.a = charSequence;
        this.b = s4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                o60 o60Var = (o60) obj2;
                if ((view.getTag() instanceof Boolean) && ((Boolean) view.getTag()).booleanValue()) {
                    o60.h0(o60Var, o60Var.o0);
                    o60Var.c0(false, false);
                } else {
                    o60Var.o0 = ((ColorPanelView) obj).getColor();
                    g60 g60Var = o60Var.t0;
                    g60Var.c = -1;
                    g60Var.notifyDataSetChanged();
                    for (int i2 = 0; i2 < o60Var.u0.getChildCount(); i2++) {
                        FrameLayout frameLayout = (FrameLayout) o60Var.u0.getChildAt(i2);
                        ColorPanelView colorPanelView = (ColorPanelView) frameLayout.findViewById(R.id.cpv_color_panel_view);
                        ImageView imageView = (ImageView) frameLayout.findViewById(R.id.cpv_color_image_view);
                        imageView.setImageResource(colorPanelView == view ? R.drawable.cpv_preset_checked : 0);
                        if ((colorPanelView != view || x60.c(colorPanelView.getColor()) < 0.65d) && Color.alpha(colorPanelView.getColor()) > 165) {
                            imageView.setColorFilter((ColorFilter) null);
                        } else {
                            imageView.setColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
                        }
                        colorPanelView.setTag(Boolean.valueOf(colorPanelView == view));
                    }
                }
                break;
            default:
                z04 z04Var = (z04) obj2;
                Window.Callback callback = z04Var.k;
                if (callback != null && z04Var.l) {
                    callback.onMenuItemSelected(0, (s4) obj);
                    break;
                }
                break;
        }
    }

    public m60(o60 o60Var, ColorPanelView colorPanelView) {
        this.c = o60Var;
        this.b = colorPanelView;
    }
}
