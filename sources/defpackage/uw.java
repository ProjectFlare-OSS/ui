package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uw extends o33 {
    public final TextView u;
    public final TextView v;
    public final ViewGroup w;

    public uw(View view) {
        super(view);
        this.u = (TextView) view.findViewById(R.id.title);
        this.v = (TextView) view.findViewById(R.id.summary);
        this.w = (ViewGroup) view.findViewById(R.id.clickable);
    }
}
