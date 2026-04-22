package com.tombayley.volumepanel.service.tile;

import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import defpackage.q04;
import defpackage.t83;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class QsTileServiceToggle extends TileService {
    public final void a() {
        Tile qsTile = getQsTile();
        if (qsTile == null) {
            return;
        }
        boolean z = MyAccessibilityService.A;
        qsTile.setState(z ? 2 : 1);
        qsTile.setLabel(z ? getString(R.string.qs_tile_service_stop) : getString(R.string.qs_tile_service_start));
        qsTile.updateTile();
    }

    @Override // android.service.quicksettings.TileService
    public final void onClick() {
        if (!(MyAccessibilityService.A ? t83.L(this) : t83.J(this))) {
            q04.c(this, R.string.service_not_running, 0).show();
        }
        a();
    }

    @Override // android.service.quicksettings.TileService
    public final void onStartListening() {
        a();
    }
}
