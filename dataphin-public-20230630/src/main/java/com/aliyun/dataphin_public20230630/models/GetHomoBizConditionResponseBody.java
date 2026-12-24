// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetHomoBizConditionResponseBody extends TeaModel {
    /**
     * <p>The error code. A value of OK indicates that the request is normal.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The query result of homogenous business conditions, which includes business condition groups divided by source logical table.</p>
     */
    @NameInMap("Data")
    public GetHomoBizConditionResponseBodyData data;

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

    public static GetHomoBizConditionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetHomoBizConditionResponseBody self = new GetHomoBizConditionResponseBody();
        return TeaModel.build(map, self);
    }

    public GetHomoBizConditionResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetHomoBizConditionResponseBody setData(GetHomoBizConditionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetHomoBizConditionResponseBodyData getData() {
        return this.data;
    }

    public GetHomoBizConditionResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetHomoBizConditionResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetHomoBizConditionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetHomoBizConditionResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetHomoBizConditionResponseBodyDataDerivedBizConditionGroups extends TeaModel {
        /**
         * <p>The name of the source table.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af</p>
         */
        @NameInMap("GroupKey")
        public String groupKey;

        /**
         * <p>The list of homogenous business condition IDs corresponding to the current source logical table.</p>
         */
        @NameInMap("Ids")
        public java.util.List<Long> ids;

        public static GetHomoBizConditionResponseBodyDataDerivedBizConditionGroups build(java.util.Map<String, ?> map) throws Exception {
            GetHomoBizConditionResponseBodyDataDerivedBizConditionGroups self = new GetHomoBizConditionResponseBodyDataDerivedBizConditionGroups();
            return TeaModel.build(map, self);
        }

        public GetHomoBizConditionResponseBodyDataDerivedBizConditionGroups setGroupKey(String groupKey) {
            this.groupKey = groupKey;
            return this;
        }
        public String getGroupKey() {
            return this.groupKey;
        }

        public GetHomoBizConditionResponseBodyDataDerivedBizConditionGroups setIds(java.util.List<Long> ids) {
            this.ids = ids;
            return this;
        }
        public java.util.List<Long> getIds() {
            return this.ids;
        }

    }

    public static class GetHomoBizConditionResponseBodyData extends TeaModel {
        /**
         * <p>The homogenous business condition groups divided by source logical table.</p>
         */
        @NameInMap("DerivedBizConditionGroups")
        public java.util.List<GetHomoBizConditionResponseBodyDataDerivedBizConditionGroups> derivedBizConditionGroups;

        public static GetHomoBizConditionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetHomoBizConditionResponseBodyData self = new GetHomoBizConditionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetHomoBizConditionResponseBodyData setDerivedBizConditionGroups(java.util.List<GetHomoBizConditionResponseBodyDataDerivedBizConditionGroups> derivedBizConditionGroups) {
            this.derivedBizConditionGroups = derivedBizConditionGroups;
            return this;
        }
        public java.util.List<GetHomoBizConditionResponseBodyDataDerivedBizConditionGroups> getDerivedBizConditionGroups() {
            return this.derivedBizConditionGroups;
        }

    }

}
