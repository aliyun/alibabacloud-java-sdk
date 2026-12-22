// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribePdnsThreatLogsRequest extends TeaModel {
    /**
     * <p>The end date of the query. Format: YYYY-MM-DD.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-07-01</p>
     */
    @NameInMap("EndDate")
    public String endDate;

    /**
     * <p>The keyword used to query threat log content.</p>
     * 
     * <strong>example:</strong>
     * <p>example.com</p>
     */
    @NameInMap("Keyword")
    public String keyword;

    /**
     * <p>Specifies the language of the request and response. Valid values: zh for Chinese and en for English. Default value: zh.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The page number. Pages start from 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Long pageNumber;

    /**
     * <p>The number of records to return per page in a paging query.</p>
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
     * <p>Filters results by threat level.</p>
     * 
     * <strong>example:</strong>
     * <p>HIGH</p>
     */
    @NameInMap("ThreatLevel")
    public String threatLevel;

    /**
     * <p>Filters results by the source IP address of the threat request.</p>
     * 
     * <strong>example:</strong>
     * <p>192.168.1.1</p>
     */
    @NameInMap("ThreatSourceIp")
    public String threatSourceIp;

    /**
     * <p>Filters results by threat type.</p>
     * 
     * <strong>example:</strong>
     * <p>MALWARE</p>
     */
    @NameInMap("ThreatType")
    public String threatType;

    public static DescribePdnsThreatLogsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribePdnsThreatLogsRequest self = new DescribePdnsThreatLogsRequest();
        return TeaModel.build(map, self);
    }

    public DescribePdnsThreatLogsRequest setEndDate(String endDate) {
        this.endDate = endDate;
        return this;
    }
    public String getEndDate() {
        return this.endDate;
    }

    public DescribePdnsThreatLogsRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public DescribePdnsThreatLogsRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribePdnsThreatLogsRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public DescribePdnsThreatLogsRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public DescribePdnsThreatLogsRequest setStartDate(String startDate) {
        this.startDate = startDate;
        return this;
    }
    public String getStartDate() {
        return this.startDate;
    }

    public DescribePdnsThreatLogsRequest setThreatLevel(String threatLevel) {
        this.threatLevel = threatLevel;
        return this;
    }
    public String getThreatLevel() {
        return this.threatLevel;
    }

    public DescribePdnsThreatLogsRequest setThreatSourceIp(String threatSourceIp) {
        this.threatSourceIp = threatSourceIp;
        return this;
    }
    public String getThreatSourceIp() {
        return this.threatSourceIp;
    }

    public DescribePdnsThreatLogsRequest setThreatType(String threatType) {
        this.threatType = threatType;
        return this;
    }
    public String getThreatType() {
        return this.threatType;
    }

}
