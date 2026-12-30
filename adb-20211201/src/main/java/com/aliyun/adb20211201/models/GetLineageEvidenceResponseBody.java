// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class GetLineageEvidenceResponseBody extends TeaModel {
    /**
     * <p>The details of the lineage evidence. If no corresponding evidence is found, the details are empty.</p>
     */
    @NameInMap("Data")
    public GetLineageEvidenceResponseBodyData data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1AD222E9-E606-4A42-BF6D-8A4442913CEF</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetLineageEvidenceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetLineageEvidenceResponseBody self = new GetLineageEvidenceResponseBody();
        return TeaModel.build(map, self);
    }

    public GetLineageEvidenceResponseBody setData(GetLineageEvidenceResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetLineageEvidenceResponseBodyData getData() {
        return this.data;
    }

    public GetLineageEvidenceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetLineageEvidenceResponseBodyData extends TeaModel {
        /**
         * <p>The process ID of the lineage evidence, which corresponds to the ProcessId in the request.</p>
         * 
         * <strong>example:</strong>
         * <p>202608061234567890</p>
         */
        @NameInMap("ProcessId")
        public String processId;

        /**
         * <p>The raw SQL recorded in the evidence, which may contain comments and literals. If the evidence originates from Spark, this field is an empty string.</p>
         * 
         * <strong>example:</strong>
         * <p>INSERT INTO sales.order_summary SELECT order_id, amount FROM sales.orders</p>
         */
        @NameInMap("RawSql")
        public String rawSql;

        public static GetLineageEvidenceResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetLineageEvidenceResponseBodyData self = new GetLineageEvidenceResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetLineageEvidenceResponseBodyData setProcessId(String processId) {
            this.processId = processId;
            return this;
        }
        public String getProcessId() {
            return this.processId;
        }

        public GetLineageEvidenceResponseBodyData setRawSql(String rawSql) {
            this.rawSql = rawSql;
            return this;
        }
        public String getRawSql() {
            return this.rawSql;
        }

    }

}
