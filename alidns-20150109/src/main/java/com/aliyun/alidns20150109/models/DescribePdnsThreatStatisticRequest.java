// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribePdnsThreatStatisticRequest extends TeaModel {
    /**
     * <p>The end date of the query. Format: YYYY-MM-DD.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-07-01</p>
     */
    @NameInMap("EndDate")
    public String endDate;

    /**
     * <p>Specifies the language of the request and response messages. Valid values: zh for Chinese and en for English. Default value: zh.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The start date of the query. Format: YYYY-MM-DD.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-06-14</p>
     */
    @NameInMap("StartDate")
    public String startDate;

    /**
     * <p>Filters threat requests by source IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>192.168.1.1</p>
     */
    @NameInMap("ThreatSourceIp")
    public String threatSourceIp;

    public static DescribePdnsThreatStatisticRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribePdnsThreatStatisticRequest self = new DescribePdnsThreatStatisticRequest();
        return TeaModel.build(map, self);
    }

    public DescribePdnsThreatStatisticRequest setEndDate(String endDate) {
        this.endDate = endDate;
        return this;
    }
    public String getEndDate() {
        return this.endDate;
    }

    public DescribePdnsThreatStatisticRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribePdnsThreatStatisticRequest setStartDate(String startDate) {
        this.startDate = startDate;
        return this;
    }
    public String getStartDate() {
        return this.startDate;
    }

    public DescribePdnsThreatStatisticRequest setThreatSourceIp(String threatSourceIp) {
        this.threatSourceIp = threatSourceIp;
        return this;
    }
    public String getThreatSourceIp() {
        return this.threatSourceIp;
    }

}
