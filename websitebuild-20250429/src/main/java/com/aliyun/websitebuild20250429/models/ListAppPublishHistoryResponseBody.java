// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class ListAppPublishHistoryResponseBody extends TeaModel {
    /**
     * <p>The detailed reason for the access denial.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>Indicates whether retries are allowed.</p>
     * 
     * <strong>example:</strong>
     * <p>False</p>
     */
    @NameInMap("AllowRetry")
    public Boolean allowRetry;

    /**
     * <p>The name of the frontend application.</p>
     * 
     * <strong>example:</strong>
     * <p>spring-cloud-b</p>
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
     * <p>The dynamic message. This parameter is currently unused and can be ignored.</p>
     * 
     * <strong>example:</strong>
     * <p>abc</p>
     */
    @NameInMap("DynamicMessage")
    public String dynamicMessage;

    /**
     * <p>The error parameters.</p>
     */
    @NameInMap("ErrorArgs")
    public java.util.List<?> errorArgs;

    /**
     * <p>The number of results to return per query. Valid values: 10 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The data table module.</p>
     * <ul>
     * <li><p>ABTest: experiment data table</p>
     * </li>
     * <li><p>ExperimentTool: experiment tool table</p>
     * </li>
     * <li><p>DataDiagnosis: data diagnostics</p>
     * </li>
     * </ul>
     */
    @NameInMap("Module")
    public ListAppPublishHistoryResponseBodyModule module;

    /**
     * <p>The token used to start the next query. This parameter is empty if no more results are available.</p>
     * 
     * <strong>example:</strong>
     * <p>0l45bkwM022Dt+rOvPi/oQ==</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The unique identifier of the request.</p>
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

    public static ListAppPublishHistoryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAppPublishHistoryResponseBody self = new ListAppPublishHistoryResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAppPublishHistoryResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public ListAppPublishHistoryResponseBody setAllowRetry(Boolean allowRetry) {
        this.allowRetry = allowRetry;
        return this;
    }
    public Boolean getAllowRetry() {
        return this.allowRetry;
    }

    public ListAppPublishHistoryResponseBody setAppName(String appName) {
        this.appName = appName;
        return this;
    }
    public String getAppName() {
        return this.appName;
    }

    public ListAppPublishHistoryResponseBody setDynamicCode(String dynamicCode) {
        this.dynamicCode = dynamicCode;
        return this;
    }
    public String getDynamicCode() {
        return this.dynamicCode;
    }

    public ListAppPublishHistoryResponseBody setDynamicMessage(String dynamicMessage) {
        this.dynamicMessage = dynamicMessage;
        return this;
    }
    public String getDynamicMessage() {
        return this.dynamicMessage;
    }

    public ListAppPublishHistoryResponseBody setErrorArgs(java.util.List<?> errorArgs) {
        this.errorArgs = errorArgs;
        return this;
    }
    public java.util.List<?> getErrorArgs() {
        return this.errorArgs;
    }

    public ListAppPublishHistoryResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAppPublishHistoryResponseBody setModule(ListAppPublishHistoryResponseBodyModule module) {
        this.module = module;
        return this;
    }
    public ListAppPublishHistoryResponseBodyModule getModule() {
        return this.module;
    }

    public ListAppPublishHistoryResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAppPublishHistoryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListAppPublishHistoryResponseBody setRootErrorCode(String rootErrorCode) {
        this.rootErrorCode = rootErrorCode;
        return this;
    }
    public String getRootErrorCode() {
        return this.rootErrorCode;
    }

    public ListAppPublishHistoryResponseBody setRootErrorMsg(String rootErrorMsg) {
        this.rootErrorMsg = rootErrorMsg;
        return this;
    }
    public String getRootErrorMsg() {
        return this.rootErrorMsg;
    }

    public ListAppPublishHistoryResponseBody setSynchro(Boolean synchro) {
        this.synchro = synchro;
        return this;
    }
    public Boolean getSynchro() {
        return this.synchro;
    }

    public static class ListAppPublishHistoryResponseBodyModuleHistory extends TeaModel {
        /**
         * <p>The SHA-256 digest of the build artifact, starting with sha256:.</p>
         * 
         * <strong>example:</strong>
         * <p>sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
         */
        @NameInMap("ArtifactDigest")
        public String artifactDigest;

        /**
         * <p>The review order ID returned after WeChat accepts the review submission for the candidate. This field is returned as a string.</p>
         * 
         * <strong>example:</strong>
         * <p>123456789</p>
         */
        @NameInMap("AuditId")
        public String auditId;

        /**
         * <p>The ID of the binding record generated after the server associates the upload ticket with the artifact.</p>
         * 
         * <strong>example:</strong>
         * <p>bind-123e4567-e89b-42d3-a456-426614174000</p>
         */
        @NameInMap("BindingId")
        public String bindingId;

        /**
         * <p>Indicates whether quick rollback is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("CanQuickRevert")
        public String canQuickRevert;

        /**
         * <p>The ID of the WeChat mini program candidate version bound to the publish order.</p>
         * 
         * <strong>example:</strong>
         * <p>cand-123e4567-e89b-42d3-a456-426614174000</p>
         */
        @NameInMap("CandidateId")
        public String candidateId;

        /**
         * <p>The current status of the candidate version. A value of PENDING_CONFIRMATION indicates that the version is prepared and pending user confirmation.</p>
         * 
         * <strong>example:</strong>
         * <p>PENDING_CONFIRMATION</p>
         */
        @NameInMap("CandidateStatus")
        public String candidateStatus;

        /**
         * <p>The hash value of the code commit.</p>
         * 
         * <strong>example:</strong>
         * <p>890243d5977e74d80eebd4734f7b05f626f84cb1</p>
         */
        @NameInMap("CommitHash")
        public String commitHash;

        /**
         * <p>The current step number.</p>
         * 
         * <strong>example:</strong>
         * <p>PRE_CHECK</p>
         */
        @NameInMap("CurrentStep")
        public String currentStep;

        /**
         * <p>The code of the current publish step.</p>
         * 
         * <strong>example:</strong>
         * <p>INIT</p>
         */
        @NameInMap("CurrentStepCode")
        public String currentStepCode;

        /**
         * <p>The deployment channel.</p>
         * 
         * <strong>example:</strong>
         * <p>PC</p>
         */
        @NameInMap("DeployChannel")
        public String deployChannel;

        /**
         * <p>The application description.</p>
         * 
         * <strong>example:</strong>
         * <p>PSKB</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The publish process.</p>
         * 
         * <strong>example:</strong>
         * <p>error</p>
         */
        @NameInMap("ErrorStep")
        public String errorStep;

        /**
         * <p>The code of the publish step where the error occurred.</p>
         * 
         * <strong>example:</strong>
         * <p>BUILDING</p>
         */
        @NameInMap("ErrorStepCode")
        public String errorStepCode;

        /**
         * <p>Indicates whether the operation is completed.</p>
         */
        @NameInMap("IsFinish")
        public Boolean isFinish;

        /**
         * <p>Indicates whether the resource allocation for the financial unit is successful. Valid values:</p>
         * <ul>
         * <li>true: The allocation is successful.</li>
         * <li>false: The allocation fails.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        @NameInMap("IsSuccess")
        public Boolean isSuccess;

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("Msg")
        public String msg;

        /**
         * <p>The sort type, such as ASC or DESC.</p>
         * 
         * <strong>example:</strong>
         * <p>DESC</p>
         */
        @NameInMap("OrderType")
        public String orderType;

        /**
         * <p>The code of the publish order type.</p>
         * 
         * <strong>example:</strong>
         * <p>DEPLOY</p>
         */
        @NameInMap("OrderTypeCode")
        public String orderTypeCode;

        /**
         * <p>The transcoding progress.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("Percent")
        public Integer percent;

        /**
         * <p>The AppID of the WeChat mini program bound to this release.</p>
         * 
         * <strong>example:</strong>
         * <p>wx0000000000000000</p>
         */
        @NameInMap("PlatformAppid")
        public String platformAppid;

        /**
         * <p>The plugin declaration fingerprint of the candidate, used to verify whether the declaration remains consistent upon confirmation.</p>
         * 
         * <strong>example:</strong>
         * <p>sha256:cccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccc</p>
         */
        @NameInMap("PluginDeclarationHash")
        public String pluginDeclarationHash;

        /**
         * <p>The plugin declaration detection status of the artifact. A value of NO_PLUGINS_CONFIRMED indicates that the detection is completed and no plugin declarations are found.</p>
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
         * <p>The version check value of the current privacy statement, used to check whether the corresponding privacy statement has changed upon confirmation.</p>
         * 
         * <strong>example:</strong>
         * <p>sha256:bbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbb</p>
         */
        @NameInMap("PrivacyRevision")
        public String privacyRevision;

        /**
         * <p>The structured diagnostics of the publish process. This field is a JSON string and can be used to display categorized faults and corresponding actions.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;schema&quot;:&quot;wxz.weapp-diagnostic/v1&quot;,&quot;stage&quot;:&quot;WECHAT_UPLOAD&quot;,&quot;reason&quot;:&quot;UPLOAD_UNKNOWN&quot;,&quot;action&quot;:&quot;CHECK_STATUS&quot;,&quot;title&quot;:&quot;Upload result pending verification&quot;,&quot;summary&quot;:&quot;Query the status of the original publish order first.&quot;}</p>
         */
        @NameInMap("PublishDiagnostics")
        public String publishDiagnostics;

        /**
         * <p>The publish purpose. A value of PREVIEW indicates the WeChat trial version, and PROD indicates the official release.</p>
         * 
         * <strong>example:</strong>
         * <p>PROD</p>
         */
        @NameInMap("PublishEnv")
        public String publishEnv;

        /**
         * <p>The publish number.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("PublishNumber")
        public String publishNumber;

        /**
         * <p>The publish order ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("PublishOrderId")
        public Long publishOrderId;

        /**
         * <p>The publish time, in the UTC format yyyy-MM-dd&quot;T&quot;HH:mm:ss.SSS&quot;Z&quot;.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mm:ss.SSSZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026</p>
         */
        @NameInMap("PublishTime")
        public String publishTime;

        /**
         * <p>The readback status of the WeChat privacy statement. A value of READY indicates that the readback is ready.</p>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        @NameInMap("ReadbackStatus")
        public String readbackStatus;

        /**
         * <p>The list of publish step codes.</p>
         */
        @NameInMap("StepCodes")
        public java.util.List<String> stepCodes;

        /**
         * <p>The specific configurations of the component.</p>
         */
        @NameInMap("Steps")
        public java.util.List<String> steps;

        /**
         * <p>The publish subchannel.</p>
         * 
         * <strong>example:</strong>
         * <p>wx0123456789abcdef</p>
         */
        @NameInMap("Subchannel")
        public String subchannel;

        /**
         * <p>The processing status of the review submission intent. A value of SUBMITTED indicates that WeChat has accepted the review submission.</p>
         * 
         * <strong>example:</strong>
         * <p>SUBMITTED</p>
         */
        @NameInMap("SubmitIntentStatus")
        public String submitIntentStatus;

        /**
         * <p>The latest update time of the publish status, in the Unix timestamp format in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1795363200000</p>
         */
        @NameInMap("UpdatedAt")
        public Long updatedAt;

        /**
         * <p>The ID of the attempt record used to distinguish different upload executions under the same candidate.</p>
         * 
         * <strong>example:</strong>
         * <p>attempt-123e4567-e89b-42d3-a456-426614174000</p>
         */
        @NameInMap("UploadAttemptId")
        public String uploadAttemptId;

        /**
         * <p>The upload lease state for this upload. A value of RELEASED indicates that the lease is released.</p>
         * 
         * <strong>example:</strong>
         * <p>RELEASED</p>
         */
        @NameInMap("UploadLeaseState")
        public String uploadLeaseState;

        /**
         * <p>The sequence number of the upload for the same WeChat mini program, used to verify the upload corresponding to the candidate.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("UploadSequence")
        public Long uploadSequence;

        /**
         * <p>The processing status of the upload ticket for this upload. A value of UPLOADED indicates that the upload corresponding to the ticket is confirmed as completed.</p>
         * 
         * <strong>example:</strong>
         * <p>UPLOADED</p>
         */
        @NameInMap("UploadTicketState")
        public String uploadTicketState;

        public static ListAppPublishHistoryResponseBodyModuleHistory build(java.util.Map<String, ?> map) throws Exception {
            ListAppPublishHistoryResponseBodyModuleHistory self = new ListAppPublishHistoryResponseBodyModuleHistory();
            return TeaModel.build(map, self);
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setArtifactDigest(String artifactDigest) {
            this.artifactDigest = artifactDigest;
            return this;
        }
        public String getArtifactDigest() {
            return this.artifactDigest;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setAuditId(String auditId) {
            this.auditId = auditId;
            return this;
        }
        public String getAuditId() {
            return this.auditId;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setBindingId(String bindingId) {
            this.bindingId = bindingId;
            return this;
        }
        public String getBindingId() {
            return this.bindingId;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setCanQuickRevert(String canQuickRevert) {
            this.canQuickRevert = canQuickRevert;
            return this;
        }
        public String getCanQuickRevert() {
            return this.canQuickRevert;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setCandidateId(String candidateId) {
            this.candidateId = candidateId;
            return this;
        }
        public String getCandidateId() {
            return this.candidateId;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setCandidateStatus(String candidateStatus) {
            this.candidateStatus = candidateStatus;
            return this;
        }
        public String getCandidateStatus() {
            return this.candidateStatus;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setCommitHash(String commitHash) {
            this.commitHash = commitHash;
            return this;
        }
        public String getCommitHash() {
            return this.commitHash;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setCurrentStep(String currentStep) {
            this.currentStep = currentStep;
            return this;
        }
        public String getCurrentStep() {
            return this.currentStep;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setCurrentStepCode(String currentStepCode) {
            this.currentStepCode = currentStepCode;
            return this;
        }
        public String getCurrentStepCode() {
            return this.currentStepCode;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setDeployChannel(String deployChannel) {
            this.deployChannel = deployChannel;
            return this;
        }
        public String getDeployChannel() {
            return this.deployChannel;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setErrorStep(String errorStep) {
            this.errorStep = errorStep;
            return this;
        }
        public String getErrorStep() {
            return this.errorStep;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setErrorStepCode(String errorStepCode) {
            this.errorStepCode = errorStepCode;
            return this;
        }
        public String getErrorStepCode() {
            return this.errorStepCode;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setIsFinish(Boolean isFinish) {
            this.isFinish = isFinish;
            return this;
        }
        public Boolean getIsFinish() {
            return this.isFinish;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setIsSuccess(Boolean isSuccess) {
            this.isSuccess = isSuccess;
            return this;
        }
        public Boolean getIsSuccess() {
            return this.isSuccess;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setMsg(String msg) {
            this.msg = msg;
            return this;
        }
        public String getMsg() {
            return this.msg;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setOrderType(String orderType) {
            this.orderType = orderType;
            return this;
        }
        public String getOrderType() {
            return this.orderType;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setOrderTypeCode(String orderTypeCode) {
            this.orderTypeCode = orderTypeCode;
            return this;
        }
        public String getOrderTypeCode() {
            return this.orderTypeCode;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setPercent(Integer percent) {
            this.percent = percent;
            return this;
        }
        public Integer getPercent() {
            return this.percent;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setPlatformAppid(String platformAppid) {
            this.platformAppid = platformAppid;
            return this;
        }
        public String getPlatformAppid() {
            return this.platformAppid;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setPluginDeclarationHash(String pluginDeclarationHash) {
            this.pluginDeclarationHash = pluginDeclarationHash;
            return this;
        }
        public String getPluginDeclarationHash() {
            return this.pluginDeclarationHash;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setPluginState(String pluginState) {
            this.pluginState = pluginState;
            return this;
        }
        public String getPluginState() {
            return this.pluginState;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setPrivacyDraftId(String privacyDraftId) {
            this.privacyDraftId = privacyDraftId;
            return this;
        }
        public String getPrivacyDraftId() {
            return this.privacyDraftId;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setPrivacyRevision(String privacyRevision) {
            this.privacyRevision = privacyRevision;
            return this;
        }
        public String getPrivacyRevision() {
            return this.privacyRevision;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setPublishDiagnostics(String publishDiagnostics) {
            this.publishDiagnostics = publishDiagnostics;
            return this;
        }
        public String getPublishDiagnostics() {
            return this.publishDiagnostics;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setPublishEnv(String publishEnv) {
            this.publishEnv = publishEnv;
            return this;
        }
        public String getPublishEnv() {
            return this.publishEnv;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setPublishNumber(String publishNumber) {
            this.publishNumber = publishNumber;
            return this;
        }
        public String getPublishNumber() {
            return this.publishNumber;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setPublishOrderId(Long publishOrderId) {
            this.publishOrderId = publishOrderId;
            return this;
        }
        public Long getPublishOrderId() {
            return this.publishOrderId;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setPublishTime(String publishTime) {
            this.publishTime = publishTime;
            return this;
        }
        public String getPublishTime() {
            return this.publishTime;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setReadbackStatus(String readbackStatus) {
            this.readbackStatus = readbackStatus;
            return this;
        }
        public String getReadbackStatus() {
            return this.readbackStatus;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setStepCodes(java.util.List<String> stepCodes) {
            this.stepCodes = stepCodes;
            return this;
        }
        public java.util.List<String> getStepCodes() {
            return this.stepCodes;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setSteps(java.util.List<String> steps) {
            this.steps = steps;
            return this;
        }
        public java.util.List<String> getSteps() {
            return this.steps;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setSubchannel(String subchannel) {
            this.subchannel = subchannel;
            return this;
        }
        public String getSubchannel() {
            return this.subchannel;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setSubmitIntentStatus(String submitIntentStatus) {
            this.submitIntentStatus = submitIntentStatus;
            return this;
        }
        public String getSubmitIntentStatus() {
            return this.submitIntentStatus;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setUpdatedAt(Long updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public Long getUpdatedAt() {
            return this.updatedAt;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setUploadAttemptId(String uploadAttemptId) {
            this.uploadAttemptId = uploadAttemptId;
            return this;
        }
        public String getUploadAttemptId() {
            return this.uploadAttemptId;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setUploadLeaseState(String uploadLeaseState) {
            this.uploadLeaseState = uploadLeaseState;
            return this;
        }
        public String getUploadLeaseState() {
            return this.uploadLeaseState;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setUploadSequence(Long uploadSequence) {
            this.uploadSequence = uploadSequence;
            return this;
        }
        public Long getUploadSequence() {
            return this.uploadSequence;
        }

        public ListAppPublishHistoryResponseBodyModuleHistory setUploadTicketState(String uploadTicketState) {
            this.uploadTicketState = uploadTicketState;
            return this;
        }
        public String getUploadTicketState() {
            return this.uploadTicketState;
        }

    }

    public static class ListAppPublishHistoryResponseBodyModule extends TeaModel {
        /**
         * <p>The ID of the current publish order.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("CurrentPublishOrderId")
        public Long currentPublishOrderId;

        /**
         * <p>Indicates whether to display the history of applying alert templates to application groups. Valid values:</p>
         * <ul>
         * <li><p>true: Display.</p>
         * </li>
         * <li><p>false: Do not display. This is the default value.</p>
         * </li>
         * </ul>
         */
        @NameInMap("History")
        public java.util.List<ListAppPublishHistoryResponseBodyModuleHistory> history;

        /**
         * <p>The page number. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNum")
        public Integer pageNum;

        /**
         * <p>The page size.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Total")
        public Integer total;

        public static ListAppPublishHistoryResponseBodyModule build(java.util.Map<String, ?> map) throws Exception {
            ListAppPublishHistoryResponseBodyModule self = new ListAppPublishHistoryResponseBodyModule();
            return TeaModel.build(map, self);
        }

        public ListAppPublishHistoryResponseBodyModule setCurrentPublishOrderId(Long currentPublishOrderId) {
            this.currentPublishOrderId = currentPublishOrderId;
            return this;
        }
        public Long getCurrentPublishOrderId() {
            return this.currentPublishOrderId;
        }

        public ListAppPublishHistoryResponseBodyModule setHistory(java.util.List<ListAppPublishHistoryResponseBodyModuleHistory> history) {
            this.history = history;
            return this;
        }
        public java.util.List<ListAppPublishHistoryResponseBodyModuleHistory> getHistory() {
            return this.history;
        }

        public ListAppPublishHistoryResponseBodyModule setPageNum(Integer pageNum) {
            this.pageNum = pageNum;
            return this;
        }
        public Integer getPageNum() {
            return this.pageNum;
        }

        public ListAppPublishHistoryResponseBodyModule setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListAppPublishHistoryResponseBodyModule setTotal(Integer total) {
            this.total = total;
            return this;
        }
        public Integer getTotal() {
            return this.total;
        }

    }

}
