// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class DescribeUsersBasicInfoRequest extends TeaModel {
    /**
     * <p>The channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The list of usernames to query.</p>
     */
    @NameInMap("EndUserIds")
    public java.util.List<String> endUserIds;

    public static DescribeUsersBasicInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeUsersBasicInfoRequest self = new DescribeUsersBasicInfoRequest();
        return TeaModel.build(map, self);
    }

    public DescribeUsersBasicInfoRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public DescribeUsersBasicInfoRequest setEndUserIds(java.util.List<String> endUserIds) {
        this.endUserIds = endUserIds;
        return this;
    }
    public java.util.List<String> getEndUserIds() {
        return this.endUserIds;
    }

}
