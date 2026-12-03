// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ddoscoo20200101.models;

import com.aliyun.tea.*;

public class DescribeDDosEventMaxRequest extends TeaModel {
    /**
     * <p>The end timestamp of the query. Unit: seconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1604073600</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The IP address of the Anti-DDoS Proxy instance that is under attack.</p>
     * 
     * <strong>example:</strong>
     * <p>203.XX.XX.199</p>
     */
    @NameInMap("Ip")
    public String ip;

    /**
     * <p>The start timestamp of the query. Unit: seconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1598889600</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    public static DescribeDDosEventMaxRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeDDosEventMaxRequest self = new DescribeDDosEventMaxRequest();
        return TeaModel.build(map, self);
    }

    public DescribeDDosEventMaxRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public DescribeDDosEventMaxRequest setIp(String ip) {
        this.ip = ip;
        return this;
    }
    public String getIp() {
        return this.ip;
    }

    public DescribeDDosEventMaxRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

}
