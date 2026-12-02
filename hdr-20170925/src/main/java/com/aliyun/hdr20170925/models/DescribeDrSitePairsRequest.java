// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeDrSitePairsRequest extends TeaModel {
    /**
     * <p>The page number of the current page in a paged query. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page in a paged query. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>format is JSON list String</p>
     * 
     * <strong>example:</strong>
     * <p>s-0007l1j3pd3vpljjlpv3,s-000es8qawka2wsqqsw2a</p>
     */
    @NameInMap("SitePairIds")
    public String sitePairIds;

    /**
     * <p>filter by site pair type, split with ,</p>
     * 
     * <strong>example:</strong>
     * <p>zone2zone</p>
     */
    @NameInMap("SitePairType")
    public String sitePairType;

    /**
     * <p>query statistics</p>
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
