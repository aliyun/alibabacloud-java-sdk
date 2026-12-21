// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeSasAssetStatisticsColumnRequest extends TeaModel {
    /**
     * <p>The source IP address of the request. You do not need to specify this parameter. The system automatically retrieves it.</p>
     * 
     * <strong>example:</strong>
     * <p>1.2.XXX.XXX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    public static DescribeSasAssetStatisticsColumnRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSasAssetStatisticsColumnRequest self = new DescribeSasAssetStatisticsColumnRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSasAssetStatisticsColumnRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

}
