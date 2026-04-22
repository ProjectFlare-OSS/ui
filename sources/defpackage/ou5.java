package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ou5 {
    public static final hm5 a;
    public static final hm5 b;
    public static final hm5 c;

    static {
        gv gvVar = new gv(gm5.a(), true, true);
        gvVar.l("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        a = gvVar.l("measurement.audience.refresh_event_count_filters_timestamp", false);
        b = gvVar.l("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        c = gvVar.l("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }
}
