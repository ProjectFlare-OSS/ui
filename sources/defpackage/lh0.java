package defpackage;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lh0 implements cv {
    public final /* synthetic */ StyleCreatorActivity a;

    public /* synthetic */ lh0(StyleCreatorActivity styleCreatorActivity) {
        this.a = styleCreatorActivity;
    }

    @Override // defpackage.cv
    public void a(dv dvVar, boolean z) throws Exception {
        int i = dvVar.a;
        StyleCreatorActivity styleCreatorActivity = this.a;
        if (i != R.id.nav_custom_style_feed) {
            if (i != R.id.nav_custom_style_creator) {
                throw new Exception(pk4.k(i, "Unexpected nav id: "));
            }
            StyleCreatorActivity.u(styleCreatorActivity, ts3.class, "style_creator");
            styleCreatorActivity.getIntent().putExtra("extra_frag_tag", "style_creator").getClass();
            return;
        }
        StyleCreatorActivity.u(styleCreatorActivity, ft3.class, "style_feed");
        styleCreatorActivity.getIntent().putExtra("extra_frag_tag", "style_feed");
        if (z) {
            ft3 ft3Var = (ft3) um1.l(styleCreatorActivity, ft3.class);
            if (ft3Var != null) {
                LinearLayoutManager linearLayoutManager = ft3Var.X;
                if (linearLayoutManager == null) {
                    um1.w("layoutManager");
                    throw null;
                }
                if (linearLayoutManager.a1() > 10) {
                    s15 s15Var = ft3Var.W;
                    if (s15Var == null) {
                        um1.w("binding");
                        throw null;
                    }
                    ((RecyclerView) s15Var.c).j0(10);
                }
                s15 s15Var2 = ft3Var.W;
                if (s15Var2 == null) {
                    um1.w("binding");
                    throw null;
                }
                ((RecyclerView) s15Var2.c).m0(0);
            }
            v5 v5Var = styleCreatorActivity.E;
            if (v5Var != null) {
                ((AppBarLayout) v5Var.f).setExpanded(true);
            } else {
                um1.w("binding");
                throw null;
            }
        }
    }
}
