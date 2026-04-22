package defpackage;

import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g42 {
    public final PathInterpolator a = new PathInterpolator(0.1f, 0.1f, 0.0f, 1.0f);
    public final View b;
    public final int c;
    public final int d;
    public final int e;
    public qp f;

    public g42(View view) {
        this.b = view;
        Context context = view.getContext();
        this.c = nl1.J(context, R.attr.motionDurationMedium2, 300);
        this.d = nl1.J(context, R.attr.motionDurationShort3, 150);
        this.e = nl1.J(context, R.attr.motionDurationShort2, 100);
    }
}
