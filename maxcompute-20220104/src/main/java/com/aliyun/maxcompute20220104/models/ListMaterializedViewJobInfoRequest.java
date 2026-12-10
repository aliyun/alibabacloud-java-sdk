// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListMaterializedViewJobInfoRequest extends TeaModel {
    /**
     * <p>The start date for job statistics, including the current day. If this parameter is omitted, the query starts from 5 days before the current date. The format is yyyyMMdd.</p>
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

    public static ListMaterializedViewJobInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        ListMaterializedViewJobInfoRequest self = new ListMaterializedViewJobInfoRequest();
        return TeaModel.build(map, self);
    }

    public ListMaterializedViewJobInfoRequest setFrom(String from) {
        this.from = from;
        return this;
    }
    public String getFrom() {
        return this.from;
    }

    public ListMaterializedViewJobInfoRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public ListMaterializedViewJobInfoRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

}
