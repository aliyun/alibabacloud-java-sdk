// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UnapplyAlertRuleTemplateResponseBody extends TeaModel {
    /**
     * <p>The processing result of the cancellation, including the alert rule count and processing details. Synchronous calls return the current processing result, while asynchronous calls return the initial result first.</p>
     */
    @NameInMap("data")
    public UnapplyAlertRuleTemplateResponseBodyData data;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>5d0e6598-1d1b-47b8-a701-e1d45c080101</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UnapplyAlertRuleTemplateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UnapplyAlertRuleTemplateResponseBody self = new UnapplyAlertRuleTemplateResponseBody();
        return TeaModel.build(map, self);
    }

    public UnapplyAlertRuleTemplateResponseBody setData(UnapplyAlertRuleTemplateResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UnapplyAlertRuleTemplateResponseBodyData getData() {
        return this.data;
    }

    public UnapplyAlertRuleTemplateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class UnapplyAlertRuleTemplateResponseBodyData extends TeaModel {
        /**
         * <p>The number of rules that failed to be converted. This field is 0 in the cancellation process.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("convertFailed")
        public String convertFailed;

        /**
         * <p>The list of alert rule templates in the result. An empty list is returned for the cancellation.</p>
         */
        @NameInMap("data")
        public java.util.List<AlertRuleTemplate> data;

        /**
         * <p>The failure count. If a deletion fails or an entire batch is rejected, the count is calculated based on the number of involved rules. If an exception is thrown when querying the rules to be deleted, the count is 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("failed")
        public String failed;

        /**
         * <p>The list of processing details for the cancellation, which records information such as query exceptions, entire batch rejections, or deletion failures.</p>
         */
        @NameInMap("messages")
        public java.util.List<String> messages;

        /**
         * <p>The number of skipped rules counted in the result. This field is 0 in the cancellation process.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("skipped")
        public String skipped;

        /**
         * <p>The number of submitted alert rules in the batches that are successfully returned by the downstream batch deletion.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("success")
        public String success;

        /**
         * <p>The number of alert rules included in the current cancellation after querying and filtering.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("total")
        public String total;

        /**
         * <p>The number of updated rules. This field is 0 in the cancellation process.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("updated")
        public String updated;

        public static UnapplyAlertRuleTemplateResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UnapplyAlertRuleTemplateResponseBodyData self = new UnapplyAlertRuleTemplateResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UnapplyAlertRuleTemplateResponseBodyData setConvertFailed(String convertFailed) {
            this.convertFailed = convertFailed;
            return this;
        }
        public String getConvertFailed() {
            return this.convertFailed;
        }

        public UnapplyAlertRuleTemplateResponseBodyData setData(java.util.List<AlertRuleTemplate> data) {
            this.data = data;
            return this;
        }
        public java.util.List<AlertRuleTemplate> getData() {
            return this.data;
        }

        public UnapplyAlertRuleTemplateResponseBodyData setFailed(String failed) {
            this.failed = failed;
            return this;
        }
        public String getFailed() {
            return this.failed;
        }

        public UnapplyAlertRuleTemplateResponseBodyData setMessages(java.util.List<String> messages) {
            this.messages = messages;
            return this;
        }
        public java.util.List<String> getMessages() {
            return this.messages;
        }

        public UnapplyAlertRuleTemplateResponseBodyData setSkipped(String skipped) {
            this.skipped = skipped;
            return this;
        }
        public String getSkipped() {
            return this.skipped;
        }

        public UnapplyAlertRuleTemplateResponseBodyData setSuccess(String success) {
            this.success = success;
            return this;
        }
        public String getSuccess() {
            return this.success;
        }

        public UnapplyAlertRuleTemplateResponseBodyData setTotal(String total) {
            this.total = total;
            return this;
        }
        public String getTotal() {
            return this.total;
        }

        public UnapplyAlertRuleTemplateResponseBodyData setUpdated(String updated) {
            this.updated = updated;
            return this;
        }
        public String getUpdated() {
            return this.updated;
        }

    }

}
