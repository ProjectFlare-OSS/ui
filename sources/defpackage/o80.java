package defpackage;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.tooling.PreviewActivity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o80 {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    public static void a(PreviewActivity previewActivity, z80 z80Var) {
        View childAt = ((ViewGroup) previewActivity.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        j90 j90Var = childAt instanceof j90 ? (j90) childAt : null;
        if (j90Var != null) {
            j90Var.setParentCompositionContext(null);
            j90Var.setContent(z80Var);
            return;
        }
        j90 j90Var2 = new j90(previewActivity);
        j90Var2.setParentCompositionContext(null);
        j90Var2.setContent(z80Var);
        View decorView = previewActivity.getWindow().getDecorView();
        if (um1.j(decorView) == null) {
            decorView.setTag(com.tombayley.volumepanel.R.id.view_tree_lifecycle_owner, previewActivity);
        }
        if (rj2.r(decorView) == null) {
            decorView.setTag(com.tombayley.volumepanel.R.id.view_tree_view_model_store_owner, previewActivity);
        }
        if (n52.r(decorView) == null) {
            decorView.setTag(com.tombayley.volumepanel.R.id.view_tree_saved_state_registry_owner, previewActivity);
        }
        previewActivity.setContentView(j90Var2, a);
    }
}
