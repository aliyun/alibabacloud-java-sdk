// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribePdnsThreatStatisticsRequest extends TeaModel {
    /**
     * <p>The sort order. Valid values: ASC for ascending order and DESC for descending order.</p>
     * 
     * <strong>example:</strong>
     * <p>DESC</p>
     */
    @NameInMap("Direction")
    public String direction;

    /**
     * <p>The primary domain name.</p>
     * 
     * <strong>example:</strong>
     * <p>example.com</p>
     */
    @NameInMap("DomainName")
    public String domainName;

    /**
     * <p>The end date of the query. Format: YYYY-MM-DD.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-07-01</p>
     */
    @NameInMap("EndDate")
    public String endDate;

    /**
     * <p>Specifies the language of the request and response. Valid values: zh for Chinese and en for English. Default value: zh.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The field used to sort results. Valid values: totalCount, domainCount, latestThreatTime, and timestamp.</p>
     * 
     * <strong>example:</strong>
     * <p>totalCount</p>
     */
    @NameInMap("OrderBy")
    public String orderBy;

    /**
     * <p>The page number. Pages start from 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Long pageNumber;

    /**
     * <p>The number of entries to return per page in a paging query.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Long pageSize;

    /**
     * <p>The start date of the query. Format: YYYY-MM-DD.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-06-14</p>
     */
    @NameInMap("StartDate")
    public String startDate;

    /**
     * <p>The subdomain name.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://www.example.com">www.example.com</a></p>
     */
    @NameInMap("SubDomain")
    public String subDomain;

    /**
     * <p>The threat level used to filter results.</p>
     * 
     * <strong>example:</strong>
     * <p>HIGH</p>
     */
    @NameInMap("ThreatLevel")
    public String threatLevel;

    /**
     * <p>The source IP address of the threat request used to filter results.</p>
     * 
     * <strong>example:</strong>
     * <p>192.168.1.1</p>
     */
    @NameInMap("ThreatSourceIp")
    public String threatSourceIp;

    /**
     * <p>The threat type used to filter results.</p>
     * 
     * <strong>example:</strong>
     * <p>MALWARE</p>
     */
    @NameInMap("ThreatType")
    public String threatType;

    /**
     * <p>The type of the threat statistics list. Valid values: DOMAIN, SUB_DOMAIN, THREAT_EVENT, THREAT_SOURCE, and THREAT_DETAIL.</p>
     * 
     * <strong>example:</strong>
     * <p>DOMAIN</p>
     */
    @NameInMap("Type")
    public String type;

    public static DescribePdnsThreatStatisticsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribePdnsThreatStatisticsRequest self = new DescribePdnsThreatStatisticsRequest();
        return TeaModel.build(map, self);
    }

    public DescribePdnsThreatStatisticsRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }
    public String getDirection() {
        return this.direction;
    }

    public DescribePdnsThreatStatisticsRequest setDomainName(String domainName) {
        this.domainName = domainName;
        return this;
    }
    public String getDomainName() {
        return this.domainName;
    }

    public DescribePdnsThreatStatisticsRequest setEndDate(String endDate) {
        this.endDate = endDate;
        return this;
    }
    public String getEndDate() {
        return this.endDate;
    }

    public DescribePdnsThreatStatisticsRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribePdnsThreatStatisticsRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public String getOrderBy() {
        return this.orderBy;
    }

    public DescribePdnsThreatStatisticsRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public DescribePdnsThreatStatisticsRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public DescribePdnsThreatStatisticsRequest setStartDate(String startDate) {
        this.startDate = startDate;
        return this;
    }
    public String getStartDate() {
        return this.startDate;
    }

    public DescribePdnsThreatStatisticsRequest setSubDomain(String subDomain) {
        this.subDomain = subDomain;
        return this;
    }
    public String getSubDomain() {
        return this.subDomain;
    }

    public DescribePdnsThreatStatisticsRequest setThreatLevel(String threatLevel) {
        this.threatLevel = threatLevel;
        return this;
    }
    public String getThreatLevel() {
        return this.threatLevel;
    }

    public DescribePdnsThreatStatisticsRequest setThreatSourceIp(String threatSourceIp) {
        this.threatSourceIp = threatSourceIp;
        return this;
    }
    public String getThreatSourceIp() {
        return this.threatSourceIp;
    }

    public DescribePdnsThreatStatisticsRequest setThreatType(String threatType) {
        this.threatType = threatType;
        return this;
    }
    public String getThreatType() {
        return this.threatType;
    }

    public DescribePdnsThreatStatisticsRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
