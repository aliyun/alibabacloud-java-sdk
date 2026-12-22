// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribeInterAuthStatisticsGlobalOverviewRequest extends TeaModel {
    /**
     * <p>Sets the language of the returned zone names. Valid values:</p>
     * <ul>
     * <li><strong>zh-CN</strong>: Chinese.</li>
     * <li><strong>en-US</strong> (default): English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>en-US</p>
     */
    @NameInMap("AcceptLanguage")
    public String acceptLanguage;

    /**
     * <p>Ensures the idempotence of the request. You can generate a parameter value from your client to ensure that the value is unique across different requests. The ClientToken parameter supports only ASCII characters and can be up to 64 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>23445411234395894586....</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The statistical period.</p>
     * 
     * <strong>example:</strong>
     * <p>DAY</p>
     */
    @NameInMap("OverviewPeriod")
    public String overviewPeriod;

    /**
     * <p>The service region.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("ServerRegion")
    public String serverRegion;

    public static DescribeInterAuthStatisticsGlobalOverviewRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeInterAuthStatisticsGlobalOverviewRequest self = new DescribeInterAuthStatisticsGlobalOverviewRequest();
        return TeaModel.build(map, self);
    }

    public DescribeInterAuthStatisticsGlobalOverviewRequest setAcceptLanguage(String acceptLanguage) {
        this.acceptLanguage = acceptLanguage;
        return this;
    }
    public String getAcceptLanguage() {
        return this.acceptLanguage;
    }

    public DescribeInterAuthStatisticsGlobalOverviewRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public DescribeInterAuthStatisticsGlobalOverviewRequest setOverviewPeriod(String overviewPeriod) {
        this.overviewPeriod = overviewPeriod;
        return this;
    }
    public String getOverviewPeriod() {
        return this.overviewPeriod;
    }

    public DescribeInterAuthStatisticsGlobalOverviewRequest setServerRegion(String serverRegion) {
        this.serverRegion = serverRegion;
        return this;
    }
    public String getServerRegion() {
        return this.serverRegion;
    }

}
