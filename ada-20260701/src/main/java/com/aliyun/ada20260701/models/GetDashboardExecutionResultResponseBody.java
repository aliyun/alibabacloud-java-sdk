// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class GetDashboardExecutionResultResponseBody extends TeaModel {
    /**
     * <p>The ordered array of column metadata for the result set, including <code>Name</code>, <code>Type</code>, and <code>Nullable</code>. The order matches the cell order in each row of <code>Rows</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;Name&quot;:&quot;dt&quot;,&quot;Type&quot;:&quot;DATE&quot;,&quot;Nullable&quot;:false},{&quot;Name&quot;:&quot;revenue&quot;,&quot;Type&quot;:&quot;DECIMAL&quot;,&quot;Nullable&quot;:false}]</p>
     */
    @NameInMap("Columns")
    public java.util.List<GetDashboardExecutionResultResponseBodyColumns> columns;

    /**
     * <p>The opaque pagination token for the next page. This parameter is empty or not returned when all rows have been read.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJrIjoicmVzdWx0In0.0123456789abcdef012345</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The unique identity of the request, used for Tracing Analysis and troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The serialized two-dimensional JSON array string of the result rows for the current page. Each cell is a string, number, Boolean, or <code>null</code>. <code>DECIMAL</code> values are uniformly output as strings.</p>
     * 
     * <strong>example:</strong>
     * <p>[[&quot;2026-11-19&quot;,&quot;128450.5&quot;],[&quot;2026-11-20&quot;,&quot;135210.0&quot;]]</p>
     */
    @NameInMap("Rows")
    public String rows;

    /**
     * <p>The total number of rows in the result set for this query.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static GetDashboardExecutionResultResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetDashboardExecutionResultResponseBody self = new GetDashboardExecutionResultResponseBody();
        return TeaModel.build(map, self);
    }

    public GetDashboardExecutionResultResponseBody setColumns(java.util.List<GetDashboardExecutionResultResponseBodyColumns> columns) {
        this.columns = columns;
        return this;
    }
    public java.util.List<GetDashboardExecutionResultResponseBodyColumns> getColumns() {
        return this.columns;
    }

    public GetDashboardExecutionResultResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public GetDashboardExecutionResultResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetDashboardExecutionResultResponseBody setRows(String rows) {
        this.rows = rows;
        return this;
    }
    public String getRows() {
        return this.rows;
    }

    public GetDashboardExecutionResultResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class GetDashboardExecutionResultResponseBodyColumns extends TeaModel {
        /**
         * <p>The name of the query result column.</p>
         * 
         * <strong>example:</strong>
         * <p>revenue</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>Specifies whether the cells in this column can be <code>null</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Nullable")
        public Boolean nullable;

        /**
         * <p>The physical type of the column. Valid values: <code>STRING</code>, <code>INTEGER</code>, <code>DECIMAL</code>, <code>BOOLEAN</code>, <code>DATE</code>, and <code>DATETIME</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>DECIMAL</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetDashboardExecutionResultResponseBodyColumns build(java.util.Map<String, ?> map) throws Exception {
            GetDashboardExecutionResultResponseBodyColumns self = new GetDashboardExecutionResultResponseBodyColumns();
            return TeaModel.build(map, self);
        }

        public GetDashboardExecutionResultResponseBodyColumns setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDashboardExecutionResultResponseBodyColumns setNullable(Boolean nullable) {
            this.nullable = nullable;
            return this;
        }
        public Boolean getNullable() {
            return this.nullable;
        }

        public GetDashboardExecutionResultResponseBodyColumns setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
