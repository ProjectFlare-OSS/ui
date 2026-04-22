package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vk1 implements wk1 {
    public final InputContentInfo a;

    public vk1(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // defpackage.wk1
    public final Uri c() {
        return this.a.getContentUri();
    }

    @Override // defpackage.wk1
    public final void d() {
        this.a.requestPermission();
    }

    @Override // defpackage.wk1
    public final Uri f() {
        return this.a.getLinkUri();
    }

    @Override // defpackage.wk1
    public final Object g() {
        return this.a;
    }

    @Override // defpackage.wk1
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    public vk1(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
