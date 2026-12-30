// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class GetLineageObjectNameResponseBody extends TeaModel {
    /**
     * <p>The canonical physical identifier and object type of the lineage object.</p>
     */
    @NameInMap("Data")
    public GetLineageObjectNameResponseBodyData data;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>1AD222E9-E606-4A42-BF6D-8A4442913CEF</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetLineageObjectNameResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetLineageObjectNameResponseBody self = new GetLineageObjectNameResponseBody();
        return TeaModel.build(map, self);
    }

    public GetLineageObjectNameResponseBody setData(GetLineageObjectNameResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetLineageObjectNameResponseBodyData getData() {
        return this.data;
    }

    public GetLineageObjectNameResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetLineageObjectNameResponseBodyData extends TeaModel {
        /**
         * <p>The canonical physical identifier of the lineage object, which can be used as the ObjectName parameter in the GetLineageEdges or GetLineageLogicalObject operation.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE_COLUMN.adb.123456.col_1</p>
         */
        @NameInMap("ObjectName")
        public String objectName;

        /**
         * <p>The query granularity. A value of TABLE indicates a table or view, and a value of COLUMN indicates a column in a table or view.</p>
         * 
         * <strong>example:</strong>
         * <p>COLUMN</p>
         */
        @NameInMap("ObjectType")
        public String objectType;

        public static GetLineageObjectNameResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetLineageObjectNameResponseBodyData self = new GetLineageObjectNameResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetLineageObjectNameResponseBodyData setObjectName(String objectName) {
            this.objectName = objectName;
            return this;
        }
        public String getObjectName() {
            return this.objectName;
        }

        public GetLineageObjectNameResponseBodyData setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

    }

}
