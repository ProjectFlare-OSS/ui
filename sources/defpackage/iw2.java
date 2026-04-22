package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class iw2 extends o33 {
    public final ViewGroup u;
    public final TextView v;

    public iw2(View view) {
        super(view);
        this.u = (ViewGroup) view.findViewById(R.id.clickable);
        this.v = (TextView) view.findViewById(R.id.upgrade_btn);
    }
}
