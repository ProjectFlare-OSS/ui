package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zt5 {
    public static final hm5 a;
    public static final hm5 b;

    static {
        gv gvVar = new gv(gm5.a(), true, true);
        gvVar.l("measurement.set_default_event_parameters_with_backfill.client.dev", false);
        gvVar.l("measurement.set_default_event_parameters_with_backfill.service", true);
        gvVar.k(0L, "measurement.id.set_default_event_parameters.fix_service_request_ordering");
        a = gvVar.l("measurement.set_default_event_parameters.fix_app_update_logging", true);
        b = gvVar.l("measurement.set_default_event_parameters.fix_service_request_ordering", false);
        gvVar.l("measurement.set_default_event_parameters.fix_subsequent_launches", true);
    }
}
