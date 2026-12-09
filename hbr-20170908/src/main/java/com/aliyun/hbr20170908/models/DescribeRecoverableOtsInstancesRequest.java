// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class DescribeRecoverableOtsInstancesRequest extends TeaModel {
    /**
     * <p>The name of the RAM role created for the source account for cross-account backup.</p>
     * 
     * <strong>example:</strong>
     * <p>hbrcrossrole</p>
     */
    @NameInMap("CrossAccountRoleName")
    public String crossAccountRoleName;

    /**
     * <p>The cross-account backup type. Valid values: </p>
     * <ul>
     * <li>SELF_ACCOUNT: Same-account backup. </li>
     * <li>CROSS_ACCOUNT: Cross-account backup.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>CROSS_ACCOUNT</p>
     */
    @NameInMap("CrossAccountType")
    public String crossAccountType;

    /**
     * <p>The Alibaba Cloud UID of the source account used for cross-account backup.</p>
     * 
     * <strong>example:</strong>
     * <p>1440155109798732</p>
     */
    @NameInMap("CrossAccountUserId")
    public Long crossAccountUserId;

    public static DescribeRecoverableOtsInstancesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeRecoverableOtsInstancesRequest self = new DescribeRecoverableOtsInstancesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeRecoverableOtsInstancesRequest setCrossAccountRoleName(String crossAccountRoleName) {
        this.crossAccountRoleName = crossAccountRoleName;
        return this;
    }
    public String getCrossAccountRoleName() {
        return this.crossAccountRoleName;
    }

    public DescribeRecoverableOtsInstancesRequest setCrossAccountType(String crossAccountType) {
        this.crossAccountType = crossAccountType;
        return this;
    }
    public String getCrossAccountType() {
        return this.crossAccountType;
    }

    public DescribeRecoverableOtsInstancesRequest setCrossAccountUserId(Long crossAccountUserId) {
        this.crossAccountUserId = crossAccountUserId;
        return this;
    }
    public Long getCrossAccountUserId() {
        return this.crossAccountUserId;
    }

}
