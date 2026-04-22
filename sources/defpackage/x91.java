package defpackage;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x91 extends o33 {
    public final AppCompatTextView u;
    public final AppCompatImageView v;
    public final AppCompatImageView w;
    public final View x;

    public x91(View view) {
        super(view);
        this.u = (AppCompatTextView) view.findViewById(R.id.title);
        this.v = (AppCompatImageView) view.findViewById(R.id.logo);
        this.w = (AppCompatImageView) view.findViewById(R.id.preview_image);
        this.x = view.findViewById(R.id.clickable);
    }
}
