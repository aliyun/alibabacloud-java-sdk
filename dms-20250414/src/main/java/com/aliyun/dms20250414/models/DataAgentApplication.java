// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms20250414.models;

import com.aliyun.tea.*;

public class DataAgentApplication extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>avgwuxxxxxxxxhldt7el9</p>
     */
    @NameInMap("AgentId")
    public String agentId;

    /**
     * <strong>example:</strong>
     * <p>ac6izw6xxxxxxxxxxx3ulya0d</p>
     */
    @NameInMap("AppId")
    public String appId;

    /**
     * <strong>example:</strong>
     * <p>test-app-name</p>
     */
    @NameInMap("AppName")
    public String appName;

    /**
     * <strong>example:</strong>
     * <p><a href="https://abc123.app.pre.datapaw-app.cloud">https://abc123.app.pre.datapaw-app.cloud</a></p>
     */
    @NameInMap("AppUrl")
    public String appUrl;

    /**
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("ApplicationExtraInfo")
    public String applicationExtraInfo;

    /**
     * <strong>example:</strong>
     * <p>6</p>
     */
    @NameInMap("ApplicationRevision")
    public Long applicationRevision;

    /**
     * <strong>example:</strong>
     * <p>SCRIPT_EXIT_FAILED</p>
     */
    @NameInMap("AvailabilityErrorCode")
    public String availabilityErrorCode;

    /**
     * <strong>example:</strong>
     * <p>stage=script, exitCode=2</p>
     */
    @NameInMap("AvailabilityErrorMessage")
    public String availabilityErrorMessage;

    /**
     * <strong>example:</strong>
     * <p>test-name</p>
     */
    @NameInMap("CreatorName")
    public String creatorName;

    /**
     * <strong>example:</strong>
     * <p>30031588888885853</p>
     */
    @NameInMap("CreatorUid")
    public String creatorUid;

    /**
     * <strong>example:</strong>
     * <p>this is a test application</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <strong>example:</strong>
     * <p>2026-09-12T10:40:12.000+00:00</p>
     */
    @NameInMap("GmtCreated")
    public String gmtCreated;

    /**
     * <strong>example:</strong>
     * <p>2026-09-12T10:40:12.000+00:00</p>
     */
    @NameInMap("GmtModified")
    public String gmtModified;

    @NameInMap("LastRequest")
    public DataAgentApplicationLastRequest lastRequest;

    /**
     * <strong>example:</strong>
     * <p>1673828888852166</p>
     */
    @NameInMap("MainUid")
    public String mainUid;

    /**
     * <strong>example:</strong>
     * <p>single</p>
     */
    @NameInMap("NetworkMode")
    public String networkMode;

    /**
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ObservationStale")
    public Boolean observationStale;

    /**
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("PublicAccessEnabled")
    public Boolean publicAccessEnabled;

    /**
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Ready")
    public Boolean ready;

    /**
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("Region")
    public String region;

    /**
     * <strong>example:</strong>
     * <p>sg-example</p>
     */
    @NameInMap("SecurityGroupId")
    public String securityGroupId;

    /**
     * <strong>example:</strong>
     * <p>axc3lsxxxxxxxxxdapwe</p>
     */
    @NameInMap("SessionId")
    public String sessionId;

    /**
     * <strong>example:</strong>
     * <p>REGISTERED</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <strong>example:</strong>
     * <p>vsw-example</p>
     */
    @NameInMap("VSwitchId")
    public String vSwitchId;

    /**
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("VersionNo")
    public String versionNo;

    /**
     * <strong>example:</strong>
     * <p>vpc-example</p>
     */
    @NameInMap("VpcId")
    public String vpcId;

    /**
     * <strong>example:</strong>
     * <p>3700inkdc2y7zs0r37m5pika6</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static DataAgentApplication build(java.util.Map<String, ?> map) throws Exception {
        DataAgentApplication self = new DataAgentApplication();
        return TeaModel.build(map, self);
    }

    public DataAgentApplication setAgentId(String agentId) {
        this.agentId = agentId;
        return this;
    }
    public String getAgentId() {
        return this.agentId;
    }

    public DataAgentApplication setAppId(String appId) {
        this.appId = appId;
        return this;
    }
    public String getAppId() {
        return this.appId;
    }

    public DataAgentApplication setAppName(String appName) {
        this.appName = appName;
        return this;
    }
    public String getAppName() {
        return this.appName;
    }

    public DataAgentApplication setAppUrl(String appUrl) {
        this.appUrl = appUrl;
        return this;
    }
    public String getAppUrl() {
        return this.appUrl;
    }

    public DataAgentApplication setApplicationExtraInfo(String applicationExtraInfo) {
        this.applicationExtraInfo = applicationExtraInfo;
        return this;
    }
    public String getApplicationExtraInfo() {
        return this.applicationExtraInfo;
    }

    public DataAgentApplication setApplicationRevision(Long applicationRevision) {
        this.applicationRevision = applicationRevision;
        return this;
    }
    public Long getApplicationRevision() {
        return this.applicationRevision;
    }

    public DataAgentApplication setAvailabilityErrorCode(String availabilityErrorCode) {
        this.availabilityErrorCode = availabilityErrorCode;
        return this;
    }
    public String getAvailabilityErrorCode() {
        return this.availabilityErrorCode;
    }

    public DataAgentApplication setAvailabilityErrorMessage(String availabilityErrorMessage) {
        this.availabilityErrorMessage = availabilityErrorMessage;
        return this;
    }
    public String getAvailabilityErrorMessage() {
        return this.availabilityErrorMessage;
    }

    public DataAgentApplication setCreatorName(String creatorName) {
        this.creatorName = creatorName;
        return this;
    }
    public String getCreatorName() {
        return this.creatorName;
    }

    public DataAgentApplication setCreatorUid(String creatorUid) {
        this.creatorUid = creatorUid;
        return this;
    }
    public String getCreatorUid() {
        return this.creatorUid;
    }

    public DataAgentApplication setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public DataAgentApplication setGmtCreated(String gmtCreated) {
        this.gmtCreated = gmtCreated;
        return this;
    }
    public String getGmtCreated() {
        return this.gmtCreated;
    }

    public DataAgentApplication setGmtModified(String gmtModified) {
        this.gmtModified = gmtModified;
        return this;
    }
    public String getGmtModified() {
        return this.gmtModified;
    }

    public DataAgentApplication setLastRequest(DataAgentApplicationLastRequest lastRequest) {
        this.lastRequest = lastRequest;
        return this;
    }
    public DataAgentApplicationLastRequest getLastRequest() {
        return this.lastRequest;
    }

    public DataAgentApplication setMainUid(String mainUid) {
        this.mainUid = mainUid;
        return this;
    }
    public String getMainUid() {
        return this.mainUid;
    }

    public DataAgentApplication setNetworkMode(String networkMode) {
        this.networkMode = networkMode;
        return this;
    }
    public String getNetworkMode() {
        return this.networkMode;
    }

    public DataAgentApplication setObservationStale(Boolean observationStale) {
        this.observationStale = observationStale;
        return this;
    }
    public Boolean getObservationStale() {
        return this.observationStale;
    }

    public DataAgentApplication setPublicAccessEnabled(Boolean publicAccessEnabled) {
        this.publicAccessEnabled = publicAccessEnabled;
        return this;
    }
    public Boolean getPublicAccessEnabled() {
        return this.publicAccessEnabled;
    }

    public DataAgentApplication setReady(Boolean ready) {
        this.ready = ready;
        return this;
    }
    public Boolean getReady() {
        return this.ready;
    }

    public DataAgentApplication setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public DataAgentApplication setSecurityGroupId(String securityGroupId) {
        this.securityGroupId = securityGroupId;
        return this;
    }
    public String getSecurityGroupId() {
        return this.securityGroupId;
    }

    public DataAgentApplication setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

    public DataAgentApplication setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public DataAgentApplication setVSwitchId(String vSwitchId) {
        this.vSwitchId = vSwitchId;
        return this;
    }
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    public DataAgentApplication setVersionNo(String versionNo) {
        this.versionNo = versionNo;
        return this;
    }
    public String getVersionNo() {
        return this.versionNo;
    }

    public DataAgentApplication setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

    public DataAgentApplication setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static class DataAgentApplicationLastRequest extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>RESTART</p>
         */
        @NameInMap("Action")
        public String action;

        /**
         * <strong>example:</strong>
         * <p>SCRIPT_EXIT_FAILED</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <strong>example:</strong>
         * <p>stage=script, exitCode=2</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        public static DataAgentApplicationLastRequest build(java.util.Map<String, ?> map) throws Exception {
            DataAgentApplicationLastRequest self = new DataAgentApplicationLastRequest();
            return TeaModel.build(map, self);
        }

        public DataAgentApplicationLastRequest setAction(String action) {
            this.action = action;
            return this;
        }
        public String getAction() {
            return this.action;
        }

        public DataAgentApplicationLastRequest setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public DataAgentApplicationLastRequest setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

    }

}
