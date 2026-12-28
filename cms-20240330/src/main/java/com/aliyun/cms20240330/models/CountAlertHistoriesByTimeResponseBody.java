// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CountAlertHistoriesByTimeResponseBody extends TeaModel {
    /**
     * <p>The list of time series statistical data. Each element represents the data at a specific point in time.</p>
     */
    @NameInMap("data")
    public java.util.List<CountAlertHistoriesByTimeResponseBodyData> data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>8FDE2569-626B-5176-9844-28877A*****</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static CountAlertHistoriesByTimeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CountAlertHistoriesByTimeResponseBody self = new CountAlertHistoriesByTimeResponseBody();
        return TeaModel.build(map, self);
    }

    public CountAlertHistoriesByTimeResponseBody setData(java.util.List<CountAlertHistoriesByTimeResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<CountAlertHistoriesByTimeResponseBodyData> getData() {
        return this.data;
    }

    public CountAlertHistoriesByTimeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class CountAlertHistoriesByTimeResponseBodyData extends TeaModel {
        /**
         * <p>The value of the sub-grouping query field. If the value is null, it represents the total count at this point in time.</p>
         * 
         * <strong>example:</strong>
         * <p>CRITICAL</p>
         */
        @NameInMap("subGroupFieldValue")
        public String subGroupFieldValue;

        /**
         * <p>The timestamp corresponding to the statistical data point.</p>
         * 
         * <strong>example:</strong>
         * <p>1739866071668</p>
         */
        @NameInMap("ts")
        public Long ts;

        /**
         * <p>The number of alert history records.</p>
         * 
         * <strong>example:</strong>
         * <p>15</p>
         */
        @NameInMap("value")
        public Long value;

        public static CountAlertHistoriesByTimeResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CountAlertHistoriesByTimeResponseBodyData self = new CountAlertHistoriesByTimeResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CountAlertHistoriesByTimeResponseBodyData setSubGroupFieldValue(String subGroupFieldValue) {
            this.subGroupFieldValue = subGroupFieldValue;
            return this;
        }
        public String getSubGroupFieldValue() {
            return this.subGroupFieldValue;
        }

        public CountAlertHistoriesByTimeResponseBodyData setTs(Long ts) {
            this.ts = ts;
            return this;
        }
        public Long getTs() {
            return this.ts;
        }

        public CountAlertHistoriesByTimeResponseBodyData setValue(Long value) {
            this.value = value;
            return this;
        }
        public Long getValue() {
            return this.value;
        }

    }

}
