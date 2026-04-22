package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import defpackage.hb0;
import defpackage.hz0;
import defpackage.jw0;
import defpackage.ug2;
import defpackage.vg2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class AutoCrashlyticsReportEncoder implements hb0 {
    public static final int CODEGEN_VERSION = 2;
    public static final hb0 CONFIG = new AutoCrashlyticsReportEncoder();

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder implements ug2 {
        static final CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder INSTANCE = new CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder();
        private static final hz0 ARCH_DESCRIPTOR = hz0.a("arch");
        private static final hz0 LIBRARYNAME_DESCRIPTOR = hz0.a("libraryName");
        private static final hz0 BUILDID_DESCRIPTOR = hz0.a("buildId");

        private CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch buildIdMappingForArch, vg2 vg2Var) {
            vg2Var.a(ARCH_DESCRIPTOR, buildIdMappingForArch.getArch());
            vg2Var.a(LIBRARYNAME_DESCRIPTOR, buildIdMappingForArch.getLibraryName());
            vg2Var.a(BUILDID_DESCRIPTOR, buildIdMappingForArch.getBuildId());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportApplicationExitInfoEncoder implements ug2 {
        static final CrashlyticsReportApplicationExitInfoEncoder INSTANCE = new CrashlyticsReportApplicationExitInfoEncoder();
        private static final hz0 PID_DESCRIPTOR = hz0.a("pid");
        private static final hz0 PROCESSNAME_DESCRIPTOR = hz0.a("processName");
        private static final hz0 REASONCODE_DESCRIPTOR = hz0.a("reasonCode");
        private static final hz0 IMPORTANCE_DESCRIPTOR = hz0.a("importance");
        private static final hz0 PSS_DESCRIPTOR = hz0.a("pss");
        private static final hz0 RSS_DESCRIPTOR = hz0.a("rss");
        private static final hz0 TIMESTAMP_DESCRIPTOR = hz0.a("timestamp");
        private static final hz0 TRACEFILE_DESCRIPTOR = hz0.a("traceFile");
        private static final hz0 BUILDIDMAPPINGFORARCH_DESCRIPTOR = hz0.a("buildIdMappingForArch");

        private CrashlyticsReportApplicationExitInfoEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.ApplicationExitInfo applicationExitInfo, vg2 vg2Var) {
            vg2Var.e(PID_DESCRIPTOR, applicationExitInfo.getPid());
            vg2Var.a(PROCESSNAME_DESCRIPTOR, applicationExitInfo.getProcessName());
            vg2Var.e(REASONCODE_DESCRIPTOR, applicationExitInfo.getReasonCode());
            vg2Var.e(IMPORTANCE_DESCRIPTOR, applicationExitInfo.getImportance());
            vg2Var.g(PSS_DESCRIPTOR, applicationExitInfo.getPss());
            vg2Var.g(RSS_DESCRIPTOR, applicationExitInfo.getRss());
            vg2Var.g(TIMESTAMP_DESCRIPTOR, applicationExitInfo.getTimestamp());
            vg2Var.a(TRACEFILE_DESCRIPTOR, applicationExitInfo.getTraceFile());
            vg2Var.a(BUILDIDMAPPINGFORARCH_DESCRIPTOR, applicationExitInfo.getBuildIdMappingForArch());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportCustomAttributeEncoder implements ug2 {
        static final CrashlyticsReportCustomAttributeEncoder INSTANCE = new CrashlyticsReportCustomAttributeEncoder();
        private static final hz0 KEY_DESCRIPTOR = hz0.a("key");
        private static final hz0 VALUE_DESCRIPTOR = hz0.a("value");

        private CrashlyticsReportCustomAttributeEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.CustomAttribute customAttribute, vg2 vg2Var) {
            vg2Var.a(KEY_DESCRIPTOR, customAttribute.getKey());
            vg2Var.a(VALUE_DESCRIPTOR, customAttribute.getValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportEncoder implements ug2 {
        static final CrashlyticsReportEncoder INSTANCE = new CrashlyticsReportEncoder();
        private static final hz0 SDKVERSION_DESCRIPTOR = hz0.a("sdkVersion");
        private static final hz0 GMPAPPID_DESCRIPTOR = hz0.a("gmpAppId");
        private static final hz0 PLATFORM_DESCRIPTOR = hz0.a("platform");
        private static final hz0 INSTALLATIONUUID_DESCRIPTOR = hz0.a("installationUuid");
        private static final hz0 FIREBASEINSTALLATIONID_DESCRIPTOR = hz0.a("firebaseInstallationId");
        private static final hz0 FIREBASEAUTHENTICATIONTOKEN_DESCRIPTOR = hz0.a("firebaseAuthenticationToken");
        private static final hz0 APPQUALITYSESSIONID_DESCRIPTOR = hz0.a("appQualitySessionId");
        private static final hz0 BUILDVERSION_DESCRIPTOR = hz0.a("buildVersion");
        private static final hz0 DISPLAYVERSION_DESCRIPTOR = hz0.a("displayVersion");
        private static final hz0 SESSION_DESCRIPTOR = hz0.a("session");
        private static final hz0 NDKPAYLOAD_DESCRIPTOR = hz0.a("ndkPayload");
        private static final hz0 APPEXITINFO_DESCRIPTOR = hz0.a("appExitInfo");

        private CrashlyticsReportEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport crashlyticsReport, vg2 vg2Var) {
            vg2Var.a(SDKVERSION_DESCRIPTOR, crashlyticsReport.getSdkVersion());
            vg2Var.a(GMPAPPID_DESCRIPTOR, crashlyticsReport.getGmpAppId());
            vg2Var.e(PLATFORM_DESCRIPTOR, crashlyticsReport.getPlatform());
            vg2Var.a(INSTALLATIONUUID_DESCRIPTOR, crashlyticsReport.getInstallationUuid());
            vg2Var.a(FIREBASEINSTALLATIONID_DESCRIPTOR, crashlyticsReport.getFirebaseInstallationId());
            vg2Var.a(FIREBASEAUTHENTICATIONTOKEN_DESCRIPTOR, crashlyticsReport.getFirebaseAuthenticationToken());
            vg2Var.a(APPQUALITYSESSIONID_DESCRIPTOR, crashlyticsReport.getAppQualitySessionId());
            vg2Var.a(BUILDVERSION_DESCRIPTOR, crashlyticsReport.getBuildVersion());
            vg2Var.a(DISPLAYVERSION_DESCRIPTOR, crashlyticsReport.getDisplayVersion());
            vg2Var.a(SESSION_DESCRIPTOR, crashlyticsReport.getSession());
            vg2Var.a(NDKPAYLOAD_DESCRIPTOR, crashlyticsReport.getNdkPayload());
            vg2Var.a(APPEXITINFO_DESCRIPTOR, crashlyticsReport.getAppExitInfo());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportFilesPayloadEncoder implements ug2 {
        static final CrashlyticsReportFilesPayloadEncoder INSTANCE = new CrashlyticsReportFilesPayloadEncoder();
        private static final hz0 FILES_DESCRIPTOR = hz0.a("files");
        private static final hz0 ORGID_DESCRIPTOR = hz0.a("orgId");

        private CrashlyticsReportFilesPayloadEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.FilesPayload filesPayload, vg2 vg2Var) {
            vg2Var.a(FILES_DESCRIPTOR, filesPayload.getFiles());
            vg2Var.a(ORGID_DESCRIPTOR, filesPayload.getOrgId());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportFilesPayloadFileEncoder implements ug2 {
        static final CrashlyticsReportFilesPayloadFileEncoder INSTANCE = new CrashlyticsReportFilesPayloadFileEncoder();
        private static final hz0 FILENAME_DESCRIPTOR = hz0.a("filename");
        private static final hz0 CONTENTS_DESCRIPTOR = hz0.a("contents");

        private CrashlyticsReportFilesPayloadFileEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.FilesPayload.File file, vg2 vg2Var) {
            vg2Var.a(FILENAME_DESCRIPTOR, file.getFilename());
            vg2Var.a(CONTENTS_DESCRIPTOR, file.getContents());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportSessionApplicationEncoder implements ug2 {
        static final CrashlyticsReportSessionApplicationEncoder INSTANCE = new CrashlyticsReportSessionApplicationEncoder();
        private static final hz0 IDENTIFIER_DESCRIPTOR = hz0.a("identifier");
        private static final hz0 VERSION_DESCRIPTOR = hz0.a("version");
        private static final hz0 DISPLAYVERSION_DESCRIPTOR = hz0.a("displayVersion");
        private static final hz0 ORGANIZATION_DESCRIPTOR = hz0.a("organization");
        private static final hz0 INSTALLATIONUUID_DESCRIPTOR = hz0.a("installationUuid");
        private static final hz0 DEVELOPMENTPLATFORM_DESCRIPTOR = hz0.a("developmentPlatform");
        private static final hz0 DEVELOPMENTPLATFORMVERSION_DESCRIPTOR = hz0.a("developmentPlatformVersion");

        private CrashlyticsReportSessionApplicationEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.Session.Application application, vg2 vg2Var) {
            vg2Var.a(IDENTIFIER_DESCRIPTOR, application.getIdentifier());
            vg2Var.a(VERSION_DESCRIPTOR, application.getVersion());
            vg2Var.a(DISPLAYVERSION_DESCRIPTOR, application.getDisplayVersion());
            vg2Var.a(ORGANIZATION_DESCRIPTOR, application.getOrganization());
            vg2Var.a(INSTALLATIONUUID_DESCRIPTOR, application.getInstallationUuid());
            vg2Var.a(DEVELOPMENTPLATFORM_DESCRIPTOR, application.getDevelopmentPlatform());
            vg2Var.a(DEVELOPMENTPLATFORMVERSION_DESCRIPTOR, application.getDevelopmentPlatformVersion());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportSessionApplicationOrganizationEncoder implements ug2 {
        static final CrashlyticsReportSessionApplicationOrganizationEncoder INSTANCE = new CrashlyticsReportSessionApplicationOrganizationEncoder();
        private static final hz0 CLSID_DESCRIPTOR = hz0.a("clsId");

        private CrashlyticsReportSessionApplicationOrganizationEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.Session.Application.Organization organization, vg2 vg2Var) {
            vg2Var.a(CLSID_DESCRIPTOR, organization.getClsId());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportSessionDeviceEncoder implements ug2 {
        static final CrashlyticsReportSessionDeviceEncoder INSTANCE = new CrashlyticsReportSessionDeviceEncoder();
        private static final hz0 ARCH_DESCRIPTOR = hz0.a("arch");
        private static final hz0 MODEL_DESCRIPTOR = hz0.a("model");
        private static final hz0 CORES_DESCRIPTOR = hz0.a("cores");
        private static final hz0 RAM_DESCRIPTOR = hz0.a("ram");
        private static final hz0 DISKSPACE_DESCRIPTOR = hz0.a("diskSpace");
        private static final hz0 SIMULATOR_DESCRIPTOR = hz0.a("simulator");
        private static final hz0 STATE_DESCRIPTOR = hz0.a("state");
        private static final hz0 MANUFACTURER_DESCRIPTOR = hz0.a("manufacturer");
        private static final hz0 MODELCLASS_DESCRIPTOR = hz0.a("modelClass");

        private CrashlyticsReportSessionDeviceEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.Session.Device device, vg2 vg2Var) {
            vg2Var.e(ARCH_DESCRIPTOR, device.getArch());
            vg2Var.a(MODEL_DESCRIPTOR, device.getModel());
            vg2Var.e(CORES_DESCRIPTOR, device.getCores());
            vg2Var.g(RAM_DESCRIPTOR, device.getRam());
            vg2Var.g(DISKSPACE_DESCRIPTOR, device.getDiskSpace());
            vg2Var.d(SIMULATOR_DESCRIPTOR, device.isSimulator());
            vg2Var.e(STATE_DESCRIPTOR, device.getState());
            vg2Var.a(MANUFACTURER_DESCRIPTOR, device.getManufacturer());
            vg2Var.a(MODELCLASS_DESCRIPTOR, device.getModelClass());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportSessionEncoder implements ug2 {
        static final CrashlyticsReportSessionEncoder INSTANCE = new CrashlyticsReportSessionEncoder();
        private static final hz0 GENERATOR_DESCRIPTOR = hz0.a("generator");
        private static final hz0 IDENTIFIER_DESCRIPTOR = hz0.a("identifier");
        private static final hz0 APPQUALITYSESSIONID_DESCRIPTOR = hz0.a("appQualitySessionId");
        private static final hz0 STARTEDAT_DESCRIPTOR = hz0.a("startedAt");
        private static final hz0 ENDEDAT_DESCRIPTOR = hz0.a("endedAt");
        private static final hz0 CRASHED_DESCRIPTOR = hz0.a("crashed");
        private static final hz0 APP_DESCRIPTOR = hz0.a("app");
        private static final hz0 USER_DESCRIPTOR = hz0.a("user");
        private static final hz0 OS_DESCRIPTOR = hz0.a("os");
        private static final hz0 DEVICE_DESCRIPTOR = hz0.a("device");
        private static final hz0 EVENTS_DESCRIPTOR = hz0.a("events");
        private static final hz0 GENERATORTYPE_DESCRIPTOR = hz0.a("generatorType");

        private CrashlyticsReportSessionEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.Session session, vg2 vg2Var) {
            vg2Var.a(GENERATOR_DESCRIPTOR, session.getGenerator());
            vg2Var.a(IDENTIFIER_DESCRIPTOR, session.getIdentifierUtf8Bytes());
            vg2Var.a(APPQUALITYSESSIONID_DESCRIPTOR, session.getAppQualitySessionId());
            vg2Var.g(STARTEDAT_DESCRIPTOR, session.getStartedAt());
            vg2Var.a(ENDEDAT_DESCRIPTOR, session.getEndedAt());
            vg2Var.d(CRASHED_DESCRIPTOR, session.isCrashed());
            vg2Var.a(APP_DESCRIPTOR, session.getApp());
            vg2Var.a(USER_DESCRIPTOR, session.getUser());
            vg2Var.a(OS_DESCRIPTOR, session.getOs());
            vg2Var.a(DEVICE_DESCRIPTOR, session.getDevice());
            vg2Var.a(EVENTS_DESCRIPTOR, session.getEvents());
            vg2Var.e(GENERATORTYPE_DESCRIPTOR, session.getGeneratorType());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportSessionEventApplicationEncoder implements ug2 {
        static final CrashlyticsReportSessionEventApplicationEncoder INSTANCE = new CrashlyticsReportSessionEventApplicationEncoder();
        private static final hz0 EXECUTION_DESCRIPTOR = hz0.a("execution");
        private static final hz0 CUSTOMATTRIBUTES_DESCRIPTOR = hz0.a("customAttributes");
        private static final hz0 INTERNALKEYS_DESCRIPTOR = hz0.a("internalKeys");
        private static final hz0 BACKGROUND_DESCRIPTOR = hz0.a("background");
        private static final hz0 CURRENTPROCESSDETAILS_DESCRIPTOR = hz0.a("currentProcessDetails");
        private static final hz0 APPPROCESSDETAILS_DESCRIPTOR = hz0.a("appProcessDetails");
        private static final hz0 UIORIENTATION_DESCRIPTOR = hz0.a("uiOrientation");

        private CrashlyticsReportSessionEventApplicationEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.Session.Event.Application application, vg2 vg2Var) {
            vg2Var.a(EXECUTION_DESCRIPTOR, application.getExecution());
            vg2Var.a(CUSTOMATTRIBUTES_DESCRIPTOR, application.getCustomAttributes());
            vg2Var.a(INTERNALKEYS_DESCRIPTOR, application.getInternalKeys());
            vg2Var.a(BACKGROUND_DESCRIPTOR, application.getBackground());
            vg2Var.a(CURRENTPROCESSDETAILS_DESCRIPTOR, application.getCurrentProcessDetails());
            vg2Var.a(APPPROCESSDETAILS_DESCRIPTOR, application.getAppProcessDetails());
            vg2Var.e(UIORIENTATION_DESCRIPTOR, application.getUiOrientation());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder implements ug2 {
        static final CrashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder INSTANCE = new CrashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder();
        private static final hz0 BASEADDRESS_DESCRIPTOR = hz0.a("baseAddress");
        private static final hz0 SIZE_DESCRIPTOR = hz0.a("size");
        private static final hz0 NAME_DESCRIPTOR = hz0.a("name");
        private static final hz0 UUID_DESCRIPTOR = hz0.a("uuid");

        private CrashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.BinaryImage binaryImage, vg2 vg2Var) {
            vg2Var.g(BASEADDRESS_DESCRIPTOR, binaryImage.getBaseAddress());
            vg2Var.g(SIZE_DESCRIPTOR, binaryImage.getSize());
            vg2Var.a(NAME_DESCRIPTOR, binaryImage.getName());
            vg2Var.a(UUID_DESCRIPTOR, binaryImage.getUuidUtf8Bytes());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportSessionEventApplicationExecutionEncoder implements ug2 {
        static final CrashlyticsReportSessionEventApplicationExecutionEncoder INSTANCE = new CrashlyticsReportSessionEventApplicationExecutionEncoder();
        private static final hz0 THREADS_DESCRIPTOR = hz0.a("threads");
        private static final hz0 EXCEPTION_DESCRIPTOR = hz0.a("exception");
        private static final hz0 APPEXITINFO_DESCRIPTOR = hz0.a("appExitInfo");
        private static final hz0 SIGNAL_DESCRIPTOR = hz0.a("signal");
        private static final hz0 BINARIES_DESCRIPTOR = hz0.a("binaries");

        private CrashlyticsReportSessionEventApplicationExecutionEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.Session.Event.Application.Execution execution, vg2 vg2Var) {
            vg2Var.a(THREADS_DESCRIPTOR, execution.getThreads());
            vg2Var.a(EXCEPTION_DESCRIPTOR, execution.getException());
            vg2Var.a(APPEXITINFO_DESCRIPTOR, execution.getAppExitInfo());
            vg2Var.a(SIGNAL_DESCRIPTOR, execution.getSignal());
            vg2Var.a(BINARIES_DESCRIPTOR, execution.getBinaries());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportSessionEventApplicationExecutionExceptionEncoder implements ug2 {
        static final CrashlyticsReportSessionEventApplicationExecutionExceptionEncoder INSTANCE = new CrashlyticsReportSessionEventApplicationExecutionExceptionEncoder();
        private static final hz0 TYPE_DESCRIPTOR = hz0.a("type");
        private static final hz0 REASON_DESCRIPTOR = hz0.a("reason");
        private static final hz0 FRAMES_DESCRIPTOR = hz0.a("frames");
        private static final hz0 CAUSEDBY_DESCRIPTOR = hz0.a("causedBy");
        private static final hz0 OVERFLOWCOUNT_DESCRIPTOR = hz0.a("overflowCount");

        private CrashlyticsReportSessionEventApplicationExecutionExceptionEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.Exception exception, vg2 vg2Var) {
            vg2Var.a(TYPE_DESCRIPTOR, exception.getType());
            vg2Var.a(REASON_DESCRIPTOR, exception.getReason());
            vg2Var.a(FRAMES_DESCRIPTOR, exception.getFrames());
            vg2Var.a(CAUSEDBY_DESCRIPTOR, exception.getCausedBy());
            vg2Var.e(OVERFLOWCOUNT_DESCRIPTOR, exception.getOverflowCount());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportSessionEventApplicationExecutionSignalEncoder implements ug2 {
        static final CrashlyticsReportSessionEventApplicationExecutionSignalEncoder INSTANCE = new CrashlyticsReportSessionEventApplicationExecutionSignalEncoder();
        private static final hz0 NAME_DESCRIPTOR = hz0.a("name");
        private static final hz0 CODE_DESCRIPTOR = hz0.a("code");
        private static final hz0 ADDRESS_DESCRIPTOR = hz0.a("address");

        private CrashlyticsReportSessionEventApplicationExecutionSignalEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.Signal signal, vg2 vg2Var) {
            vg2Var.a(NAME_DESCRIPTOR, signal.getName());
            vg2Var.a(CODE_DESCRIPTOR, signal.getCode());
            vg2Var.g(ADDRESS_DESCRIPTOR, signal.getAddress());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportSessionEventApplicationExecutionThreadEncoder implements ug2 {
        static final CrashlyticsReportSessionEventApplicationExecutionThreadEncoder INSTANCE = new CrashlyticsReportSessionEventApplicationExecutionThreadEncoder();
        private static final hz0 NAME_DESCRIPTOR = hz0.a("name");
        private static final hz0 IMPORTANCE_DESCRIPTOR = hz0.a("importance");
        private static final hz0 FRAMES_DESCRIPTOR = hz0.a("frames");

        private CrashlyticsReportSessionEventApplicationExecutionThreadEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.Thread thread, vg2 vg2Var) {
            vg2Var.a(NAME_DESCRIPTOR, thread.getName());
            vg2Var.e(IMPORTANCE_DESCRIPTOR, thread.getImportance());
            vg2Var.a(FRAMES_DESCRIPTOR, thread.getFrames());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder implements ug2 {
        static final CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder INSTANCE = new CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder();
        private static final hz0 PC_DESCRIPTOR = hz0.a("pc");
        private static final hz0 SYMBOL_DESCRIPTOR = hz0.a("symbol");
        private static final hz0 FILE_DESCRIPTOR = hz0.a("file");
        private static final hz0 OFFSET_DESCRIPTOR = hz0.a("offset");
        private static final hz0 IMPORTANCE_DESCRIPTOR = hz0.a("importance");

        private CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame frame, vg2 vg2Var) {
            vg2Var.g(PC_DESCRIPTOR, frame.getPc());
            vg2Var.a(SYMBOL_DESCRIPTOR, frame.getSymbol());
            vg2Var.a(FILE_DESCRIPTOR, frame.getFile());
            vg2Var.g(OFFSET_DESCRIPTOR, frame.getOffset());
            vg2Var.e(IMPORTANCE_DESCRIPTOR, frame.getImportance());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportSessionEventApplicationProcessDetailsEncoder implements ug2 {
        static final CrashlyticsReportSessionEventApplicationProcessDetailsEncoder INSTANCE = new CrashlyticsReportSessionEventApplicationProcessDetailsEncoder();
        private static final hz0 PROCESSNAME_DESCRIPTOR = hz0.a("processName");
        private static final hz0 PID_DESCRIPTOR = hz0.a("pid");
        private static final hz0 IMPORTANCE_DESCRIPTOR = hz0.a("importance");
        private static final hz0 DEFAULTPROCESS_DESCRIPTOR = hz0.a("defaultProcess");

        private CrashlyticsReportSessionEventApplicationProcessDetailsEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.Session.Event.Application.ProcessDetails processDetails, vg2 vg2Var) {
            vg2Var.a(PROCESSNAME_DESCRIPTOR, processDetails.getProcessName());
            vg2Var.e(PID_DESCRIPTOR, processDetails.getPid());
            vg2Var.e(IMPORTANCE_DESCRIPTOR, processDetails.getImportance());
            vg2Var.d(DEFAULTPROCESS_DESCRIPTOR, processDetails.isDefaultProcess());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportSessionEventDeviceEncoder implements ug2 {
        static final CrashlyticsReportSessionEventDeviceEncoder INSTANCE = new CrashlyticsReportSessionEventDeviceEncoder();
        private static final hz0 BATTERYLEVEL_DESCRIPTOR = hz0.a("batteryLevel");
        private static final hz0 BATTERYVELOCITY_DESCRIPTOR = hz0.a("batteryVelocity");
        private static final hz0 PROXIMITYON_DESCRIPTOR = hz0.a("proximityOn");
        private static final hz0 ORIENTATION_DESCRIPTOR = hz0.a("orientation");
        private static final hz0 RAMUSED_DESCRIPTOR = hz0.a("ramUsed");
        private static final hz0 DISKUSED_DESCRIPTOR = hz0.a("diskUsed");

        private CrashlyticsReportSessionEventDeviceEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.Session.Event.Device device, vg2 vg2Var) {
            vg2Var.a(BATTERYLEVEL_DESCRIPTOR, device.getBatteryLevel());
            vg2Var.e(BATTERYVELOCITY_DESCRIPTOR, device.getBatteryVelocity());
            vg2Var.d(PROXIMITYON_DESCRIPTOR, device.isProximityOn());
            vg2Var.e(ORIENTATION_DESCRIPTOR, device.getOrientation());
            vg2Var.g(RAMUSED_DESCRIPTOR, device.getRamUsed());
            vg2Var.g(DISKUSED_DESCRIPTOR, device.getDiskUsed());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportSessionEventEncoder implements ug2 {
        static final CrashlyticsReportSessionEventEncoder INSTANCE = new CrashlyticsReportSessionEventEncoder();
        private static final hz0 TIMESTAMP_DESCRIPTOR = hz0.a("timestamp");
        private static final hz0 TYPE_DESCRIPTOR = hz0.a("type");
        private static final hz0 APP_DESCRIPTOR = hz0.a("app");
        private static final hz0 DEVICE_DESCRIPTOR = hz0.a("device");
        private static final hz0 LOG_DESCRIPTOR = hz0.a("log");
        private static final hz0 ROLLOUTS_DESCRIPTOR = hz0.a("rollouts");

        private CrashlyticsReportSessionEventEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.Session.Event event, vg2 vg2Var) {
            vg2Var.g(TIMESTAMP_DESCRIPTOR, event.getTimestamp());
            vg2Var.a(TYPE_DESCRIPTOR, event.getType());
            vg2Var.a(APP_DESCRIPTOR, event.getApp());
            vg2Var.a(DEVICE_DESCRIPTOR, event.getDevice());
            vg2Var.a(LOG_DESCRIPTOR, event.getLog());
            vg2Var.a(ROLLOUTS_DESCRIPTOR, event.getRollouts());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportSessionEventLogEncoder implements ug2 {
        static final CrashlyticsReportSessionEventLogEncoder INSTANCE = new CrashlyticsReportSessionEventLogEncoder();
        private static final hz0 CONTENT_DESCRIPTOR = hz0.a("content");

        private CrashlyticsReportSessionEventLogEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.Session.Event.Log log, vg2 vg2Var) {
            vg2Var.a(CONTENT_DESCRIPTOR, log.getContent());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportSessionEventRolloutAssignmentEncoder implements ug2 {
        static final CrashlyticsReportSessionEventRolloutAssignmentEncoder INSTANCE = new CrashlyticsReportSessionEventRolloutAssignmentEncoder();
        private static final hz0 ROLLOUTVARIANT_DESCRIPTOR = hz0.a("rolloutVariant");
        private static final hz0 PARAMETERKEY_DESCRIPTOR = hz0.a("parameterKey");
        private static final hz0 PARAMETERVALUE_DESCRIPTOR = hz0.a("parameterValue");
        private static final hz0 TEMPLATEVERSION_DESCRIPTOR = hz0.a("templateVersion");

        private CrashlyticsReportSessionEventRolloutAssignmentEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.Session.Event.RolloutAssignment rolloutAssignment, vg2 vg2Var) {
            vg2Var.a(ROLLOUTVARIANT_DESCRIPTOR, rolloutAssignment.getRolloutVariant());
            vg2Var.a(PARAMETERKEY_DESCRIPTOR, rolloutAssignment.getParameterKey());
            vg2Var.a(PARAMETERVALUE_DESCRIPTOR, rolloutAssignment.getParameterValue());
            vg2Var.g(TEMPLATEVERSION_DESCRIPTOR, rolloutAssignment.getTemplateVersion());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportSessionEventRolloutAssignmentRolloutVariantEncoder implements ug2 {
        static final CrashlyticsReportSessionEventRolloutAssignmentRolloutVariantEncoder INSTANCE = new CrashlyticsReportSessionEventRolloutAssignmentRolloutVariantEncoder();
        private static final hz0 ROLLOUTID_DESCRIPTOR = hz0.a("rolloutId");
        private static final hz0 VARIANTID_DESCRIPTOR = hz0.a("variantId");

        private CrashlyticsReportSessionEventRolloutAssignmentRolloutVariantEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant rolloutVariant, vg2 vg2Var) {
            vg2Var.a(ROLLOUTID_DESCRIPTOR, rolloutVariant.getRolloutId());
            vg2Var.a(VARIANTID_DESCRIPTOR, rolloutVariant.getVariantId());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportSessionEventRolloutsStateEncoder implements ug2 {
        static final CrashlyticsReportSessionEventRolloutsStateEncoder INSTANCE = new CrashlyticsReportSessionEventRolloutsStateEncoder();
        private static final hz0 ASSIGNMENTS_DESCRIPTOR = hz0.a("assignments");

        private CrashlyticsReportSessionEventRolloutsStateEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.Session.Event.RolloutsState rolloutsState, vg2 vg2Var) {
            vg2Var.a(ASSIGNMENTS_DESCRIPTOR, rolloutsState.getRolloutAssignments());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportSessionOperatingSystemEncoder implements ug2 {
        static final CrashlyticsReportSessionOperatingSystemEncoder INSTANCE = new CrashlyticsReportSessionOperatingSystemEncoder();
        private static final hz0 PLATFORM_DESCRIPTOR = hz0.a("platform");
        private static final hz0 VERSION_DESCRIPTOR = hz0.a("version");
        private static final hz0 BUILDVERSION_DESCRIPTOR = hz0.a("buildVersion");
        private static final hz0 JAILBROKEN_DESCRIPTOR = hz0.a("jailbroken");

        private CrashlyticsReportSessionOperatingSystemEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.Session.OperatingSystem operatingSystem, vg2 vg2Var) {
            vg2Var.e(PLATFORM_DESCRIPTOR, operatingSystem.getPlatform());
            vg2Var.a(VERSION_DESCRIPTOR, operatingSystem.getVersion());
            vg2Var.a(BUILDVERSION_DESCRIPTOR, operatingSystem.getBuildVersion());
            vg2Var.d(JAILBROKEN_DESCRIPTOR, operatingSystem.isJailbroken());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class CrashlyticsReportSessionUserEncoder implements ug2 {
        static final CrashlyticsReportSessionUserEncoder INSTANCE = new CrashlyticsReportSessionUserEncoder();
        private static final hz0 IDENTIFIER_DESCRIPTOR = hz0.a("identifier");

        private CrashlyticsReportSessionUserEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(CrashlyticsReport.Session.User user, vg2 vg2Var) {
            vg2Var.a(IDENTIFIER_DESCRIPTOR, user.getIdentifier());
        }
    }

    private AutoCrashlyticsReportEncoder() {
    }

    @Override // defpackage.hb0
    public void configure(jw0 jw0Var) {
        CrashlyticsReportEncoder crashlyticsReportEncoder = CrashlyticsReportEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.class, crashlyticsReportEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport.class, crashlyticsReportEncoder);
        CrashlyticsReportSessionEncoder crashlyticsReportSessionEncoder = CrashlyticsReportSessionEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.Session.class, crashlyticsReportSessionEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_Session.class, crashlyticsReportSessionEncoder);
        CrashlyticsReportSessionApplicationEncoder crashlyticsReportSessionApplicationEncoder = CrashlyticsReportSessionApplicationEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.Session.Application.class, crashlyticsReportSessionApplicationEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_Session_Application.class, crashlyticsReportSessionApplicationEncoder);
        CrashlyticsReportSessionApplicationOrganizationEncoder crashlyticsReportSessionApplicationOrganizationEncoder = CrashlyticsReportSessionApplicationOrganizationEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.Session.Application.Organization.class, crashlyticsReportSessionApplicationOrganizationEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_Session_Application_Organization.class, crashlyticsReportSessionApplicationOrganizationEncoder);
        CrashlyticsReportSessionUserEncoder crashlyticsReportSessionUserEncoder = CrashlyticsReportSessionUserEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.Session.User.class, crashlyticsReportSessionUserEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_Session_User.class, crashlyticsReportSessionUserEncoder);
        CrashlyticsReportSessionOperatingSystemEncoder crashlyticsReportSessionOperatingSystemEncoder = CrashlyticsReportSessionOperatingSystemEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.Session.OperatingSystem.class, crashlyticsReportSessionOperatingSystemEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_Session_OperatingSystem.class, crashlyticsReportSessionOperatingSystemEncoder);
        CrashlyticsReportSessionDeviceEncoder crashlyticsReportSessionDeviceEncoder = CrashlyticsReportSessionDeviceEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.Session.Device.class, crashlyticsReportSessionDeviceEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_Session_Device.class, crashlyticsReportSessionDeviceEncoder);
        CrashlyticsReportSessionEventEncoder crashlyticsReportSessionEventEncoder = CrashlyticsReportSessionEventEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.Session.Event.class, crashlyticsReportSessionEventEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_Session_Event.class, crashlyticsReportSessionEventEncoder);
        CrashlyticsReportSessionEventApplicationEncoder crashlyticsReportSessionEventApplicationEncoder = CrashlyticsReportSessionEventApplicationEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.Session.Event.Application.class, crashlyticsReportSessionEventApplicationEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_Session_Event_Application.class, crashlyticsReportSessionEventApplicationEncoder);
        CrashlyticsReportSessionEventApplicationExecutionEncoder crashlyticsReportSessionEventApplicationExecutionEncoder = CrashlyticsReportSessionEventApplicationExecutionEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.Session.Event.Application.Execution.class, crashlyticsReportSessionEventApplicationExecutionEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_Session_Event_Application_Execution.class, crashlyticsReportSessionEventApplicationExecutionEncoder);
        CrashlyticsReportSessionEventApplicationExecutionThreadEncoder crashlyticsReportSessionEventApplicationExecutionThreadEncoder = CrashlyticsReportSessionEventApplicationExecutionThreadEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.Session.Event.Application.Execution.Thread.class, crashlyticsReportSessionEventApplicationExecutionThreadEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.class, crashlyticsReportSessionEventApplicationExecutionThreadEncoder);
        CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder crashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder = CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.class, crashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.class, crashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder);
        CrashlyticsReportSessionEventApplicationExecutionExceptionEncoder crashlyticsReportSessionEventApplicationExecutionExceptionEncoder = CrashlyticsReportSessionEventApplicationExecutionExceptionEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.Session.Event.Application.Execution.Exception.class, crashlyticsReportSessionEventApplicationExecutionExceptionEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception.class, crashlyticsReportSessionEventApplicationExecutionExceptionEncoder);
        CrashlyticsReportApplicationExitInfoEncoder crashlyticsReportApplicationExitInfoEncoder = CrashlyticsReportApplicationExitInfoEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.ApplicationExitInfo.class, crashlyticsReportApplicationExitInfoEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_ApplicationExitInfo.class, crashlyticsReportApplicationExitInfoEncoder);
        CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder crashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder = CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.class, crashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_ApplicationExitInfo_BuildIdMappingForArch.class, crashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder);
        CrashlyticsReportSessionEventApplicationExecutionSignalEncoder crashlyticsReportSessionEventApplicationExecutionSignalEncoder = CrashlyticsReportSessionEventApplicationExecutionSignalEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.Session.Event.Application.Execution.Signal.class, crashlyticsReportSessionEventApplicationExecutionSignalEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal.class, crashlyticsReportSessionEventApplicationExecutionSignalEncoder);
        CrashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder crashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder = CrashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.class, crashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage.class, crashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder);
        CrashlyticsReportCustomAttributeEncoder crashlyticsReportCustomAttributeEncoder = CrashlyticsReportCustomAttributeEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.CustomAttribute.class, crashlyticsReportCustomAttributeEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_CustomAttribute.class, crashlyticsReportCustomAttributeEncoder);
        CrashlyticsReportSessionEventApplicationProcessDetailsEncoder crashlyticsReportSessionEventApplicationProcessDetailsEncoder = CrashlyticsReportSessionEventApplicationProcessDetailsEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.Session.Event.Application.ProcessDetails.class, crashlyticsReportSessionEventApplicationProcessDetailsEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_Session_Event_Application_ProcessDetails.class, crashlyticsReportSessionEventApplicationProcessDetailsEncoder);
        CrashlyticsReportSessionEventDeviceEncoder crashlyticsReportSessionEventDeviceEncoder = CrashlyticsReportSessionEventDeviceEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.Session.Event.Device.class, crashlyticsReportSessionEventDeviceEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_Session_Event_Device.class, crashlyticsReportSessionEventDeviceEncoder);
        CrashlyticsReportSessionEventLogEncoder crashlyticsReportSessionEventLogEncoder = CrashlyticsReportSessionEventLogEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.Session.Event.Log.class, crashlyticsReportSessionEventLogEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_Session_Event_Log.class, crashlyticsReportSessionEventLogEncoder);
        CrashlyticsReportSessionEventRolloutsStateEncoder crashlyticsReportSessionEventRolloutsStateEncoder = CrashlyticsReportSessionEventRolloutsStateEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.Session.Event.RolloutsState.class, crashlyticsReportSessionEventRolloutsStateEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_Session_Event_RolloutsState.class, crashlyticsReportSessionEventRolloutsStateEncoder);
        CrashlyticsReportSessionEventRolloutAssignmentEncoder crashlyticsReportSessionEventRolloutAssignmentEncoder = CrashlyticsReportSessionEventRolloutAssignmentEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.Session.Event.RolloutAssignment.class, crashlyticsReportSessionEventRolloutAssignmentEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment.class, crashlyticsReportSessionEventRolloutAssignmentEncoder);
        CrashlyticsReportSessionEventRolloutAssignmentRolloutVariantEncoder crashlyticsReportSessionEventRolloutAssignmentRolloutVariantEncoder = CrashlyticsReportSessionEventRolloutAssignmentRolloutVariantEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant.class, crashlyticsReportSessionEventRolloutAssignmentRolloutVariantEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment_RolloutVariant.class, crashlyticsReportSessionEventRolloutAssignmentRolloutVariantEncoder);
        CrashlyticsReportFilesPayloadEncoder crashlyticsReportFilesPayloadEncoder = CrashlyticsReportFilesPayloadEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.FilesPayload.class, crashlyticsReportFilesPayloadEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_FilesPayload.class, crashlyticsReportFilesPayloadEncoder);
        CrashlyticsReportFilesPayloadFileEncoder crashlyticsReportFilesPayloadFileEncoder = CrashlyticsReportFilesPayloadFileEncoder.INSTANCE;
        jw0Var.a(CrashlyticsReport.FilesPayload.File.class, crashlyticsReportFilesPayloadFileEncoder);
        jw0Var.a(AutoValue_CrashlyticsReport_FilesPayload_File.class, crashlyticsReportFilesPayloadFileEncoder);
    }
}
