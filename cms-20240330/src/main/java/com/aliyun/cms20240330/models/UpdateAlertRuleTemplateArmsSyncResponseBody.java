// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateAlertRuleTemplateArmsSyncResponseBody extends TeaModel {
    /**
     * <p>The synchronization statistics for ARMS alert rule templates.</p>
     */
    @NameInMap("data")
    public UpdateAlertRuleTemplateArmsSyncResponseBodyData data;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>d29a5326-8f4c-4b6c-9131-15c8f5a9bc50</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UpdateAlertRuleTemplateArmsSyncResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateAlertRuleTemplateArmsSyncResponseBody self = new UpdateAlertRuleTemplateArmsSyncResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateAlertRuleTemplateArmsSyncResponseBody setData(UpdateAlertRuleTemplateArmsSyncResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateAlertRuleTemplateArmsSyncResponseBodyData getData() {
        return this.data;
    }

    public UpdateAlertRuleTemplateArmsSyncResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class UpdateAlertRuleTemplateArmsSyncResponseBodyData extends TeaModel {
        /**
         * <p>The number of ARMS alert rule templates that failed to be converted to CloudMonitor 2.0 templates.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("convertFailed")
        public Integer convertFailed;

        /**
         * <p>The number of ARMS alert rule templates for which exceptions occurred when querying, creating, or updating CloudMonitor 2.0 templates.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("failed")
        public Integer failed;

        /**
         * <p>The number of ARMS alert rule templates skipped during the synchronization.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("skipped")
        public Integer skipped;

        /**
         * <p>The number of CloudMonitor 2.0 alert rule templates created during the synchronization.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        @NameInMap("success")
        public Integer success;

        /**
         * <p>The total number of ARMS alert rule templates under the current user queried at the beginning of the synchronization.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("total")
        public Integer total;

        /**
         * <p>The number of existing CloudMonitor 2.0 alert rule templates updated during the synchronization.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("updated")
        public Integer updated;

        public static UpdateAlertRuleTemplateArmsSyncResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateAlertRuleTemplateArmsSyncResponseBodyData self = new UpdateAlertRuleTemplateArmsSyncResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateAlertRuleTemplateArmsSyncResponseBodyData setConvertFailed(Integer convertFailed) {
            this.convertFailed = convertFailed;
            return this;
        }
        public Integer getConvertFailed() {
            return this.convertFailed;
        }

        public UpdateAlertRuleTemplateArmsSyncResponseBodyData setFailed(Integer failed) {
            this.failed = failed;
            return this;
        }
        public Integer getFailed() {
            return this.failed;
        }

        public UpdateAlertRuleTemplateArmsSyncResponseBodyData setSkipped(Integer skipped) {
            this.skipped = skipped;
            return this;
        }
        public Integer getSkipped() {
            return this.skipped;
        }

        public UpdateAlertRuleTemplateArmsSyncResponseBodyData setSuccess(Integer success) {
            this.success = success;
            return this;
        }
        public Integer getSuccess() {
            return this.success;
        }

        public UpdateAlertRuleTemplateArmsSyncResponseBodyData setTotal(Integer total) {
            this.total = total;
            return this;
        }
        public Integer getTotal() {
            return this.total;
        }

        public UpdateAlertRuleTemplateArmsSyncResponseBodyData setUpdated(Integer updated) {
            this.updated = updated;
            return this;
        }
        public Integer getUpdated() {
            return this.updated;
        }

    }

}
