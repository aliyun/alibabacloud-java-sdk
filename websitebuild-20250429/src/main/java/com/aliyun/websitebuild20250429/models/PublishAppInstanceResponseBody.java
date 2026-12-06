// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class PublishAppInstanceResponseBody extends TeaModel {
    /**
     * <p>The access denied details.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>Specifies whether retries are allowed.</p>
     * 
     * <strong>example:</strong>
     * <p>False</p>
     */
    @NameInMap("AllowRetry")
    public Boolean allowRetry;

    /**
     * <p>The application name.</p>
     * 
     * <strong>example:</strong>
     * <p>dewuApp</p>
     */
    @NameInMap("AppName")
    public String appName;

    /**
     * <p>The dynamic error code.</p>
     * 
     * <strong>example:</strong>
     * <p>ERROR-oo1</p>
     */
    @NameInMap("DynamicCode")
    public String dynamicCode;

    /**
     * <p>The dynamic message. This parameter is not used and can be ignored.</p>
     * 
     * <strong>example:</strong>
     * <p>SYSTEM_ERROR</p>
     */
    @NameInMap("DynamicMessage")
    public String dynamicMessage;

    /**
     * <p>The returned error parameters.</p>
     */
    @NameInMap("ErrorArgs")
    public java.util.List<?> errorArgs;

    /**
     * <p>The response data.</p>
     */
    @NameInMap("Module")
    public PublishAppInstanceResponseBodyModule module;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>6C6B99AC-39EC-5350-874C-204128C905E6</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>SYSTEM.ERROR</p>
     */
    @NameInMap("RootErrorCode")
    public String rootErrorCode;

    /**
     * <p>The exception message.</p>
     * 
     * <strong>example:</strong>
     * <p>System exception</p>
     */
    @NameInMap("RootErrorMsg")
    public String rootErrorMsg;

    /**
     * <p>The reserved parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("Synchro")
    public Boolean synchro;

    public static PublishAppInstanceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        PublishAppInstanceResponseBody self = new PublishAppInstanceResponseBody();
        return TeaModel.build(map, self);
    }

    public PublishAppInstanceResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public PublishAppInstanceResponseBody setAllowRetry(Boolean allowRetry) {
        this.allowRetry = allowRetry;
        return this;
    }
    public Boolean getAllowRetry() {
        return this.allowRetry;
    }

    public PublishAppInstanceResponseBody setAppName(String appName) {
        this.appName = appName;
        return this;
    }
    public String getAppName() {
        return this.appName;
    }

    public PublishAppInstanceResponseBody setDynamicCode(String dynamicCode) {
        this.dynamicCode = dynamicCode;
        return this;
    }
    public String getDynamicCode() {
        return this.dynamicCode;
    }

    public PublishAppInstanceResponseBody setDynamicMessage(String dynamicMessage) {
        this.dynamicMessage = dynamicMessage;
        return this;
    }
    public String getDynamicMessage() {
        return this.dynamicMessage;
    }

    public PublishAppInstanceResponseBody setErrorArgs(java.util.List<?> errorArgs) {
        this.errorArgs = errorArgs;
        return this;
    }
    public java.util.List<?> getErrorArgs() {
        return this.errorArgs;
    }

    public PublishAppInstanceResponseBody setModule(PublishAppInstanceResponseBodyModule module) {
        this.module = module;
        return this;
    }
    public PublishAppInstanceResponseBodyModule getModule() {
        return this.module;
    }

    public PublishAppInstanceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public PublishAppInstanceResponseBody setRootErrorCode(String rootErrorCode) {
        this.rootErrorCode = rootErrorCode;
        return this;
    }
    public String getRootErrorCode() {
        return this.rootErrorCode;
    }

    public PublishAppInstanceResponseBody setRootErrorMsg(String rootErrorMsg) {
        this.rootErrorMsg = rootErrorMsg;
        return this;
    }
    public String getRootErrorMsg() {
        return this.rootErrorMsg;
    }

    public PublishAppInstanceResponseBody setSynchro(Boolean synchro) {
        this.synchro = synchro;
        return this;
    }
    public Boolean getSynchro() {
        return this.synchro;
    }

    public static class PublishAppInstanceResponseBodyModule extends TeaModel {
        /**
         * <p>The SHA-256 digest of the build artifact for this release. The value starts with sha256:.</p>
         * 
         * <strong>example:</strong>
         * <p>sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
         */
        @NameInMap("ArtifactDigest")
        public String artifactDigest;

        /**
         * <p>The audit order ID returned after WeChat accepts the submission for this candidate. This field is returned as a string.</p>
         * 
         * <strong>example:</strong>
         * <p>123456789</p>
         */
        @NameInMap("AuditId")
        public String auditId;

        /**
         * <p>The ID of the WeChat mini program candidate version bound to the publish order.</p>
         * 
         * <strong>example:</strong>
         * <p>cand-123e4567-e89b-42d3-a456-426614174000</p>
         */
        @NameInMap("CandidateId")
        public String candidateId;

        /**
         * <p>The current status of the candidate version. PENDING_CONFIRMATION indicates that the version is prepared and pending user confirmation.</p>
         * 
         * <strong>example:</strong>
         * <p>PENDING_CONFIRMATION</p>
         */
        @NameInMap("CandidateStatus")
        public String candidateStatus;

        /**
         * <p>The Git commit hash used for this build.</p>
         * 
         * <strong>example:</strong>
         * <p>0123456789abcdef0123456789abcdef01234567</p>
         */
        @NameInMap("CommitHash")
        public String commitHash;

        /**
         * <p>The WeChat mini program AppID bound to this release.</p>
         * 
         * <strong>example:</strong>
         * <p>wx0000000000000000</p>
         */
        @NameInMap("PlatformAppid")
        public String platformAppid;

        /**
         * <p>The plugin declaration fingerprint of this candidate, used to verify whether the declarations remain consistent upon confirmation.</p>
         * 
         * <strong>example:</strong>
         * <p>sha256:cccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccc</p>
         */
        @NameInMap("PluginDeclarationHash")
        public String pluginDeclarationHash;

        /**
         * <p>The plugin declaration detection status of this artifact. NO_PLUGINS_CONFIRMED indicates that the detection is complete and no plugin declarations are found.</p>
         * 
         * <strong>example:</strong>
         * <p>NO_PLUGINS_CONFIRMED</p>
         */
        @NameInMap("PluginState")
        public String pluginState;

        /**
         * <p>The ID of the privacy statement draft associated with the current candidate.</p>
         * 
         * <strong>example:</strong>
         * <p>draft-123e4567-e89b-42d3-a456-426614174000</p>
         */
        @NameInMap("PrivacyDraftId")
        public String privacyDraftId;

        /**
         * <p>The version check value of the current privacy statement, used to verify whether the corresponding privacy statement has changed upon confirmation.</p>
         * 
         * <strong>example:</strong>
         * <p>sha256:bbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbb</p>
         */
        @NameInMap("PrivacyRevision")
        public String privacyRevision;

        /**
         * <p>The publish environment. PREVIEW indicates the WeChat trial version, and PROD indicates the official release.</p>
         * 
         * <strong>example:</strong>
         * <p>PROD</p>
         */
        @NameInMap("PublishEnv")
        public String publishEnv;

        /**
         * <p>The version number used for this publish task.</p>
         * 
         * <strong>example:</strong>
         * <p>v1.0.0</p>
         */
        @NameInMap("PublishNumber")
        public String publishNumber;

        /**
         * <p>The publish order ID.</p>
         * 
         * <strong>example:</strong>
         * <p>231</p>
         */
        @NameInMap("PublishOrderId")
        public Long publishOrderId;

        /**
         * <p>The readback status of the WeChat privacy statement. READY indicates that the readback is ready.</p>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        @NameInMap("ReadbackStatus")
        public String readbackStatus;

        /**
         * <p>The processing status of the submission intent. SUBMITTED indicates that WeChat has accepted the submission for review.</p>
         * 
         * <strong>example:</strong>
         * <p>SUBMITTED</p>
         */
        @NameInMap("SubmitIntentStatus")
        public String submitIntentStatus;

        /**
         * <p>The last update time of the publish status, in UNIX timestamp format and measured in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1795363200000</p>
         */
        @NameInMap("UpdatedAt")
        public Long updatedAt;

        /**
         * <p>The sequence number of uploads for the same WeChat mini program, used to verify the upload corresponding to this candidate.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("UploadSequence")
        public Long uploadSequence;

        public static PublishAppInstanceResponseBodyModule build(java.util.Map<String, ?> map) throws Exception {
            PublishAppInstanceResponseBodyModule self = new PublishAppInstanceResponseBodyModule();
            return TeaModel.build(map, self);
        }

        public PublishAppInstanceResponseBodyModule setArtifactDigest(String artifactDigest) {
            this.artifactDigest = artifactDigest;
            return this;
        }
        public String getArtifactDigest() {
            return this.artifactDigest;
        }

        public PublishAppInstanceResponseBodyModule setAuditId(String auditId) {
            this.auditId = auditId;
            return this;
        }
        public String getAuditId() {
            return this.auditId;
        }

        public PublishAppInstanceResponseBodyModule setCandidateId(String candidateId) {
            this.candidateId = candidateId;
            return this;
        }
        public String getCandidateId() {
            return this.candidateId;
        }

        public PublishAppInstanceResponseBodyModule setCandidateStatus(String candidateStatus) {
            this.candidateStatus = candidateStatus;
            return this;
        }
        public String getCandidateStatus() {
            return this.candidateStatus;
        }

        public PublishAppInstanceResponseBodyModule setCommitHash(String commitHash) {
            this.commitHash = commitHash;
            return this;
        }
        public String getCommitHash() {
            return this.commitHash;
        }

        public PublishAppInstanceResponseBodyModule setPlatformAppid(String platformAppid) {
            this.platformAppid = platformAppid;
            return this;
        }
        public String getPlatformAppid() {
            return this.platformAppid;
        }

        public PublishAppInstanceResponseBodyModule setPluginDeclarationHash(String pluginDeclarationHash) {
            this.pluginDeclarationHash = pluginDeclarationHash;
            return this;
        }
        public String getPluginDeclarationHash() {
            return this.pluginDeclarationHash;
        }

        public PublishAppInstanceResponseBodyModule setPluginState(String pluginState) {
            this.pluginState = pluginState;
            return this;
        }
        public String getPluginState() {
            return this.pluginState;
        }

        public PublishAppInstanceResponseBodyModule setPrivacyDraftId(String privacyDraftId) {
            this.privacyDraftId = privacyDraftId;
            return this;
        }
        public String getPrivacyDraftId() {
            return this.privacyDraftId;
        }

        public PublishAppInstanceResponseBodyModule setPrivacyRevision(String privacyRevision) {
            this.privacyRevision = privacyRevision;
            return this;
        }
        public String getPrivacyRevision() {
            return this.privacyRevision;
        }

        public PublishAppInstanceResponseBodyModule setPublishEnv(String publishEnv) {
            this.publishEnv = publishEnv;
            return this;
        }
        public String getPublishEnv() {
            return this.publishEnv;
        }

        public PublishAppInstanceResponseBodyModule setPublishNumber(String publishNumber) {
            this.publishNumber = publishNumber;
            return this;
        }
        public String getPublishNumber() {
            return this.publishNumber;
        }

        public PublishAppInstanceResponseBodyModule setPublishOrderId(Long publishOrderId) {
            this.publishOrderId = publishOrderId;
            return this;
        }
        public Long getPublishOrderId() {
            return this.publishOrderId;
        }

        public PublishAppInstanceResponseBodyModule setReadbackStatus(String readbackStatus) {
            this.readbackStatus = readbackStatus;
            return this;
        }
        public String getReadbackStatus() {
            return this.readbackStatus;
        }

        public PublishAppInstanceResponseBodyModule setSubmitIntentStatus(String submitIntentStatus) {
            this.submitIntentStatus = submitIntentStatus;
            return this;
        }
        public String getSubmitIntentStatus() {
            return this.submitIntentStatus;
        }

        public PublishAppInstanceResponseBodyModule setUpdatedAt(Long updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public Long getUpdatedAt() {
            return this.updatedAt;
        }

        public PublishAppInstanceResponseBodyModule setUploadSequence(Long uploadSequence) {
            this.uploadSequence = uploadSequence;
            return this;
        }
        public Long getUploadSequence() {
            return this.uploadSequence;
        }

    }

}
