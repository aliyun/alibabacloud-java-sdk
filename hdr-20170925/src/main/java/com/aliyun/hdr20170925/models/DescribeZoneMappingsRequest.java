// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeZoneMappingsRequest extends TeaModel {
    /**
     * <p>The site pair ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>s-0007l1j3pd3vpljjlpv3</p>
     */
    @NameInMap("SitePairId")
    public String sitePairId;

    public static DescribeZoneMappingsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeZoneMappingsRequest self = new DescribeZoneMappingsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeZoneMappingsRequest setSitePairId(String sitePairId) {
        this.sitePairId = sitePairId;
        return this;
    }
    public String getSitePairId() {
        return this.sitePairId;
    }

}
