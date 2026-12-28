// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms20250414.models;

import com.aliyun.tea.*;

public class DataAgentApplicationAgreement extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>2036-11-23T08:00:00Z</p>
     */
    @NameInMap("ExpiresAt")
    public String expiresAt;

    /**
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <strong>example:</strong>
     * <p>2026-11-23T08:00:00Z</p>
     */
    @NameInMap("SignedAt")
    public String signedAt;

    /**
     * <strong>example:</strong>
     * <p>SIGNED</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <strong>example:</strong>
     * <p>62q1xxxxxxxxxxxxxxxxxxx0</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static DataAgentApplicationAgreement build(java.util.Map<String, ?> map) throws Exception {
        DataAgentApplicationAgreement self = new DataAgentApplicationAgreement();
        return TeaModel.build(map, self);
    }

    public DataAgentApplicationAgreement setExpiresAt(String expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }
    public String getExpiresAt() {
        return this.expiresAt;
    }

    public DataAgentApplicationAgreement setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DataAgentApplicationAgreement setSignedAt(String signedAt) {
        this.signedAt = signedAt;
        return this;
    }
    public String getSignedAt() {
        return this.signedAt;
    }

    public DataAgentApplicationAgreement setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public DataAgentApplicationAgreement setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
