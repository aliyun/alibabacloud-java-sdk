// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.fc20230330.models;

import com.aliyun.tea.*;

public class Session extends TeaModel {
    /**
     * <p>Specifies whether to allow the session to access the Internet.</p>
     */
    @NameInMap("allowInternetAccess")
    public Boolean allowInternetAccess;

    /**
     * <p>Specifies whether to save only the file system during auto-pause.</p>
     */
    @NameInMap("autoPauseFileSystemOnly")
    public Boolean autoPauseFileSystemOnly;

    /**
     * <p>The instance ID of the function associated with the session.</p>
     * 
     * <strong>example:</strong>
     * <p>c-68999e02-16a1955c-d2a03d1ccs</p>
     */
    @NameInMap("containerId")
    public String containerId;

    /**
     * <p>The time when the session was created.</p>
     * 
     * <strong>example:</strong>
     * <p>2025-04-01T08:15:27Z</p>
     */
    @NameInMap("createdTime")
    public String createdTime;

    /**
     * <p>Specifies whether to disable session ID reuse. Default value: false. A value of false indicates that after a session expires, you can continue to send requests with the same session ID, and the system treats it as a new session and binds it to a new instance. A value of true indicates that the session ID cannot be reused after the session expires.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("disableSessionIdReuse")
    public Boolean disableSessionIdReuse;

    /**
     * <p>Specifies whether to enable auto-pause for the session.</p>
     */
    @NameInMap("enableAutoPause")
    public Boolean enableAutoPause;

    /**
     * <p>Specifies whether to enable auto-resume for the session.</p>
     */
    @NameInMap("enableAutoResume")
    public Boolean enableAutoResume;

    /**
     * <p>The name of the function to which the session belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>functionName1</p>
     */
    @NameInMap("functionName")
    public String functionName;

    /**
     * <p>The JuiceFS mount configuration.</p>
     */
    @NameInMap("juiceFsConfig")
    public JuiceFsConfig juiceFsConfig;

    /**
     * <p>The time when the session was last updated.</p>
     * 
     * <strong>example:</strong>
     * <p>2025-04-01T18:15:27Z</p>
     */
    @NameInMap("lastModifiedTime")
    public String lastModifiedTime;

    /**
     * <p>The NAS configuration. After this configuration is applied, the instance associated with the session can access specified NAS resources.</p>
     */
    @NameInMap("nasConfig")
    public NASConfig nasConfig;

    /**
     * <p>The network configuration of the session.</p>
     */
    @NameInMap("network")
    public CreateSessionNetworkConfig network;

    /**
     * <p>The OSS mount configuration, which allows the associated function instance to access specified OSS resources.</p>
     */
    @NameInMap("ossMountConfig")
    public OSSMountConfig ossMountConfig;

    /**
     * <p>The retention duration for the session in deep hibernation, in seconds. The minimum value is 600. The timing starts each time the session successfully enters deep hibernation. If not configured, this field may not be returned.</p>
     * 
     * <strong>example:</strong>
     * <p>600</p>
     */
    @NameInMap("pausedExpirationSeconds")
    public Long pausedExpirationSeconds;

    /**
     * <p>The PolarFS mount configuration, which allows the associated function instance to access specified PolarFS resources.</p>
     */
    @NameInMap("polarFsConfig")
    public PolarFsConfig polarFsConfig;

    /**
     * <p>The qualifier passed when the session is created. If not specified, the default value LATEST is used.</p>
     * 
     * <strong>example:</strong>
     * <p>AliasName1</p>
     */
    @NameInMap("qualifier")
    public String qualifier;

    /**
     * <p>The session affinity type.</p>
     * 
     * <strong>example:</strong>
     * <p>HEADER_FIELD</p>
     */
    @NameInMap("sessionAffinityType")
    public String sessionAffinityType;

    /**
     * <p>The unique identifier of the function session.</p>
     * 
     * <strong>example:</strong>
     * <p>81f70ae156904eb9b7d43e12f511fe58</p>
     */
    @NameInMap("sessionId")
    public String sessionId;

    /**
     * <p>The idle timeout of the session.</p>
     * 
     * <strong>example:</strong>
     * <p>1800</p>
     */
    @NameInMap("sessionIdleTimeoutInSeconds")
    public Long sessionIdleTimeoutInSeconds;

    /**
     * <p>The status of the session. Valid values: Active: The session is valid. Expired: The session has expired.</p>
     * 
     * <strong>example:</strong>
     * <p>Active</p>
     */
    @NameInMap("sessionStatus")
    public String sessionStatus;

    /**
     * <p>The maximum time-to-live (TTL) of the session.</p>
     * 
     * <strong>example:</strong>
     * <p>21600</p>
     */
    @NameInMap("sessionTTLInSeconds")
    public Long sessionTTLInSeconds;

    /**
     * <p>The retention duration for subsequent user snapshots saved by the session, in seconds. The minimum value is 600. Updating this policy only affects newly created user snapshots and does not modify the expiration time of existing snapshots.</p>
     * 
     * <strong>example:</strong>
     * <p>600</p>
     */
    @NameInMap("snapshotExpirationSeconds")
    public Long snapshotExpirationSeconds;

