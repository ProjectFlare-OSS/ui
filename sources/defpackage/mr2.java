package defpackage;

import android.content.Context;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mr2 extends AppCompatTextView implements ni1 {
    @Override // defpackage.ni1
    public int getItemParamsHeight() {
        Context context = getContext();
        return nm4.f(context, 28, context);
    }

    @Override // defpackage.ni1
    public void setAccentColor(int i) {
        setTextColor(i);
    }
}
