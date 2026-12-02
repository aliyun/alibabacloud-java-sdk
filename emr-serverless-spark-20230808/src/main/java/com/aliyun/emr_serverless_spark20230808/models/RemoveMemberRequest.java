// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr_serverless_spark20230808.models;

import com.aliyun.tea.*;

public class RemoveMemberRequest extends TeaModel {
    /**
     * <p>The ARN of the user.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:emr::w-7e0fdfd197728bfe:member/300890999414063773</p>
     */
    @NameInMap("memberArn")
    public String memberArn;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("regionId")
    public String regionId;

    public static RemoveMemberRequest build(java.util.Map<String, ?> map) throws Exception {
        RemoveMemberRequest self = new RemoveMemberRequest();
        return TeaModel.build(map, self);
    }

    public RemoveMemberRequest setMemberArn(String memberArn) {
        this.memberArn = memberArn;
        return this;
    }
    public String getMemberArn() {
        return this.memberArn;
    }

    public RemoveMemberRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
