// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class QueryContextModelResponseBody extends TeaModel {
    /**
     * <p>The array of result rows. Each row is an array whose elements correspond one-to-one in order with the header. An empty array [] is returned if no matches are found.</p>
     */
    @NameInMap("data")
    public java.util.List<java.util.List<String>> data;

    /**
     * <p>The array of column names. The columns vary based on the projection in the SPL query. If no explicit projection is specified, the default columns are kind, metadata, schema, and spec.</p>
     */
    @NameInMap("header")
    public java.util.List<String> header;

    public static QueryContextModelResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryContextModelResponseBody self = new QueryContextModelResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryContextModelResponseBody setData(java.util.List<java.util.List<String>> data) {
        this.data = data;
        return this;
    }
    public java.util.List<java.util.List<String>> getData() {
        return this.data;
    }

    public QueryContextModelResponseBody setHeader(java.util.List<String> header) {
        this.header = header;
        return this;
    }
    public java.util.List<String> getHeader() {
        return this.header;
    }

}
