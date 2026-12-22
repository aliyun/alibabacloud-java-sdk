// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribePdnsAppKeysResponseBody extends TeaModel {
    /**
     * <p>The list of Public DNS AppKeys.</p>
     */
    @NameInMap("AppKeys")
    public java.util.List<DescribePdnsAppKeysResponseBodyAppKeys> appKeys;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>536E9CAD-DB30-4647-AC87-AA5CC38C5382</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribePdnsAppKeysResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribePdnsAppKeysResponseBody self = new DescribePdnsAppKeysResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribePdnsAppKeysResponseBody setAppKeys(java.util.List<DescribePdnsAppKeysResponseBodyAppKeys> appKeys) {
        this.appKeys = appKeys;
        return this;
    }
    public java.util.List<DescribePdnsAppKeysResponseBodyAppKeys> getAppKeys() {
        return this.appKeys;
    }

    public DescribePdnsAppKeysResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribePdnsAppKeysResponseBodyAppKeysBindEdgeDnsClusters extends TeaModel {
        /**
         * <p>The ID of the edge DNS cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>cluster1</p>
         */
        @NameInMap("ClusterId")
        public String clusterId;

        /**
         * <p>The name of the edge DNS cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>dns-cluster-example</p>
         */
        @NameInMap("ClusterName")
        public String clusterName;

        /**
         * <p>The ID of the user to which the edge DNS cluster belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ClusterUserId")
        public String clusterUserId;

        public static DescribePdnsAppKeysResponseBodyAppKeysBindEdgeDnsClusters build(java.util.Map<String, ?> map) throws Exception {
            DescribePdnsAppKeysResponseBodyAppKeysBindEdgeDnsClusters self = new DescribePdnsAppKeysResponseBodyAppKeysBindEdgeDnsClusters();
            return TeaModel.build(map, self);
        }

        public DescribePdnsAppKeysResponseBodyAppKeysBindEdgeDnsClusters setClusterId(String clusterId) {
            this.clusterId = clusterId;
            return this;
        }
        public String getClusterId() {
            return this.clusterId;
        }

        public DescribePdnsAppKeysResponseBodyAppKeysBindEdgeDnsClusters setClusterName(String clusterName) {
            this.clusterName = clusterName;
            return this;
        }
        public String getClusterName() {
            return this.clusterName;
        }

        public DescribePdnsAppKeysResponseBodyAppKeysBindEdgeDnsClusters setClusterUserId(String clusterUserId) {
            this.clusterUserId = clusterUserId;
            return this;
        }
        public String getClusterUserId() {
            return this.clusterUserId;
        }

    }

    public static class DescribePdnsAppKeysResponseBodyAppKeys extends TeaModel {
        /**
         * <p>The ID of the Public DNS AppKey.</p>
         * 
         * <strong>example:</strong>
         * <p>123456_789012</p>
         */
        @NameInMap("AppKeyId")
        public String appKeyId;

        /**
         * <p>The list of edge DNS clusters bound to the AppKey.</p>
         */
        @NameInMap("BindEdgeDnsClusters")
        public java.util.List<DescribePdnsAppKeysResponseBodyAppKeysBindEdgeDnsClusters> bindEdgeDnsClusters;

        /**
         * <p>The time when the AppKey was created. The time is displayed in UTC+8 in the yyyy-MM-dd HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-06-14 08:00:00</p>
         */
        @NameInMap("CreateDate")
        public String createDate;

        /**
         * <p>The time when the AppKey was created, represented as a timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1527690629357</p>
         */
        @NameInMap("CreateTimestamp")
        public Long createTimestamp;

        /**
         * <p>The remark entered when the AppKey was created or modified.</p>
         * 
         * <strong>example:</strong>
         * <p>Test remark</p>
         */
        @NameInMap("Remark")
        public String remark;

        /**
         * <p>The status of the AppKey. Valid values: OPENED: enabled. CLOSED: disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>OPENED</p>
         */
        @NameInMap("State")
        public String state;

        public static DescribePdnsAppKeysResponseBodyAppKeys build(java.util.Map<String, ?> map) throws Exception {
            DescribePdnsAppKeysResponseBodyAppKeys self = new DescribePdnsAppKeysResponseBodyAppKeys();
            return TeaModel.build(map, self);
        }

        public DescribePdnsAppKeysResponseBodyAppKeys setAppKeyId(String appKeyId) {
            this.appKeyId = appKeyId;
            return this;
        }
        public String getAppKeyId() {
            return this.appKeyId;
        }

        public DescribePdnsAppKeysResponseBodyAppKeys setBindEdgeDnsClusters(java.util.List<DescribePdnsAppKeysResponseBodyAppKeysBindEdgeDnsClusters> bindEdgeDnsClusters) {
            this.bindEdgeDnsClusters = bindEdgeDnsClusters;
            return this;
        }
        public java.util.List<DescribePdnsAppKeysResponseBodyAppKeysBindEdgeDnsClusters> getBindEdgeDnsClusters() {
            return this.bindEdgeDnsClusters;
        }

        public DescribePdnsAppKeysResponseBodyAppKeys setCreateDate(String createDate) {
            this.createDate = createDate;
            return this;
        }
        public String getCreateDate() {
            return this.createDate;
        }

        public DescribePdnsAppKeysResponseBodyAppKeys setCreateTimestamp(Long createTimestamp) {
            this.createTimestamp = createTimestamp;
            return this;
        }
        public Long getCreateTimestamp() {
            return this.createTimestamp;
        }

        public DescribePdnsAppKeysResponseBodyAppKeys setRemark(String remark) {
            this.remark = remark;
            return this;
        }
        public String getRemark() {
            return this.remark;
        }

        public DescribePdnsAppKeysResponseBodyAppKeys setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

    }

}
