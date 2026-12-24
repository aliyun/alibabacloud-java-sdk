// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.fc20230330.models;

import com.aliyun.tea.*;

public class UpdateSessionInput extends TeaModel {
    /**
     * <p>Specifies whether to allow the session to access the Internet.</p>
     */
    @NameInMap("allowInternetAccess")
    public Boolean allowInternetAccess;

    /**
     * <p>The auto-pause file system only.</p>
     */
    @NameInMap("autoPauseFileSystemOnly")
    public Boolean autoPauseFileSystemOnly;

    /**
     * <p>Default value: false. Indicates that after a session ID expires, you can continue to send requests with the same session ID, and the system treats it as a new session and binds it to a new instance. When set to true, the session ID cannot be reused after the session expires.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("disableSessionIdReuse")
    public Boolean disableSessionIdReuse;

    /**
     * <p>Specifies whether to enable automatic session pause.</p>
     */
    @NameInMap("enableAutoPause")
    public Boolean enableAutoPause;

    /**
     * <p>Specifies whether to enable automatic session resume.</p>
     */
    @NameInMap("enableAutoResume")
    public Boolean enableAutoResume;

    /**
     * <p>The JuiceFS mount configuration.</p>
     */
    @NameInMap("juiceFsConfig")
    public JuiceFsConfig juiceFsConfig;

    /**
     * <p>The session NAS mount point configuration.</p>
     */
    @NameInMap("nasConfig")
    public NASConfig nasConfig;

    /**
     * <p>The session network configuration to be updated.</p>
     */
    @NameInMap("network")
    public UpdateSessionNetworkConfig network;

    /**
     * <p>The session OSS mount point configuration.</p>
     */
    @NameInMap("ossMountConfig")
    public OSSMountConfig ossMountConfig;

    /**
     * <p>The deep sleep retention duration in seconds. The minimum value is 600, and the upper limit is determined by the plan configuration. If not specified, the original value is retained. The update takes effect on the next successful pause. Modification is not allowed in the paused state.</p>
     * 
     * <strong>example:</strong>
     * <p>86400</p>
     */
    @NameInMap("pausedExpirationSeconds")
    public Long pausedExpirationSeconds;

    /**
     * <p>The session PolarFS mount point configuration.</p>
     */
    @NameInMap("polarFsConfig")
    public PolarFsConfig polarFsConfig;

    /**
     * <p>The session idle timeout.</p>
     * 
     * <strong>example:</strong>
     * <p>1800</p>
     */
    @NameInMap("sessionIdleTimeoutInSeconds")
    public Long sessionIdleTimeoutInSeconds;

    /**
     * <p>The session lifecycle.</p>
     * 
     * <strong>example:</strong>
     * <p>21600</p>
     */
    @NameInMap("sessionTTLInSeconds")
    public Long sessionTTLInSeconds;

    /**
     * <p>The retention duration for subsequently created user snapshots in seconds. The minimum value is 600, and the upper limit is determined by the plan configuration. If not specified, the original value is retained. This only affects snapshots created after the update, and the expiration time of existing snapshots remains unchanged.</p>
     * 
     * <strong>example:</strong>
     * <p>86400</p>
     */
    @NameInMap("snapshotExpirationSeconds")
    public Long snapshotExpirationSeconds;

    public static UpdateSessionInput build(java.util.Map<String, ?> map) throws Exception {
        UpdateSessionInput self = new UpdateSessionInput();
        return TeaModel.build(map, self);
    }

    public UpdateSessionInput setAllowInternetAccess(Boolean allowInternetAccess) {
        this.allowInternetAccess = allowInternetAccess;
        return this;
    }
    public Boolean getAllowInternetAccess() {
        return this.allowInternetAccess;
    }

    public UpdateSessionInput setAutoPauseFileSystemOnly(Boolean autoPauseFileSystemOnly) {
        this.autoPauseFileSystemOnly = autoPauseFileSystemOnly;
        return this;
    }
    public Boolean getAutoPauseFileSystemOnly() {
        return this.autoPauseFileSystemOnly;
    }

    public UpdateSessionInput setDisableSessionIdReuse(Boolean disableSessionIdReuse) {
        this.disableSessionIdReuse = disableSessionIdReuse;
        return this;
    }
    public Boolean getDisableSessionIdReuse() {
        return this.disableSessionIdReuse;
    }

    public UpdateSessionInput setEnableAutoPause(Boolean enableAutoPause) {
        this.enableAutoPause = enableAutoPause;
        return this;
    }
    public Boolean getEnableAutoPause() {
        return this.enableAutoPause;
    }

    public UpdateSessionInput setEnableAutoResume(Boolean enableAutoResume) {
        this.enableAutoResume = enableAutoResume;
        return this;
    }
    public Boolean getEnableAutoResume() {
        return this.enableAutoResume;
    }

    public UpdateSessionInput setJuiceFsConfig(JuiceFsConfig juiceFsConfig) {
        this.juiceFsConfig = juiceFsConfig;
        return this;
    }
    public JuiceFsConfig getJuiceFsConfig() {
        return this.juiceFsConfig;
    }

    public UpdateSessionInput setNasConfig(NASConfig nasConfig) {
        this.nasConfig = nasConfig;
        return this;
    }
    public NASConfig getNasConfig() {
        return this.nasConfig;
    }

    public UpdateSessionInput setNetwork(UpdateSessionNetworkConfig network) {
        this.network = network;
        return this;
    }
    public UpdateSessionNetworkConfig getNetwork() {
        return this.network;
    }

    public UpdateSessionInput setOssMountConfig(OSSMountConfig ossMountConfig) {
        this.ossMountConfig = ossMountConfig;
        return this;
    }
    public OSSMountConfig getOssMountConfig() {
        return this.ossMountConfig;
    }

    public UpdateSessionInput setPausedExpirationSeconds(Long pausedExpirationSeconds) {
        this.pausedExpirationSeconds = pausedExpirationSeconds;
        return this;
    }
    public Long getPausedExpirationSeconds() {
        return this.pausedExpirationSeconds;
    }

    public UpdateSessionInput setPolarFsConfig(PolarFsConfig polarFsConfig) {
        this.polarFsConfig = polarFsConfig;
        return this;
    }
    public PolarFsConfig getPolarFsConfig() {
        return this.polarFsConfig;
    }

    public UpdateSessionInput setSessionIdleTimeoutInSeconds(Long sessionIdleTimeoutInSeconds) {
        this.sessionIdleTimeoutInSeconds = sessionIdleTimeoutInSeconds;
        return this;
    }
    public Long getSessionIdleTimeoutInSeconds() {
        return this.sessionIdleTimeoutInSeconds;
    }

    public UpdateSessionInput setSessionTTLInSeconds(Long sessionTTLInSeconds) {
        this.sessionTTLInSeconds = sessionTTLInSeconds;
        return this;
    }
    public Long getSessionTTLInSeconds() {
        return this.sessionTTLInSeconds;
    }

    public UpdateSessionInput setSnapshotExpirationSeconds(Long snapshotExpirationSeconds) {
        this.snapshotExpirationSeconds = snapshotExpirationSeconds;
        return this;
    }
    public Long getSnapshotExpirationSeconds() {
        return this.snapshotExpirationSeconds;
    }

}
