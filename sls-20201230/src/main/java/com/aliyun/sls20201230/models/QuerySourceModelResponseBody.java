// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class QuerySourceModelResponseBody extends TeaModel {
    /**
     * <p>The data rows in the query result. If no data is matched, an empty array [] is returned.</p>
     */
    @NameInMap("data")
    public java.util.List<java.util.List<String>> data;

    /**
     * <p>The column names matched by this query. The order corresponds one-to-one with the values in each data row. If no results are found, an empty array [] is returned.</p>
     */
    @NameInMap("header")
    public java.util.List<String> header;

    public static QuerySourceModelResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QuerySourceModelResponseBody self = new QuerySourceModelResponseBody();
        return TeaModel.build(map, self);
    }

    public QuerySourceModelResponseBody setData(java.util.List<java.util.List<String>> data) {
        this.data = data;
        return this;
    }
    public java.util.List<java.util.List<String>> getData() {
        return this.data;
    }

    public QuerySourceModelResponseBody setHeader(java.util.List<String> header) {
        this.header = header;
        return this;
    }
    public java.util.List<String> getHeader() {
        return this.header;
    }

}
