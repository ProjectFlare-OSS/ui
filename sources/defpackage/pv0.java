package defpackage;

import android.graphics.drawable.Drawable;
import com.bernaferrari.emojislider.EmojiSlider;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pv0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Drawable.Callback b;

    public /* synthetic */ pv0(Drawable.Callback callback, int i) {
        this.a = i;
        this.b = callback;
    }

    public final void a() {
        int i = this.a;
        Drawable.Callback callback = this.b;
        switch (i) {
            case 0:
                ((EmojiSlider) callback).invalidate();
                break;
            default:
                ((l73) callback).invalidateSelf();
                break;
        }
    }
}
