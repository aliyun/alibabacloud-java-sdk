// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ddoscoo20200101.models;

import com.aliyun.tea.*;

public class DescribeDomainTopRefererRequest extends TeaModel {
    /**
     * <p>The domain name of the website service.</p>
     * <blockquote>
     * <p>The domain name must be configured with a traffic forwarding rule for the website service. You can call the <a href="https://help.aliyun.com/document_detail/91724.html">DescribeDomains</a> operation to query all domain names.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>example.aliyundoc.com</p>
     */
    @NameInMap("Domain")
    public String domain;

    /**
     * <p>The end time of the query. The value is a UNIX timestamp in seconds.</p>
     * <blockquote>
     * <p>The time must be accurate to the minute.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1721561100</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The number of entries to return.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("Limit")
    public Long limit;

    /**
     * <p>The source of the queried data. Valid values:</p>
     * <ul>
     * <li><strong>block</strong>: statistics on blocked access sources</li>
     * <li><strong>visit</strong>: statistics on normal access sources</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>block</p>
     */
    @NameInMap("QueryType")
    public String queryType;

    /**
     * <p>The service region. Valid values:</p>
     * <ul>
     * <li><strong>cn</strong>: the Chinese mainland</li>
     * <li><strong>cn-hongkong</strong>: outside the Chinese mainland</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn</p>
     */
    @NameInMap("Region")
    public String region;

    /**
     * <p>The start time of the query. The value is a UNIX timestamp in seconds.</p>
     * <blockquote>
     * <p>The time must be accurate to the minute.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1701991920</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    public static DescribeDomainTopRefererRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeDomainTopRefererRequest self = new DescribeDomainTopRefererRequest();
        return TeaModel.build(map, self);
    }

    public DescribeDomainTopRefererRequest setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public DescribeDomainTopRefererRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public DescribeDomainTopRefererRequest setLimit(Long limit) {
        this.limit = limit;
        return this;
    }
    public Long getLimit() {
        return this.limit;
    }

    public DescribeDomainTopRefererRequest setQueryType(String queryType) {
        this.queryType = queryType;
        return this;
    }
    public String getQueryType() {
        return this.queryType;
    }

    public DescribeDomainTopRefererRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public DescribeDomainTopRefererRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

}
