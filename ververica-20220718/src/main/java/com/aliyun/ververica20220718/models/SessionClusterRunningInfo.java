// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class SessionClusterRunningInfo extends TeaModel {
    /**
     * <p>The update time.</p>
     * 
     * <strong>example:</strong>
     * <p>1794225660</p>
     */
    @NameInMap("lastUpdateTime")
    public Long lastUpdateTime;

    /**
     * <p>The IDs of the deployment jobs running on the session cluster.</p>
     */
    @NameInMap("referenceDeploymentIds")
    public java.util.List<String> referenceDeploymentIds;

    /**
     * <p>The start time.</p>
     * 
     * <strong>example:</strong>
     * <p>1794225600</p>
     */
    @NameInMap("startedAt")
    public Long startedAt;

    public static SessionClusterRunningInfo build(java.util.Map<String, ?> map) throws Exception {
        SessionClusterRunningInfo self = new SessionClusterRunningInfo();
        return TeaModel.build(map, self);
    }

    public SessionClusterRunningInfo setLastUpdateTime(Long lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
        return this;
    }
    public Long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public SessionClusterRunningInfo setReferenceDeploymentIds(java.util.List<String> referenceDeploymentIds) {
        this.referenceDeploymentIds = referenceDeploymentIds;
        return this;
    }
    public java.util.List<String> getReferenceDeploymentIds() {
        return this.referenceDeploymentIds;
    }

    public SessionClusterRunningInfo setStartedAt(Long startedAt) {
        this.startedAt = startedAt;
        return this;
    }
    public Long getStartedAt() {
        return this.startedAt;
    }

}
