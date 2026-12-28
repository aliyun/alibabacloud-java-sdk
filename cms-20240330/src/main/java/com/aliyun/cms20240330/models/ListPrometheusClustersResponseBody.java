// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListPrometheusClustersResponseBody extends TeaModel {
    /**
     * <p>The maximum number of records to return.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The token for the next query.</p>
     * 
     * <strong>example:</strong>
     * <p>00112233445566778899aabbccddeeff00112233445566778899aabbccddeeff00112233445566778899aabbccddeeff</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The list of Prometheus clusters.</p>
     */
    @NameInMap("prometheusClusters")
    public java.util.List<ListPrometheusClustersResponseBodyPrometheusClusters> prometheusClusters;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>123-0F43-23423-AC43-34234</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of instances.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("totalCount")
    public Integer totalCount;

    public static ListPrometheusClustersResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListPrometheusClustersResponseBody self = new ListPrometheusClustersResponseBody();
        return TeaModel.build(map, self);
    }

    public ListPrometheusClustersResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListPrometheusClustersResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListPrometheusClustersResponseBody setPrometheusClusters(java.util.List<ListPrometheusClustersResponseBodyPrometheusClusters> prometheusClusters) {
        this.prometheusClusters = prometheusClusters;
        return this;
    }
    public java.util.List<ListPrometheusClustersResponseBodyPrometheusClusters> getPrometheusClusters() {
        return this.prometheusClusters;
    }

    public ListPrometheusClustersResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListPrometheusClustersResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListPrometheusClustersResponseBodyPrometheusClusters extends TeaModel {
        /**
         * <p>The time when the instance was created. The time is in UTC+0 and formatted as yyyy-MM-ddTHH:mmZ.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-07-22T02:16:38Z</p>
         */
        @NameInMap("createTime")
        public String createTime;

        /**
         * <p>The ETL hash algorithm.</p>
         * 
         * <strong>example:</strong>
         * <p>base64</p>
         */
        @NameInMap("etlVersion")
        public String etlVersion;

        /**
         * <p>The billing method. Valid values:</p>
         * <ul>
         * <li>POSTPAY: Pay-as-you-go based on the number of metrics.</li>
         * <li>POSTPAY_GB: Pay-as-you-go based on the amount of written data.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>POSTPAY</p>
         */
        @NameInMap("paymentType")
        public String paymentType;

        /**
         * <p>The name of the Prometheus cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>name1</p>
         */
        @NameInMap("prometheusClusterName")
        public String prometheusClusterName;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shenzhen-finance-1</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The number of replicas.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("replicas")
        public Integer replicas;

        /**
         * <p>The user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123xxx</p>
         */
        @NameInMap("userId")
        public String userId;

        public static ListPrometheusClustersResponseBodyPrometheusClusters build(java.util.Map<String, ?> map) throws Exception {
            ListPrometheusClustersResponseBodyPrometheusClusters self = new ListPrometheusClustersResponseBodyPrometheusClusters();
            return TeaModel.build(map, self);
        }

        public ListPrometheusClustersResponseBodyPrometheusClusters setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListPrometheusClustersResponseBodyPrometheusClusters setEtlVersion(String etlVersion) {
            this.etlVersion = etlVersion;
            return this;
        }
        public String getEtlVersion() {
            return this.etlVersion;
        }

        public ListPrometheusClustersResponseBodyPrometheusClusters setPaymentType(String paymentType) {
            this.paymentType = paymentType;
            return this;
        }
        public String getPaymentType() {
            return this.paymentType;
        }

        public ListPrometheusClustersResponseBodyPrometheusClusters setPrometheusClusterName(String prometheusClusterName) {
            this.prometheusClusterName = prometheusClusterName;
            return this;
        }
        public String getPrometheusClusterName() {
            return this.prometheusClusterName;
        }

        public ListPrometheusClustersResponseBodyPrometheusClusters setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListPrometheusClustersResponseBodyPrometheusClusters setReplicas(Integer replicas) {
            this.replicas = replicas;
            return this;
        }
        public Integer getReplicas() {
            return this.replicas;
        }

        public ListPrometheusClustersResponseBodyPrometheusClusters setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

    }

}
