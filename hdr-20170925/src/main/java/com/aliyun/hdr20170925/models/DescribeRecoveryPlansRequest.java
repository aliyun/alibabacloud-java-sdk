// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeRecoveryPlansRequest extends TeaModel {
    /**
     * <p>The page number settings for paging in a paged query. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page settings for paging in a paged query. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The site pair ID.</p>
     * 
     * <strong>example:</strong>
     * <p>s-0005qxusucbii5ab6wuj</p>
     */
    @NameInMap("SitePairId")
    public String sitePairId;

    public static DescribeRecoveryPlansRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeRecoveryPlansRequest self = new DescribeRecoveryPlansRequest();
        return TeaModel.build(map, self);
    }

    public DescribeRecoveryPlansRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeRecoveryPlansRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeRecoveryPlansRequest setSitePairId(String sitePairId) {
        this.sitePairId = sitePairId;
        return this;
    }
    public String getSitePairId() {
        return this.sitePairId;
    }

}
