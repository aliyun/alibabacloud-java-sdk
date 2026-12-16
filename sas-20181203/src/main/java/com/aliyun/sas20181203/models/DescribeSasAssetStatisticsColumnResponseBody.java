// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeSasAssetStatisticsColumnResponseBody extends TeaModel {
    /**
     * <p>Zhu Meng</p>
     * 
     * <strong>example:</strong>
     * <p>FA04081D-25A1-486C-822A-61108E85B3BD</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Queries asset details based on the displayed columns on the Server(s) tab. The detailed information includes the server information, tag, VPC, operating system, and region.</p>
     * 
     * <strong>example:</strong>
     * <p>ServerInfo,tag,vpc,os,region</p>
     */
    @NameInMap("StatisticsColumn")
    public String statisticsColumn;

    public static DescribeSasAssetStatisticsColumnResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSasAssetStatisticsColumnResponseBody self = new DescribeSasAssetStatisticsColumnResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSasAssetStatisticsColumnResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeSasAssetStatisticsColumnResponseBody setStatisticsColumn(String statisticsColumn) {
        this.statisticsColumn = statisticsColumn;
        return this;
    }
    public String getStatisticsColumn() {
        return this.statisticsColumn;
    }

}
