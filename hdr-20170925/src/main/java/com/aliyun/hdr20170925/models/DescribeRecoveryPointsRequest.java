// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeRecoveryPointsRequest extends TeaModel {
    @NameInMap("SecurityToken")
    public String securityToken;

    /**
     * <p>The ID of the protected server.</p>
     * 
     * <strong>example:</strong>
     * <p>sr-0008fj9dbe1xzlg6805i</p>
     */
    @NameInMap("ServerId")
    public String serverId;

    /**
     * <p>The start time from which to query available recovery points.</p>
     * 
     * <strong>example:</strong>
     * <p>1633503912</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    public static DescribeRecoveryPointsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeRecoveryPointsRequest self = new DescribeRecoveryPointsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeRecoveryPointsRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public DescribeRecoveryPointsRequest setServerId(String serverId) {
        this.serverId = serverId;
        return this;
    }
    public String getServerId() {
        return this.serverId;
    }

    public DescribeRecoveryPointsRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

}
