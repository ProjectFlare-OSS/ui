package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xi1 extends AppCompatImageView implements ni1 {
    @Override // defpackage.ni1
    public int getItemParamsHeight() {
        Context context = getContext();
        return nm4.f(context, 40, context);
    }

    @Override // defpackage.ni1
    public void setAccentColor(int i) {
        setImageTintList(ColorStateList.valueOf(i));
    }
}
