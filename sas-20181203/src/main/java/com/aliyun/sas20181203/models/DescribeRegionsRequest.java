// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeRegionsRequest extends TeaModel {
    /**
     * <p>The Alibaba Cloud account UID, which is typically injected by the gateway based on the caller identity.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("AliUid")
    public Long aliUid;

    /**
     * <p>The business type, which is used to determine whether a special region uses a special management center. This takes effect when the supported business types configured for the special region include this value or <strong>default</strong>. If you do not specify this parameter, the default value is <strong>default</strong>. The valid values are driven by server-side configurations.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("BizType")
    public String bizType;

    /**
     * <p>Specifies the ID of the region to query. If you specify this parameter, only the endpoint information for the specified region is returned. If the region is not configured, an empty list is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("QueryRegion")
    public String queryRegion;

    public static DescribeRegionsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeRegionsRequest self = new DescribeRegionsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeRegionsRequest setAliUid(Long aliUid) {
        this.aliUid = aliUid;
        return this;
    }
    public Long getAliUid() {
        return this.aliUid;
    }

    public DescribeRegionsRequest setBizType(String bizType) {
        this.bizType = bizType;
        return this;
    }
    public String getBizType() {
        return this.bizType;
    }

    public DescribeRegionsRequest setQueryRegion(String queryRegion) {
        this.queryRegion = queryRegion;
        return this;
    }
    public String getQueryRegion() {
        return this.queryRegion;
    }

}
