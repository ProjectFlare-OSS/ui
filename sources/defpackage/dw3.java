package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dw3 extends View {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ fw3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dw3(fw3 fw3Var, Context context, ViewGroup viewGroup) {
        super(context);
        this.b = fw3Var;
        this.a = viewGroup;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        fw3 fw3Var = this.b;
        ArrayList arrayList = fw3Var.b;
        Drawable background = this.a.getBackground();
        int color = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        if (fw3Var.e != color) {
            fw3Var.e = color;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((iy2) arrayList.get(size)).b(color);
            }
        }
    }
}
