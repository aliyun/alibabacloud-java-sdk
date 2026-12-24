// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetHomoAtomicIndexResponseBody extends TeaModel {
    /**
     * <p>The error code. A value of OK indicates that the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The query result of homologous atomic metrics.</p>
     */
    @NameInMap("Data")
    public GetHomoAtomicIndexResponseBodyData data;

    /**
     * <p>The HTTP status code returned by the backend.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetHomoAtomicIndexResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetHomoAtomicIndexResponseBody self = new GetHomoAtomicIndexResponseBody();
        return TeaModel.build(map, self);
    }

    public GetHomoAtomicIndexResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetHomoAtomicIndexResponseBody setData(GetHomoAtomicIndexResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetHomoAtomicIndexResponseBodyData getData() {
        return this.data;
    }

    public GetHomoAtomicIndexResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetHomoAtomicIndexResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetHomoAtomicIndexResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetHomoAtomicIndexResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetHomoAtomicIndexResponseBodyDataDerivedAtomicIndexGroups extends TeaModel {
        /**
         * <p>The name of the source table.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af</p>
         */
        @NameInMap("GroupKey")
        public String groupKey;

        /**
         * <p>The list of atomic metric IDs in the current source table group. Call GetAtomicIndex for each ID to query details.</p>
         */
        @NameInMap("Ids")
        public java.util.List<Long> ids;

        public static GetHomoAtomicIndexResponseBodyDataDerivedAtomicIndexGroups build(java.util.Map<String, ?> map) throws Exception {
            GetHomoAtomicIndexResponseBodyDataDerivedAtomicIndexGroups self = new GetHomoAtomicIndexResponseBodyDataDerivedAtomicIndexGroups();
            return TeaModel.build(map, self);
        }

        public GetHomoAtomicIndexResponseBodyDataDerivedAtomicIndexGroups setGroupKey(String groupKey) {
            this.groupKey = groupKey;
            return this;
        }
        public String getGroupKey() {
            return this.groupKey;
        }

        public GetHomoAtomicIndexResponseBodyDataDerivedAtomicIndexGroups setIds(java.util.List<Long> ids) {
            this.ids = ids;
            return this;
        }
        public java.util.List<Long> getIds() {
            return this.ids;
        }

    }

    public static class GetHomoAtomicIndexResponseBodyData extends TeaModel {
        /**
         * <p>The groups of homologous atomic metrics divided by source logical tables.</p>
         */
        @NameInMap("DerivedAtomicIndexGroups")
        public java.util.List<GetHomoAtomicIndexResponseBodyDataDerivedAtomicIndexGroups> derivedAtomicIndexGroups;

        public static GetHomoAtomicIndexResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetHomoAtomicIndexResponseBodyData self = new GetHomoAtomicIndexResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetHomoAtomicIndexResponseBodyData setDerivedAtomicIndexGroups(java.util.List<GetHomoAtomicIndexResponseBodyDataDerivedAtomicIndexGroups> derivedAtomicIndexGroups) {
            this.derivedAtomicIndexGroups = derivedAtomicIndexGroups;
            return this;
        }
        public java.util.List<GetHomoAtomicIndexResponseBodyDataDerivedAtomicIndexGroups> getDerivedAtomicIndexGroups() {
            return this.derivedAtomicIndexGroups;
        }

    }

}
