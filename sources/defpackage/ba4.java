package defpackage;

import android.view.View;
import android.widget.Button;
import com.airbnb.lottie.LottieAnimationView;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ba4 extends o33 {
    public final Button u;
    public final LottieAnimationView v;

    public ba4(View view) {
        super(view);
        this.u = (Button) view.findViewById(R.id.retry_btn);
        this.v = (LottieAnimationView) view.findViewById(R.id.lottie_animation_view);
    }
}
