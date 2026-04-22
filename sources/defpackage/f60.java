package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.jaredrummler.android.colorpicker.ColorPanelView;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f60 {
    public final View a;
    public final ColorPanelView b;
    public final ImageView c;
    public final int d;
    public final /* synthetic */ g60 e;

    public f60(g60 g60Var, Context context) {
        this.e = g60Var;
        View viewInflate = View.inflate(context, g60Var.d == 0 ? R.layout.cpv_color_item_square : R.layout.cpv_color_item_circle, null);
        this.a = viewInflate;
        ColorPanelView colorPanelView = (ColorPanelView) viewInflate.findViewById(R.id.cpv_color_panel_view);
        this.b = colorPanelView;
        this.c = (ImageView) viewInflate.findViewById(R.id.cpv_color_image_view);
        this.d = colorPanelView.getBorderColor();
        viewInflate.setTag(this);
    }
}
