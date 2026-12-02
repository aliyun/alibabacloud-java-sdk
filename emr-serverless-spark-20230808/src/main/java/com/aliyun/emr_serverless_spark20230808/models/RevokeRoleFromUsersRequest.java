// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr_serverless_spark20230808.models;

import com.aliyun.tea.*;

public class RevokeRoleFromUsersRequest extends TeaModel {
    /**
     * <p>The ARN of the role.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:emr::w-7e0fdfd197728bfe:role/Owner</p>
     */
    @NameInMap("roleArn")
    public String roleArn;

    /**
     * <p>The list of user ARNs.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;acs:emr::w-7e0fdfd197728bfe:member/300890999414063773&quot;,&quot;acs:emr::w-7e0fdfd197728bfe:member/200447151544399331&quot;]</p>
     */
    @NameInMap("userArns")
    public java.util.List<String> userArns;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("regionId")
    public String regionId;

    public static RevokeRoleFromUsersRequest build(java.util.Map<String, ?> map) throws Exception {
        RevokeRoleFromUsersRequest self = new RevokeRoleFromUsersRequest();
        return TeaModel.build(map, self);
    }

    public RevokeRoleFromUsersRequest setRoleArn(String roleArn) {
        this.roleArn = roleArn;
        return this;
    }
    public String getRoleArn() {
        return this.roleArn;
    }

    public RevokeRoleFromUsersRequest setUserArns(java.util.List<String> userArns) {
        this.userArns = userArns;
        return this;
    }
    public java.util.List<String> getUserArns() {
        return this.userArns;
    }

    public RevokeRoleFromUsersRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