    /**
     * <p>The traffic access token of the session.</p>
     * 
     * <strong>example:</strong>
     * <p>example-traffic-access-token</p>
     */
    @NameInMap("trafficAccessToken")
    public String trafficAccessToken;

    public static Session build(java.util.Map<String, ?> map) throws Exception {
        Session self = new Session();
        return TeaModel.build(map, self);
    }

    public Session setAllowInternetAccess(Boolean allowInternetAccess) {
        this.allowInternetAccess = allowInternetAccess;
        return this;
    }
    public Boolean getAllowInternetAccess() {
        return this.allowInternetAccess;
    }

    public Session setAutoPauseFileSystemOnly(Boolean autoPauseFileSystemOnly) {
        this.autoPauseFileSystemOnly = autoPauseFileSystemOnly;
        return this;
    }
    public Boolean getAutoPauseFileSystemOnly() {
        return this.autoPauseFileSystemOnly;
    }

    public Session setContainerId(String containerId) {
        this.containerId = containerId;
        return this;
    }
    public String getContainerId() {
        return this.containerId;
    }

    public Session setCreatedTime(String createdTime) {
        this.createdTime = createdTime;
        return this;
    }
    public String getCreatedTime() {
        return this.createdTime;
    }

    public Session setDisableSessionIdReuse(Boolean disableSessionIdReuse) {
        this.disableSessionIdReuse = disableSessionIdReuse;
        return this;
    }
    public Boolean getDisableSessionIdReuse() {
        return this.disableSessionIdReuse;
    }

    public Session setEnableAutoPause(Boolean enableAutoPause) {
        this.enableAutoPause = enableAutoPause;
        return this;
    }
    public Boolean getEnableAutoPause() {
        return this.enableAutoPause;
    }

    public Session setEnableAutoResume(Boolean enableAutoResume) {
        this.enableAutoResume = enableAutoResume;
        return this;
    }
    public Boolean getEnableAutoResume() {
        return this.enableAutoResume;
    }

    public Session setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }
    public String getFunctionName() {
        return this.functionName;
    }

    public Session setJuiceFsConfig(JuiceFsConfig juiceFsConfig) {
        this.juiceFsConfig = juiceFsConfig;
        return this;
    }
    public JuiceFsConfig getJuiceFsConfig() {
        return this.juiceFsConfig;
    }

    public Session setLastModifiedTime(String lastModifiedTime) {
        this.lastModifiedTime = lastModifiedTime;
        return this;
    }
    public String getLastModifiedTime() {
        return this.lastModifiedTime;
    }

    public Session setNasConfig(NASConfig nasConfig) {
        this.nasConfig = nasConfig;
        return this;
    }
    public NASConfig getNasConfig() {
        return this.nasConfig;
    }

    public Session setNetwork(CreateSessionNetworkConfig network) {
        this.network = network;
        return this;
    }
    public CreateSessionNetworkConfig getNetwork() {
        return this.network;
    }

    public Session setOssMountConfig(OSSMountConfig ossMountConfig) {
        this.ossMountConfig = ossMountConfig;
        return this;
    }
    public OSSMountConfig getOssMountConfig() {
        return this.ossMountConfig;
    }

    public Session setPausedExpirationSeconds(Long pausedExpirationSeconds) {
        this.pausedExpirationSeconds = pausedExpirationSeconds;
        return this;
    }
    public Long getPausedExpirationSeconds() {
        return this.pausedExpirationSeconds;
    }

    public Session setPolarFsConfig(PolarFsConfig polarFsConfig) {
        this.polarFsConfig = polarFsConfig;
        return this;
    }
    public PolarFsConfig getPolarFsConfig() {
        return this.polarFsConfig;
    }

    public Session setQualifier(String qualifier) {
        this.qualifier = qualifier;
        return this;
    }
    public String getQualifier() {
        return this.qualifier;
    }

    public Session setSessionAffinityType(String sessionAffinityType) {
        this.sessionAffinityType = sessionAffinityType;
        return this;
    }
    public String getSessionAffinityType() {
        return this.sessionAffinityType;
    }

    public Session setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

    public Session setSessionIdleTimeoutInSeconds(Long sessionIdleTimeoutInSeconds) {
        this.sessionIdleTimeoutInSeconds = sessionIdleTimeoutInSeconds;
        return this;
    }
    public Long getSessionIdleTimeoutInSeconds() {
        return this.sessionIdleTimeoutInSeconds;
    }

    public Session setSessionStatus(String sessionStatus) {
        this.sessionStatus = sessionStatus;
        return this;
    }
    public String getSessionStatus() {
        return this.sessionStatus;
    }

    public Session setSessionTTLInSeconds(Long sessionTTLInSeconds) {
        this.sessionTTLInSeconds = sessionTTLInSeconds;
        return this;
    }
    public Long getSessionTTLInSeconds() {
        return this.sessionTTLInSeconds;
    }

    public Session setSnapshotExpirationSeconds(Long snapshotExpirationSeconds) {
        this.snapshotExpirationSeconds = snapshotExpirationSeconds;
        return this;
    }
    public Long getSnapshotExpirationSeconds() {
        return this.snapshotExpirationSeconds;
    }

    public Session setTrafficAccessToken(String trafficAccessToken) {
        this.trafficAccessToken = trafficAccessToken;
        return this;
    }
    public String getTrafficAccessToken() {
        return this.trafficAccessToken;
    }

}
