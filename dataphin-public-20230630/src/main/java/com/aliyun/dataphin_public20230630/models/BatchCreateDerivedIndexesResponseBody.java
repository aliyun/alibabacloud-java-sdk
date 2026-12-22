// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class BatchCreateDerivedIndexesResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. If the request fails, check Message to troubleshoot parameter, permission, or business validation errors.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The mapping between the created derived metrics and their corresponding aggregate tables.</p>
     */
    @NameInMap("Data")
    public BatchCreateDerivedIndexesResponseBodyData data;

    /**
     * <p>The HTTP status code of the request. The business success depends on Success and the specific operation result.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result message of the request. If the request fails, use Code and RequestId to locate the issue.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The trace ID of the request. Provide this value when troubleshooting API errors. It cannot be used as a model ID or an asynchronous query credential.</p>
     * 
     * <strong>example:</strong>
     * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. If the value is false, check Code and Message. If the value is true, read Data.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static BatchCreateDerivedIndexesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        BatchCreateDerivedIndexesResponseBody self = new BatchCreateDerivedIndexesResponseBody();
        return TeaModel.build(map, self);
    }

    public BatchCreateDerivedIndexesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public BatchCreateDerivedIndexesResponseBody setData(BatchCreateDerivedIndexesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public BatchCreateDerivedIndexesResponseBodyData getData() {
        return this.data;
    }

    public BatchCreateDerivedIndexesResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public BatchCreateDerivedIndexesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public BatchCreateDerivedIndexesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public BatchCreateDerivedIndexesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class BatchCreateDerivedIndexesResponseBodyDataItems extends TeaModel {
        /**
         * <p>The ID of the newly created derived metric for this item. It can be used individually for UpdateDerivedIndex, or aggregated into DerivedIndexIdList to call SubmitDerivedIndex.</p>
         * 
         * <strong>example:</strong>
         * <p>223556</p>
         */
        @NameInMap("DerivedIndexId")
        public Long derivedIndexId;

        /**
         * <p>The ID of the aggregate table to which this item belongs. Multiple items may share the same aggregate table. Pass this value to the ModelId parameter of GetSummaryTable. Do not put it into DerivedIndexIdList.</p>
         * 
         * <strong>example:</strong>
         * <p>223553</p>
         */
        @NameInMap("DomainSummaryId")
        public Long domainSummaryId;

        public static BatchCreateDerivedIndexesResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            BatchCreateDerivedIndexesResponseBodyDataItems self = new BatchCreateDerivedIndexesResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public BatchCreateDerivedIndexesResponseBodyDataItems setDerivedIndexId(Long derivedIndexId) {
            this.derivedIndexId = derivedIndexId;
            return this;
        }
        public Long getDerivedIndexId() {
            return this.derivedIndexId;
        }

        public BatchCreateDerivedIndexesResponseBodyDataItems setDomainSummaryId(Long domainSummaryId) {
            this.domainSummaryId = domainSummaryId;
            return this;
        }
        public Long getDomainSummaryId() {
            return this.domainSummaryId;
        }

    }

    public static class BatchCreateDerivedIndexesResponseBodyData extends TeaModel {
        /**
         * <p>The items. The order corresponds one-to-one with Command.Items, matching by the same index starting from the first element.</p>
         */
        @NameInMap("Items")
        public java.util.List<BatchCreateDerivedIndexesResponseBodyDataItems> items;

        public static BatchCreateDerivedIndexesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            BatchCreateDerivedIndexesResponseBodyData self = new BatchCreateDerivedIndexesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public BatchCreateDerivedIndexesResponseBodyData setItems(java.util.List<BatchCreateDerivedIndexesResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<BatchCreateDerivedIndexesResponseBodyDataItems> getItems() {
            return this.items;
        }

    }

}
