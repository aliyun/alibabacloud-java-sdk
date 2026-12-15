// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class ListOSSExportsResponseBody extends TeaModel {
    /**
     * <p>The number of OSS data shipping jobs listed.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("count")
    public Integer count;

    /**
     * <p>The list of OSS data shipping jobs.</p>
     */
    @NameInMap("results")
    public java.util.List<OSSExport> results;

    /**
     * <p>The total number of OSS data shipping jobs under the specified project.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("total")
    public Integer total;

    public static ListOSSExportsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListOSSExportsResponseBody self = new ListOSSExportsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListOSSExportsResponseBody setCount(Integer count) {
        this.count = count;
        return this;
    }
    public Integer getCount() {
        return this.count;
    }

    public ListOSSExportsResponseBody setResults(java.util.List<OSSExport> results) {
        this.results = results;
        return this;
    }
    public java.util.List<OSSExport> getResults() {
        return this.results;
    }

    public ListOSSExportsResponseBody setTotal(Integer total) {
        this.total = total;
        return this;
    }
    public Integer getTotal() {
        return this.total;
    }

}
