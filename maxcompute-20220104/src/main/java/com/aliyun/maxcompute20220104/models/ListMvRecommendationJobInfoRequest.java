// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListMvRecommendationJobInfoRequest extends TeaModel {
    /**
     * <p>The start date for job statistics, inclusive. If this parameter is not specified, the query starts from 5 days before the current date. The format is yyyyMMdd.</p>
     * 
     * <strong>example:</strong>
     * <p>20261120</p>
     */
    @NameInMap("from")
    public String from;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Long pageNumber;

    /**
     * <p>The number of entries per page. The value must be a positive integer. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    public static ListMvRecommendationJobInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        ListMvRecommendationJobInfoRequest self = new ListMvRecommendationJobInfoRequest();
        return TeaModel.build(map, self);
    }

    public ListMvRecommendationJobInfoRequest setFrom(String from) {
        this.from = from;
        return this;
    }
    public String getFrom() {
        return this.from;
    }

    public ListMvRecommendationJobInfoRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public ListMvRecommendationJobInfoRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

}
