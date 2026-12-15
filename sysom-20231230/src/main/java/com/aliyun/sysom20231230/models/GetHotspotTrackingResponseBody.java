// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sysom20231230.models;

import com.aliyun.tea.*;

public class GetHotspotTrackingResponseBody extends TeaModel {
    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>SysomOpenAPI.ServerError</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The response data.</p>
     */
    @NameInMap("data")
    public GetHotspotTrackingResponseBodyData data;

    /**
     * <p>The response message.</p>
     * 
     * <strong>example:</strong>
     * <p>Success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>2D693121-C925-5154-8DF6-C09A8B369822</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetHotspotTrackingResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetHotspotTrackingResponseBody self = new GetHotspotTrackingResponseBody();
        return TeaModel.build(map, self);
    }

    public GetHotspotTrackingResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetHotspotTrackingResponseBody setData(GetHotspotTrackingResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetHotspotTrackingResponseBodyData getData() {
        return this.data;
    }

    public GetHotspotTrackingResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetHotspotTrackingResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetHotspotTrackingResponseBodyDataFlame extends TeaModel {
        /**
         * <p>The list of column names.</p>
         */
        @NameInMap("columns")
        public java.util.List<String> columns;

        /**
         * <p>The list of flame graph data.</p>
         */
        @NameInMap("values")
        public java.util.List<java.util.List<String>> values;

        public static GetHotspotTrackingResponseBodyDataFlame build(java.util.Map<String, ?> map) throws Exception {
            GetHotspotTrackingResponseBodyDataFlame self = new GetHotspotTrackingResponseBodyDataFlame();
            return TeaModel.build(map, self);
        }

        public GetHotspotTrackingResponseBodyDataFlame setColumns(java.util.List<String> columns) {
            this.columns = columns;
            return this;
        }
        public java.util.List<String> getColumns() {
            return this.columns;
        }

        public GetHotspotTrackingResponseBodyDataFlame setValues(java.util.List<java.util.List<String>> values) {
            this.values = values;
            return this;
        }
        public java.util.List<java.util.List<String>> getValues() {
            return this.values;
        }

    }

    public static class GetHotspotTrackingResponseBodyDataSeries extends TeaModel {
        /**
         * <p>The list of column names.</p>
         */
        @NameInMap("columns")
        public java.util.List<String> columns;

        /**
         * <p>The list of hot spot time series data.</p>
         */
        @NameInMap("values")
        public java.util.List<java.util.List<String>> values;

        public static GetHotspotTrackingResponseBodyDataSeries build(java.util.Map<String, ?> map) throws Exception {
            GetHotspotTrackingResponseBodyDataSeries self = new GetHotspotTrackingResponseBodyDataSeries();
            return TeaModel.build(map, self);
        }

        public GetHotspotTrackingResponseBodyDataSeries setColumns(java.util.List<String> columns) {
            this.columns = columns;
            return this;
        }
        public java.util.List<String> getColumns() {
            return this.columns;
        }

        public GetHotspotTrackingResponseBodyDataSeries setValues(java.util.List<java.util.List<String>> values) {
            this.values = values;
            return this;
        }
        public java.util.List<java.util.List<String>> getValues() {
            return this.values;
        }

    }

    public static class GetHotspotTrackingResponseBodyData extends TeaModel {
        /**
         * <p>The name of the pod to query.</p>
         * 
         * <strong>example:</strong>
         * <p>sm-20--ee233716-be50-4fe5-83fb-b75ab0476105</p>
         */
        @NameInMap("cgroup")
        public String cgroup;

        /**
         * <p>The flame graph data.</p>
         */
        @NameInMap("flame")
        public GetHotspotTrackingResponseBodyDataFlame flame;

        /**
         * <p>The pod scope for the query.</p>
         * 
         * <strong>example:</strong>
         * <p>all</p>
         */
        @NameInMap("podScope")
        public String podScope;

        /**
         * <p>The list of data.</p>
         */
        @NameInMap("series")
        public GetHotspotTrackingResponseBodyDataSeries series;

        /**
         * <p>The name of the table to query.</p>
         * 
         * <strong>example:</strong>
         * <p>prof_atp_java</p>
         */
        @NameInMap("table")
        public String table;

        public static GetHotspotTrackingResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetHotspotTrackingResponseBodyData self = new GetHotspotTrackingResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetHotspotTrackingResponseBodyData setCgroup(String cgroup) {
            this.cgroup = cgroup;
            return this;
        }
        public String getCgroup() {
            return this.cgroup;
        }

        public GetHotspotTrackingResponseBodyData setFlame(GetHotspotTrackingResponseBodyDataFlame flame) {
            this.flame = flame;
            return this;
        }
        public GetHotspotTrackingResponseBodyDataFlame getFlame() {
            return this.flame;
        }

        public GetHotspotTrackingResponseBodyData setPodScope(String podScope) {
            this.podScope = podScope;
            return this;
        }
        public String getPodScope() {
            return this.podScope;
        }

        public GetHotspotTrackingResponseBodyData setSeries(GetHotspotTrackingResponseBodyDataSeries series) {
            this.series = series;
            return this;
        }
        public GetHotspotTrackingResponseBodyDataSeries getSeries() {
            return this.series;
        }

        public GetHotspotTrackingResponseBodyData setTable(String table) {
            this.table = table;
            return this;
        }
        public String getTable() {
            return this.table;
        }

    }

}
