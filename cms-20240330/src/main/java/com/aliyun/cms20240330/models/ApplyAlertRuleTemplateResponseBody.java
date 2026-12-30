// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ApplyAlertRuleTemplateResponseBody extends TeaModel {
    /**
     * <p>The application result of the alert rule template. When executed synchronously, this includes the rule processing statistics, processing details, and information about the successfully applied templates.</p>
     */
    @NameInMap("data")
    public ApplyAlertRuleTemplateResponseBodyData data;

    /**
     * <p>The unique identifier of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>18A2B3C4-123A-4B56-8C90-00ABCDEF0123</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ApplyAlertRuleTemplateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ApplyAlertRuleTemplateResponseBody self = new ApplyAlertRuleTemplateResponseBody();
        return TeaModel.build(map, self);
    }

    public ApplyAlertRuleTemplateResponseBody setData(ApplyAlertRuleTemplateResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ApplyAlertRuleTemplateResponseBodyData getData() {
        return this.data;
    }

    public ApplyAlertRuleTemplateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ApplyAlertRuleTemplateResponseBodyData extends TeaModel {
        /**
         * <p>The number of failures recorded during the template conversion phase.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("convertFailed")
        public String convertFailed;

        /**
         * <p>The list of template information corresponding to the alert rules that are successfully created or updated. This list is empty when no rules are successfully created or updated.</p>
         */
        @NameInMap("data")
        public java.util.List<AlertRuleTemplate> data;

        /**
         * <p>The number of alert rules that fail to be applied.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("failed")
        public String failed;

        /**
         * <p>The list of processing details, such as the reasons for filter misses or alert rule delivery failures. This list is empty when there are no details.</p>
         */
        @NameInMap("messages")
        public java.util.List<String> messages;

        /**
         * <p>The number of alert rules that are skipped during the current processing.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("skipped")
        public String skipped;

        /**
         * <p>The number of alert rules that are successfully created.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("success")
        public String success;

        /**
         * <p>The total number of alert rules that enter the application process after conversion.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("total")
        public String total;

        /**
         * <p>The number of existing alert rules that are successfully updated.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("updated")
        public String updated;

        public static ApplyAlertRuleTemplateResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ApplyAlertRuleTemplateResponseBodyData self = new ApplyAlertRuleTemplateResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ApplyAlertRuleTemplateResponseBodyData setConvertFailed(String convertFailed) {
            this.convertFailed = convertFailed;
            return this;
        }
        public String getConvertFailed() {
            return this.convertFailed;
        }

        public ApplyAlertRuleTemplateResponseBodyData setData(java.util.List<AlertRuleTemplate> data) {
            this.data = data;
            return this;
        }
        public java.util.List<AlertRuleTemplate> getData() {
            return this.data;
        }

        public ApplyAlertRuleTemplateResponseBodyData setFailed(String failed) {
            this.failed = failed;
            return this;
        }
        public String getFailed() {
            return this.failed;
        }

        public ApplyAlertRuleTemplateResponseBodyData setMessages(java.util.List<String> messages) {
            this.messages = messages;
            return this;
        }
        public java.util.List<String> getMessages() {
            return this.messages;
        }

        public ApplyAlertRuleTemplateResponseBodyData setSkipped(String skipped) {
            this.skipped = skipped;
            return this;
        }
        public String getSkipped() {
            return this.skipped;
        }

        public ApplyAlertRuleTemplateResponseBodyData setSuccess(String success) {
            this.success = success;
            return this;
        }
        public String getSuccess() {
            return this.success;
        }

        public ApplyAlertRuleTemplateResponseBodyData setTotal(String total) {
            this.total = total;
            return this;
        }
        public String getTotal() {
            return this.total;
        }

        public ApplyAlertRuleTemplateResponseBodyData setUpdated(String updated) {
            this.updated = updated;
            return this;
        }
        public String getUpdated() {
            return this.updated;
        }

    }

}
