// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribeInternetDnsLogsRequest extends TeaModel {
    /**
     * <p>The ID of the dedicated configuration for Public DNS.</p>
     * 
     * <strong>example:</strong>
     * <p>51**4</p>
     */
    @NameInMap("AccountId")
    public Long accountId;

    /**
     * <p>The domain name.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://www.example.com">www.example.com</a></p>
     */
    @NameInMap("DomainName")
    public String domainName;

    /**
     * <p>The end time of the query. The value is a timestamp in milliseconds.</p>
     * <blockquote>
     * <p>Warning: If the query time span is large and the volume of DNS resolution logs for the queried domain name is excessive, the query may time out or return inaccurate results.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1741526400000</p>
     */
    @NameInMap("EndTimestamp")
    public Long endTimestamp;

    /**
     * <p>The language of the returned value. Valid values:</p>
     * <ul>
     * <li>zh: Chinese</li>
     * <li>en: English</li>
     * </ul>
     * <p>Default value: en.</p>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The module type. Valid values:</p>
     * <ul>
     * <li>AUTHORITY: Internet authoritative DNS (default).</li>
     * <li>RECURSION: Internet recursive DNS.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>AUTHORITY</p>
     */
    @NameInMap("Module")
    public String module;

    /**
     * <p>The page number. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The page size for paging in a paged query.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>Specifies whether to enable precise sorting. The performance of imprecise sorting is higher than that of precise sorting. Default value: FALSE. Valid values:</p>
     * <ul>
     * <li>FALSE: Imprecise sorting.</li>
     * <li>TRUE: Precise sorting.</li>
     * </ul>
     */
    @NameInMap("PreciseSort")
    public Boolean preciseSort;

    /**
     * <p>The query parameters. Valid values:</p>
     * <ul>
     * <li>sourceIp: The source IP address.</li>
     * <li>queryNameFuzzy: The domain name (fuzzy match).</li>
     * <li>queryType: The record type.</li>
     * <li>value: The DNS resolution result.</li>
     * <li>status: The status.</li>
     * <li>serverIp: The IP address of the DNS server.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;sourceIp&quot;:&quot;59.82.XX.XX&quot;,&quot;queryType&quot;:&quot;A&quot;}</p>
     */
    @NameInMap("QueryCondition")
    public String queryCondition;

    /**
     * <p>The access protocol type for Internet recursive DNS resolution. Valid values: HTTPDNS and UDP.</p>
     * 
     * <strong>example:</strong>
     * <p>HTTPDNS</p>
     */
    @NameInMap("RecursionProtocolType")
    public String recursionProtocolType;

    /**
     * <p>The start time of the query. The value is a timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1738848000000</p>
     */
    @NameInMap("StartTimestamp")
    public Long startTimestamp;

    public static DescribeInternetDnsLogsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeInternetDnsLogsRequest self = new DescribeInternetDnsLogsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeInternetDnsLogsRequest setAccountId(Long accountId) {
        this.accountId = accountId;
        return this;
    }
    public Long getAccountId() {
        return this.accountId;
    }

    public DescribeInternetDnsLogsRequest setDomainName(String domainName) {
        this.domainName = domainName;
        return this;
    }
    public String getDomainName() {
        return this.domainName;
    }

    public DescribeInternetDnsLogsRequest setEndTimestamp(Long endTimestamp) {
        this.endTimestamp = endTimestamp;
        return this;
    }
    public Long getEndTimestamp() {
        return this.endTimestamp;
    }

    public DescribeInternetDnsLogsRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeInternetDnsLogsRequest setModule(String module) {
        this.module = module;
        return this;
    }
    public String getModule() {
        return this.module;
    }

    public DescribeInternetDnsLogsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeInternetDnsLogsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeInternetDnsLogsRequest setPreciseSort(Boolean preciseSort) {
        this.preciseSort = preciseSort;
        return this;
    }
    public Boolean getPreciseSort() {
        return this.preciseSort;
    }

    public DescribeInternetDnsLogsRequest setQueryCondition(String queryCondition) {
        this.queryCondition = queryCondition;
        return this;
    }
    public String getQueryCondition() {
        return this.queryCondition;
    }

    public DescribeInternetDnsLogsRequest setRecursionProtocolType(String recursionProtocolType) {
        this.recursionProtocolType = recursionProtocolType;
        return this;
    }
    public String getRecursionProtocolType() {
        return this.recursionProtocolType;
    }

    public DescribeInternetDnsLogsRequest setStartTimestamp(Long startTimestamp) {
        this.startTimestamp = startTimestamp;
        return this;
    }
    public Long getStartTimestamp() {
        return this.startTimestamp;
    }

}
