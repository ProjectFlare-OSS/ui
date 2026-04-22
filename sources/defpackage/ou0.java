package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ou0 extends m51 {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ou0(int i) {
        super(29);
        this.c = i;
    }

    @Override // defpackage.m51
    public final void y(TabLayout tabLayout, View view, View view2, float f, Drawable drawable) {
        float fSin;
        float fCos;
        switch (this.c) {
            case 0:
                RectF rectFP = m51.p(tabLayout, view);
                RectF rectFP2 = m51.p(tabLayout, view2);
                if (rectFP.left < rectFP2.left) {
                    double d = (((double) f) * 3.141592653589793d) / 2.0d;
                    fSin = (float) (1.0d - Math.cos(d));
                    fCos = (float) Math.sin(d);
                } else {
                    double d2 = (((double) f) * 3.141592653589793d) / 2.0d;
                    fSin = (float) Math.sin(d2);
                    fCos = (float) (1.0d - Math.cos(d2));
                }
                drawable.setBounds(yg.c((int) rectFP.left, fSin, (int) rectFP2.left), drawable.getBounds().top, yg.c((int) rectFP.right, fCos, (int) rectFP2.right), drawable.getBounds().bottom);
                break;
            default:
                if (f >= 0.5f) {
                    view = view2;
                }
                RectF rectFP3 = m51.p(tabLayout, view);
                float fB = f < 0.5f ? yg.b(1.0f, 0.0f, 0.0f, 0.5f, f) : yg.b(0.0f, 1.0f, 0.5f, 1.0f, f);
                drawable.setBounds((int) rectFP3.left, drawable.getBounds().top, (int) rectFP3.right, drawable.getBounds().bottom);
                drawable.setAlpha((int) (fB * 255.0f));
                break;
        }
    }
}
