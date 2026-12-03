// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetSpeedResponseBody extends TeaModel {
    /**
     * <p>The migration speed statistics.</p>
     */
    @NameInMap("data")
    public GetSpeedResponseBodyData data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetSpeedResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSpeedResponseBody self = new GetSpeedResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSpeedResponseBody setData(GetSpeedResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetSpeedResponseBodyData getData() {
        return this.data;
    }

    public GetSpeedResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetSpeedResponseBodyDataDetailValue extends TeaModel {
        /**
         * <p>The actual data volume read for completed migration tasks, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>1048576000</p>
         */
        @NameInMap("readSize")
        public Long readSize;

        /**
         * <p>The planned data volume of completed migration tasks, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>1073741824</p>
         */
        @NameInMap("size")
        public Long size;

        /**
         * <p>The statistical time. The format is yyyy-MM-dd when statistics are collected by day, and yyyy-MM-dd&quot;T&quot;HH when statistics are collected by hour.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-01-01</p>
         */
        @NameInMap("time")
        public String time;

        public static GetSpeedResponseBodyDataDetailValue build(java.util.Map<String, ?> map) throws Exception {
            GetSpeedResponseBodyDataDetailValue self = new GetSpeedResponseBodyDataDetailValue();
            return TeaModel.build(map, self);
        }

        public GetSpeedResponseBodyDataDetailValue setReadSize(Long readSize) {
            this.readSize = readSize;
            return this;
        }
        public Long getReadSize() {
            return this.readSize;
        }

        public GetSpeedResponseBodyDataDetailValue setSize(Long size) {
            this.size = size;
            return this;
        }
        public Long getSize() {
            return this.size;
        }

        public GetSpeedResponseBodyDataDetailValue setTime(String time) {
            this.time = time;
            return this;
        }
        public String getTime() {
            return this.time;
        }

    }

    public static class GetSpeedResponseBodyDataDetail extends TeaModel {
        /**
         * <p>The data source ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("sourceId")
        public Long sourceId;

        /**
         * <p>The data source name.</p>
         * 
         * <strong>example:</strong>
         * <p>source_demo</p>
         */
        @NameInMap("sourceName")
        public String sourceName;

        /**
         * <p>The list of migration data volumes aggregated by the specified granularity for the data source.</p>
         */
        @NameInMap("value")
        public java.util.List<GetSpeedResponseBodyDataDetailValue> value;

        public static GetSpeedResponseBodyDataDetail build(java.util.Map<String, ?> map) throws Exception {
            GetSpeedResponseBodyDataDetail self = new GetSpeedResponseBodyDataDetail();
            return TeaModel.build(map, self);
        }

        public GetSpeedResponseBodyDataDetail setSourceId(Long sourceId) {
            this.sourceId = sourceId;
            return this;
        }
        public Long getSourceId() {
            return this.sourceId;
        }

        public GetSpeedResponseBodyDataDetail setSourceName(String sourceName) {
            this.sourceName = sourceName;
            return this;
        }
        public String getSourceName() {
            return this.sourceName;
        }

        public GetSpeedResponseBodyDataDetail setValue(java.util.List<GetSpeedResponseBodyDataDetailValue> value) {
            this.value = value;
            return this;
        }
        public java.util.List<GetSpeedResponseBodyDataDetailValue> getValue() {
            return this.value;
        }

    }

    public static class GetSpeedResponseBodyData extends TeaModel {
        /**
         * <p>The list of statistics on the migration data volume for each data source.</p>
         */
        @NameInMap("detail")
        public java.util.List<GetSpeedResponseBodyDataDetail> detail;

        public static GetSpeedResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetSpeedResponseBodyData self = new GetSpeedResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetSpeedResponseBodyData setDetail(java.util.List<GetSpeedResponseBodyDataDetail> detail) {
            this.detail = detail;
            return this;
        }
        public java.util.List<GetSpeedResponseBodyDataDetail> getDetail() {
            return this.detail;
        }

    }

}
