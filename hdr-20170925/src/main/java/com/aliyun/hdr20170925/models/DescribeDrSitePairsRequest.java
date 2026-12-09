// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeDrSitePairsRequest extends TeaModel {
    /**
     * <p>The current page number for a paging query. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page for a paging query. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The list of site pair IDs. Separate multiple IDs with commas. JSON array strings starting with a bracket are also supported.</p>
     * 
     * <strong>example:</strong>
     * <p>s-0007l1j3pd3vpljjlpv3,s-000es8qawka2wsqqsw2a</p>
     */
    @NameInMap("SitePairIds")
    public String sitePairIds;

    /**
     * <p>Filters site pairs by disaster recovery type. Separate multiple values with commas. JSON array strings are also supported. Valid values:</p>
     * <ul>
     * <li>zone2zone: Cross-zone disaster recovery.</li>
     * <li>cloud2cloud: Cross-region disaster recovery.</li>
     * <li>cross2cloud: Cross-cloud disaster recovery.</li>
     * <li>onpremise2cloud: On-premises to Alibaba Cloud.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zone2zone</p>
     */
    @NameInMap("SitePairType")
    public String sitePairType;

    /**
     * <p>Specifies whether to return statistics information. Valid values:</p>
     * <ul>
     * <li>true: Returns statistics information such as the number of protection groups.</li>
     * <li>false: Does not return statistics information.</li>
     * </ul>
     */
    @NameInMap("Statistics")
    public Boolean statistics;

    public static DescribeDrSitePairsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeDrSitePairsRequest self = new DescribeDrSitePairsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeDrSitePairsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeDrSitePairsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeDrSitePairsRequest setSitePairIds(String sitePairIds) {
        this.sitePairIds = sitePairIds;
        return this;
    }
    public String getSitePairIds() {
        return this.sitePairIds;
    }

    public DescribeDrSitePairsRequest setSitePairType(String sitePairType) {
        this.sitePairType = sitePairType;
        return this;
    }
    public String getSitePairType() {
        return this.sitePairType;
    }

    public DescribeDrSitePairsRequest setStatistics(Boolean statistics) {
        this.statistics = statistics;
        return this;
    }
    public Boolean getStatistics() {
        return this.statistics;
    }

}
