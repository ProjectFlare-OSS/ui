package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.panels.PanelIosOverlay;
import com.tombayley.volumepanel.service.ui.views.IosOverlayContentView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fn2 extends p23 {
    public final /* synthetic */ PanelIosOverlay d;

    public fn2(PanelIosOverlay panelIosOverlay) {
        this.d = panelIosOverlay;
    }

    @Override // defpackage.p23
    public final int a() {
        return this.d.getTypes().size();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.p23
    public final void j(o33 o33Var, int i) {
        if (o33Var instanceof nn1) {
            View view = o33Var.a;
            view.getClass();
            IosOverlayContentView iosOverlayContentView = (IosOverlayContentView) view;
            PanelIosOverlay panelIosOverlay = this.d;
            o44 o44Var = panelIosOverlay.getTypes().get(i);
            iosOverlayContentView.setTag(o44Var);
            Context context = panelIosOverlay.getContext();
            context.getClass();
            iosOverlayContentView.setTitleText(as4.x(o44Var, context));
            panelIosOverlay.H(iosOverlayContentView);
            panelIosOverlay.I(iosOverlayContentView);
            gn2 gn2Var = (gn2) panelIosOverlay.a0.get(o44Var);
            if (gn2Var != null) {
                panelIosOverlay.J(iosOverlayContentView, gn2Var.a, gn2Var.b, o44Var, true);
            }
        }
    }

    @Override // defpackage.p23
    public final o33 k(ViewGroup viewGroup, int i) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.volume_panel_ios_overlay_content, viewGroup, false);
        viewInflate.getClass();
        return new nn1(viewInflate);
    }
}
