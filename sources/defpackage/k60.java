package defpackage;

import android.view.View;
import android.widget.Button;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k60 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ o60 b;

    public /* synthetic */ k60(o60 o60Var, int i) {
        this.a = i;
        this.b = o60Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.a;
        o60 o60Var = this.b;
        switch (i) {
            case 0:
                o60Var.m0.removeAllViews();
                int i2 = o60Var.p0;
                if (i2 == 0) {
                    o60Var.p0 = 1;
                    Button button = (Button) view;
                    int i3 = o60Var.D0;
                    if (i3 == 0) {
                        i3 = R.string.cpv_custom;
                    }
                    button.setText(i3);
                    o60Var.m0.addView(o60Var.k0());
                    break;
                } else if (i2 == 1) {
                    o60Var.p0 = 0;
                    Button button2 = (Button) view;
                    int i4 = o60Var.B0;
                    if (i4 == 0) {
                        i4 = R.string.cpv_presets;
                    }
                    button2.setText(i4);
                    o60Var.m0.addView(o60Var.j0());
                    break;
                }
                break;
            default:
                int color = o60Var.y0.getColor();
                int i5 = o60Var.o0;
                if (color == i5) {
                    o60.h0(o60Var, i5);
                    o60Var.c0(false, false);
                }
                break;
        }
    }
}
