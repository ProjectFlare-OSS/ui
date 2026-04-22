package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dy2 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int a;

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        hr0 hr0Var;
        switch (this.a) {
            case 0:
                WeakHashMap weakHashMap = ey2.c;
                if (weakHashMap == null) {
                    throw new y34("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
                }
                if (!weakHashMap.containsKey(view) || (hr0Var = (hr0) weakHashMap.get(view)) == null) {
                    return;
                }
                hr0Var.a.start();
                return;
            case 1:
                return;
            default:
                view.removeOnAttachStateChangeListener(this);
                view.requestApplyInsets();
                return;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        hr0 hr0Var;
        switch (this.a) {
            case 0:
                WeakHashMap weakHashMap = ey2.c;
                if (weakHashMap == null) {
                    throw new y34("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
                }
                if (!weakHashMap.containsKey(view) || (hr0Var = (hr0) weakHashMap.get(view)) == null) {
                    return;
                }
                hr0Var.a.stop();
                return;
            case 1:
                view.getClass();
                WeakHashMap weakHashMap2 = ey2.a;
                if (weakHashMap2 == null) {
                    throw new y34("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
                }
                if (weakHashMap2.containsKey(view)) {
                    sg0.j((TextView) view);
                    return;
                }
                return;
            default:
                return;
        }
    }
}
