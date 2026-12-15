// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sysom20231230.models;

import com.aliyun.tea.*;

public class GetHotSpotUniqListResponseBody extends TeaModel {
    /**
     * <p>The status code.</p>
     * <ul>
     * <li><code>code == Success</code>: The authorization is successful.</li>
     * <li>Other status codes indicate that the authorization failed. If the authorization fails, check the <code>message</code> field for the detailed fault message.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Success</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The response data.</p>
     */
    @NameInMap("data")
    public GetHotSpotUniqListResponseBodyData data;

    /**
     * <p>The response message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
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

    /**
     * <p>Indicates whether the API call is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public String success;

    public static GetHotSpotUniqListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetHotSpotUniqListResponseBody self = new GetHotSpotUniqListResponseBody();
        return TeaModel.build(map, self);
    }

    public GetHotSpotUniqListResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetHotSpotUniqListResponseBody setData(GetHotSpotUniqListResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetHotSpotUniqListResponseBodyData getData() {
        return this.data;
    }

    public GetHotSpotUniqListResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetHotSpotUniqListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetHotSpotUniqListResponseBody setSuccess(String success) {
        this.success = success;
        return this;
    }
    public String getSuccess() {
        return this.success;
    }

    public static class GetHotSpotUniqListResponseBodyData extends TeaModel {
        /**
         * <p>The name of the queried pod.</p>
         * 
         * <strong>example:</strong>
         * <p>sm-20--ee233716-be50-4fe5-83fb-b75ab0476105</p>
         */
        @NameInMap("cgroup")
        public String cgroup;

        /**
         * <p>The list of data names.</p>
         */
        @NameInMap("columns")
        public java.util.List<String> columns;

        /**
         * <p>The scope of the queried pods.</p>
         * 
         * <strong>example:</strong>
         * <p>all</p>
         */
        @NameInMap("podScope")
        public String podScope;

        /**
         * <p>The name of the queried table.</p>
         * 
         * <strong>example:</strong>
         * <p>prof_atp_java</p>
         */
        @NameInMap("table")
        public String table;

        /**
         * <p>The list of data values.</p>
         */
        @NameInMap("values")
        public java.util.List<String> values;

        public static GetHotSpotUniqListResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetHotSpotUniqListResponseBodyData self = new GetHotSpotUniqListResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetHotSpotUniqListResponseBodyData setCgroup(String cgroup) {
            this.cgroup = cgroup;
            return this;
        }
        public String getCgroup() {
            return this.cgroup;
        }

        public GetHotSpotUniqListResponseBodyData setColumns(java.util.List<String> columns) {
            this.columns = columns;
            return this;
        }
        public java.util.List<String> getColumns() {
            return this.columns;
        }

        public GetHotSpotUniqListResponseBodyData setPodScope(String podScope) {
            this.podScope = podScope;
            return this;
        }
        public String getPodScope() {
            return this.podScope;
        }

        public GetHotSpotUniqListResponseBodyData setTable(String table) {
            this.table = table;
            return this;
        }
        public String getTable() {
            return this.table;
        }

        public GetHotSpotUniqListResponseBodyData setValues(java.util.List<String> values) {
            this.values = values;
            return this;
        }
        public java.util.List<String> getValues() {
            return this.values;
        }

    }

}
