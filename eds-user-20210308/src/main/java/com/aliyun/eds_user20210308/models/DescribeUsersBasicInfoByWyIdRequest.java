// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class DescribeUsersBasicInfoByWyIdRequest extends TeaModel {
    /**
     * <p>The Wuying business channel used for the request.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The list of Wuying account IDs to query.</p>
     */
    @NameInMap("WyIds")
    public java.util.List<String> wyIds;

    public static DescribeUsersBasicInfoByWyIdRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeUsersBasicInfoByWyIdRequest self = new DescribeUsersBasicInfoByWyIdRequest();
        return TeaModel.build(map, self);
    }

    public DescribeUsersBasicInfoByWyIdRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public DescribeUsersBasicInfoByWyIdRequest setWyIds(java.util.List<String> wyIds) {
        this.wyIds = wyIds;
        return this;
    }
    public java.util.List<String> getWyIds() {
        return this.wyIds;
    }

}
