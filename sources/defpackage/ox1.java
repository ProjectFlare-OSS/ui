package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ox1 extends o33 {
    public final ImageView u;
    public final TextView v;
    public final ImageView w;

    public ox1(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.icon);
        viewFindViewById.getClass();
        this.u = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.text);
        viewFindViewById2.getClass();
        this.v = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.handle);
        viewFindViewById3.getClass();
        this.w = (ImageView) viewFindViewById3;
    }
}
