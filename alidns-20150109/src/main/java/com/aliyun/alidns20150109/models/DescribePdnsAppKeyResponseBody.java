// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribePdnsAppKeyResponseBody extends TeaModel {
    /**
     * <p>The details of the Public DNS AppKey.</p>
     */
    @NameInMap("AppKey")
    public DescribePdnsAppKeyResponseBodyAppKey appKey;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>536E9CAD-DB30-4647-AC87-AA5CC38C5382</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribePdnsAppKeyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribePdnsAppKeyResponseBody self = new DescribePdnsAppKeyResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribePdnsAppKeyResponseBody setAppKey(DescribePdnsAppKeyResponseBodyAppKey appKey) {
        this.appKey = appKey;
        return this;
    }
    public DescribePdnsAppKeyResponseBodyAppKey getAppKey() {
        return this.appKey;
    }

    public DescribePdnsAppKeyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribePdnsAppKeyResponseBodyAppKey extends TeaModel {
        /**
         * <p>The ID of the Public DNS AppKey.</p>
         * 
         * <strong>example:</strong>
         * <p>123456_789012</p>
         */
        @NameInMap("AppKeyId")
        public String appKeyId;

        /**
         * <p>The AppKey secret used to call Public DNS. Keep it secure.</p>
         * 
         * <strong>example:</strong>
         * <p>0123456789ab****0123456789abcdef</p>
         */
        @NameInMap("AppKeySecret")
        public String appKeySecret;

        /**
         * <p>The time when the AppKey was created. The time is in UTC+8 and formatted as yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-06-14 08:00:00</p>
         */
        @NameInMap("CreateDate")
        public String createDate;

        /**
         * <p>The timestamp of when the AppKey was created, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1527690629357</p>
         */
        @NameInMap("CreateTimestamp")
        public Long createTimestamp;

        /**
         * <p>The remark specified when the AppKey was created or modified.</p>
         * 
         * <strong>example:</strong>
         * <p>Test remark</p>
         */
        @NameInMap("Remark")
        public String remark;

        /**
         * <p>The status of the AppKey. Valid values: OPENED: Enabled. CLOSED: Disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>OPENED</p>
         */
        @NameInMap("State")
        public String state;

        public static DescribePdnsAppKeyResponseBodyAppKey build(java.util.Map<String, ?> map) throws Exception {
            DescribePdnsAppKeyResponseBodyAppKey self = new DescribePdnsAppKeyResponseBodyAppKey();
            return TeaModel.build(map, self);
        }

        public DescribePdnsAppKeyResponseBodyAppKey setAppKeyId(String appKeyId) {
            this.appKeyId = appKeyId;
            return this;
        }
        public String getAppKeyId() {
            return this.appKeyId;
        }

        public DescribePdnsAppKeyResponseBodyAppKey setAppKeySecret(String appKeySecret) {
            this.appKeySecret = appKeySecret;
            return this;
        }
        public String getAppKeySecret() {
            return this.appKeySecret;
        }

        public DescribePdnsAppKeyResponseBodyAppKey setCreateDate(String createDate) {
            this.createDate = createDate;
            return this;
        }
        public String getCreateDate() {
            return this.createDate;
        }

        public DescribePdnsAppKeyResponseBodyAppKey setCreateTimestamp(Long createTimestamp) {
            this.createTimestamp = createTimestamp;
            return this;
        }
        public Long getCreateTimestamp() {
            return this.createTimestamp;
        }

        public DescribePdnsAppKeyResponseBodyAppKey setRemark(String remark) {
            this.remark = remark;
            return this;
        }
        public String getRemark() {
            return this.remark;
        }

        public DescribePdnsAppKeyResponseBodyAppKey setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

    }

}
