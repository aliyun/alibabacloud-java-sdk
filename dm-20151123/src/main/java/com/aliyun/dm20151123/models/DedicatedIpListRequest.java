// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dm20151123.models;

import com.aliyun.tea.*;

public class DedicatedIpListRequest extends TeaModel {
    /**
     * <p>The keyword used to search for IP addresses.</p>
     * 
     * <strong>example:</strong>
     * <p>192.0.2</p>
     */
    @NameInMap("Keyword")
    public String keyword;

    /**
     * <p>The page number. Pages start from 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageIndex")
    public Integer pageIndex;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    public static DedicatedIpListRequest build(java.util.Map<String, ?> map) throws Exception {
        DedicatedIpListRequest self = new DedicatedIpListRequest();
        return TeaModel.build(map, self);
    }

    public DedicatedIpListRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public DedicatedIpListRequest setPageIndex(Integer pageIndex) {
        this.pageIndex = pageIndex;
        return this;
    }
    public Integer getPageIndex() {
        return this.pageIndex;
    }

    public DedicatedIpListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

}
