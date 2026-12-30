// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class GetLineageLogicalObjectResponseBody extends TeaModel {
    /**
     * <p>The current logical information of the lineage object. If no matching metadata is found, only the object type is returned and the other names are left empty.</p>
     */
    @NameInMap("Data")
    public GetLineageLogicalObjectResponseBodyData data;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>1AD222E9-E606-4A42-BF6D-8A4442913CEF</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetLineageLogicalObjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetLineageLogicalObjectResponseBody self = new GetLineageLogicalObjectResponseBody();
        return TeaModel.build(map, self);
    }

    public GetLineageLogicalObjectResponseBody setData(GetLineageLogicalObjectResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetLineageLogicalObjectResponseBodyData getData() {
        return this.data;
    }

    public GetLineageLogicalObjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetLineageLogicalObjectResponseBodyData extends TeaModel {
        /**
         * <p>The name of the catalog to which the object belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>adb</p>
         */
        @NameInMap("Catalog")
        public String catalog;

        /**
         * <p>The logical name of the column. This field is empty when a table or view is queried.</p>
         * 
         * <strong>example:</strong>
         * <p>order_id</p>
         */
        @NameInMap("Column")
        public String column;

        /**
         * <p>The object type. A value of TABLE indicates a table, TABLE_COLUMN indicates a column in a table, VIEW indicates a view, and VIEW_COLUMN indicates a column in a view.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE_COLUMN</p>
         */
        @NameInMap("ObjectType")
        public String objectType;

        /**
         * <p>The name of the database to which the object belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>sales</p>
         */
        @NameInMap("Schema")
        public String schema;

        /**
         * <p>The name of the table or view that corresponds to the object.</p>
         * 
         * <strong>example:</strong>
         * <p>orders</p>
         */
        @NameInMap("Table")
        public String table;

        public static GetLineageLogicalObjectResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetLineageLogicalObjectResponseBodyData self = new GetLineageLogicalObjectResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetLineageLogicalObjectResponseBodyData setCatalog(String catalog) {
            this.catalog = catalog;
            return this;
        }
        public String getCatalog() {
            return this.catalog;
        }

        public GetLineageLogicalObjectResponseBodyData setColumn(String column) {
            this.column = column;
            return this;
        }
        public String getColumn() {
            return this.column;
        }

        public GetLineageLogicalObjectResponseBodyData setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public GetLineageLogicalObjectResponseBodyData setSchema(String schema) {
            this.schema = schema;
            return this;
        }
        public String getSchema() {
            return this.schema;
        }

        public GetLineageLogicalObjectResponseBodyData setTable(String table) {
            this.table = table;
            return this;
        }
        public String getTable() {
            return this.table;
        }

    }

}
