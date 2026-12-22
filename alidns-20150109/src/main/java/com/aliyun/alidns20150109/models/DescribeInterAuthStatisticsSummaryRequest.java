// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribeInterAuthStatisticsSummaryRequest extends TeaModel {
    /**
     * <p>The sort direction. Valid values:</p>
     * <ul>
     * <li><p>DESC: descending order. This is the default value.</p>
     * </li>
     * <li><p>ASC: ascending order.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>DESC</p>
     */
    @NameInMap("Direction")
    public String direction;

    /**
     * <p>The domain name.</p>
     * 
     * <strong>example:</strong>
     * <p>example.com</p>
     */
    @NameInMap("DomainName")
    public String domainName;

    /**
     * <p>The end time of the query (timestamp, in milliseconds).</p>
     * <blockquote>
     * <p>Warning: If the query time span is too large and the volume of resolution logs for the queried domain name is too high, the query may time out or return inaccurate results.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1741526400000</p>
     */
    @NameInMap("EndTimestamp")
    public Long endTimestamp;

    /**
     * <p>The growth type used in the report for subdomains with sudden spikes or drops in request volume.</p>
     * 
     * <strong>example:</strong>
     * <p>up
     * down</p>
     */
    @NameInMap("GrowType")
    public String growType;

    /**
     * <p>The sort parameter. Valid values:</p>
     * <ul>
     * <li>createDate: sorts by creation time. If this parameter is empty, the results are sorted by creation time by default.</li>
     * <li>expireDate: sorts by expiration time.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("OrderBy")
    public String orderBy;

    /**
     * <p>The current page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page in a paged query. Maximum value: 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The sampling period. Valid values:</p>
     * <ul>
     * <li><p>DAY: day.</p>
     * </li>
     * <li><p>WEEK: week.</p>
     * </li>
     * <li><p>MONTH: month.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>DAY</p>
     */
    @NameInMap("Period")
    public String period;

    /**
     * <p>The DNS response code.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Rcode")
    public String rcode;

    /**
     * <p>The region of the resolution cluster.</p>
     * 
     * <strong>example:</strong>
     * <p>ap-southeast-3</p>
     */
    @NameInMap("ServerRegion")
    public String serverRegion;

    /**
     * <p>The route type. Valid values:</p>
     * <ul>
     * <li>cloud: cloud routes.</li>
     * <li>local: on-premises routes.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>File</p>
     */
    @NameInMap("SourceType")
    public String sourceType;

    /**
     * <p>The start time of the query (timestamp, in milliseconds).</p>
     * 
     * <strong>example:</strong>
     * <p>1516779348000</p>
     */
    @NameInMap("StartTimestamp")
    public Long startTimestamp;

    /**
     * <p>The type of the statistical metric.</p>
     * 
     * <strong>example:</strong>
     * <p>QTYPE_RATIO
     * Valid values:</p>
     * <ul>
     * <li>QTYPE_RATIO: the proportion of DNS request record types</li>
     * <li>RCODE_DOMAIN: the top domain names with negative responses</li>
     * <li>RCODE_SOURCE_IP: the top source IP addresses for a specific domain name with negative responses</li>
     * <li>REQUEST_ZONE: the ranking of domain name request volumes at the zone level</li>
     * <li>REQUEST_DOMAIN: the ranking of subdomain request volumes at the domain name level</li>
     * <li>SOURCE_REGION: the geographical distribution of request sources</li>
     * <li>SOURCE_ISP: the Internet Service Provider (ISP) distribution of request sources</li>
     * <li>SOURCE_IP: the details of source IP addresses, including region, ISP, and proportion</li>
     * <li>LINE_HIT: the details of resolution line hits</li>
     * <li>LINE_RATIO: the traffic proportion of resolution lines</li>
     * </ul>
     */
    @NameInMap("StatisticalType")
    public String statisticalType;

    /**
     * <p>The zone name.</p>
     * 
     * <strong>example:</strong>
     * <p>example.com</p>
     */
    @NameInMap("ZoneName")
    public String zoneName;

    public static DescribeInterAuthStatisticsSummaryRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeInterAuthStatisticsSummaryRequest self = new DescribeInterAuthStatisticsSummaryRequest();
        return TeaModel.build(map, self);
    }

    public DescribeInterAuthStatisticsSummaryRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }
    public String getDirection() {
        return this.direction;
    }

    public DescribeInterAuthStatisticsSummaryRequest setDomainName(String domainName) {
        this.domainName = domainName;
        return this;
    }
    public String getDomainName() {
        return this.domainName;
    }

    public DescribeInterAuthStatisticsSummaryRequest setEndTimestamp(Long endTimestamp) {
        this.endTimestamp = endTimestamp;
        return this;
    }
    public Long getEndTimestamp() {
        return this.endTimestamp;
    }

    public DescribeInterAuthStatisticsSummaryRequest setGrowType(String growType) {
        this.growType = growType;
        return this;
    }
    public String getGrowType() {
        return this.growType;
    }

    public DescribeInterAuthStatisticsSummaryRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public String getOrderBy() {
        return this.orderBy;
    }

    public DescribeInterAuthStatisticsSummaryRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeInterAuthStatisticsSummaryRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeInterAuthStatisticsSummaryRequest setPeriod(String period) {
        this.period = period;
        return this;
    }
    public String getPeriod() {
        return this.period;
    }

    public DescribeInterAuthStatisticsSummaryRequest setRcode(String rcode) {
        this.rcode = rcode;
        return this;
    }
    public String getRcode() {
        return this.rcode;
    }

    public DescribeInterAuthStatisticsSummaryRequest setServerRegion(String serverRegion) {
        this.serverRegion = serverRegion;
        return this;
    }
    public String getServerRegion() {
        return this.serverRegion;
    }

    public DescribeInterAuthStatisticsSummaryRequest setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

    public DescribeInterAuthStatisticsSummaryRequest setStartTimestamp(Long startTimestamp) {
        this.startTimestamp = startTimestamp;
        return this;
    }
    public Long getStartTimestamp() {
        return this.startTimestamp;
    }

    public DescribeInterAuthStatisticsSummaryRequest setStatisticalType(String statisticalType) {
        this.statisticalType = statisticalType;
        return this;
    }
    public String getStatisticalType() {
        return this.statisticalType;
    }

    public DescribeInterAuthStatisticsSummaryRequest setZoneName(String zoneName) {
        this.zoneName = zoneName;
        return this;
    }
    public String getZoneName() {
        return this.zoneName;
    }

}
