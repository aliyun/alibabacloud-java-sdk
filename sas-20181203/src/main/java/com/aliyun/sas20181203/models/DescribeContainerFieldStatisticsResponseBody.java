// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeContainerFieldStatisticsResponseBody extends TeaModel {
    /**
     * <p>The container statistics information.</p>
     */
    @NameInMap("ContainerGroupedFields")
    public DescribeContainerFieldStatisticsResponseBodyContainerGroupedFields containerGroupedFields;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>F8B6F758-BCD4-597A-8A2C-DA5A552C****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeContainerFieldStatisticsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeContainerFieldStatisticsResponseBody self = new DescribeContainerFieldStatisticsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeContainerFieldStatisticsResponseBody setContainerGroupedFields(DescribeContainerFieldStatisticsResponseBodyContainerGroupedFields containerGroupedFields) {
        this.containerGroupedFields = containerGroupedFields;
        return this;
    }
    public DescribeContainerFieldStatisticsResponseBodyContainerGroupedFields getContainerGroupedFields() {
        return this.containerGroupedFields;
    }

    public DescribeContainerFieldStatisticsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeContainerFieldStatisticsResponseBodyContainerGroupedFieldsVendorSummaries extends TeaModel {
        /**
         * <p>The total number of eligible clusters.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("ClusterCount")
        public Integer clusterCount;

        /**
         * <p>The number of clusters where no client is explicitly detected. Clusters with unknown status are not included.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PendingInstallCount")
        public Integer pendingInstallCount;

        /**
         * <p>The cloud vendor ID.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        @NameInMap("Vendor")
        public Integer vendor;

        public static DescribeContainerFieldStatisticsResponseBodyContainerGroupedFieldsVendorSummaries build(java.util.Map<String, ?> map) throws Exception {
            DescribeContainerFieldStatisticsResponseBodyContainerGroupedFieldsVendorSummaries self = new DescribeContainerFieldStatisticsResponseBodyContainerGroupedFieldsVendorSummaries();
            return TeaModel.build(map, self);
        }

        public DescribeContainerFieldStatisticsResponseBodyContainerGroupedFieldsVendorSummaries setClusterCount(Integer clusterCount) {
            this.clusterCount = clusterCount;
            return this;
        }
        public Integer getClusterCount() {
            return this.clusterCount;
        }

        public DescribeContainerFieldStatisticsResponseBodyContainerGroupedFieldsVendorSummaries setPendingInstallCount(Integer pendingInstallCount) {
            this.pendingInstallCount = pendingInstallCount;
            return this;
        }
        public Integer getPendingInstallCount() {
            return this.pendingInstallCount;
        }

        public DescribeContainerFieldStatisticsResponseBodyContainerGroupedFieldsVendorSummaries setVendor(Integer vendor) {
            this.vendor = vendor;
            return this;
        }
        public Integer getVendor() {
            return this.vendor;
        }

    }

    public static class DescribeContainerFieldStatisticsResponseBodyContainerGroupedFields extends TeaModel {
        /**
         * <p>The number of applications.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("AppCount")
        public Integer appCount;

        /**
         * <p>The number of clusters.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ClusterCount")
        public Integer clusterCount;

        /**
         * <p>The number of containers.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ContainerCount")
        public Integer containerCount;

        /**
         * <p>The number of images.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("ImageCount")
        public Integer imageCount;

        /**
         * <p>The new installation policy version allowed by the server.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud-k8s-install-v2</p>
         */
        @NameInMap("InstallPolicyVersion")
        public String installPolicyVersion;

        /**
         * <p>The number of instances.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("InstanceCount")
        public Integer instanceCount;

        /**
         * <p>The number of namespaces.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("NamespaceCount")
        public Integer namespaceCount;

        /**
         * <p>The number of pods.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PodCount")
        public Integer podCount;

        /**
         * <p>The number of at-risk applications.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RiskAppCount")
        public Integer riskAppCount;

        /**
         * <p>The number of at-risk clusters calculated based on the existing statistical criteria. Only clusters with a riskLevel of 0 are excluded, and clusters with an empty riskLevel are included. This count does not indicate that clusters with unknown risks have completed risk assessment.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RiskClusterCount")
        public Integer riskClusterCount;

        /**
         * <p>The number of at-risk containers.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RiskContainerCount")
        public Integer riskContainerCount;

        /**
         * <p>The number of at-risk images.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RiskImageCount")
        public Integer riskImageCount;

        /**
         * <p>The number of at-risk instances.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("RiskInstanceCount")
        public Integer riskInstanceCount;

        /**
         * <p>The number of at-risk pods.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("RiskPodCount")
        public Integer riskPodCount;

        /**
         * <p>Specifies whether the backend structure and unified directory capabilities are ready. If the value is false, the frontend uses the original entry point.</p>
         */
        @NameInMap("UnifiedListSupported")
        public Boolean unifiedListSupported;

        /**
         * <p>The vendor cluster statistics aggregated by the same filter domain, which are not extrapolated from the current page.</p>
         */
        @NameInMap("VendorSummaries")
        public java.util.List<DescribeContainerFieldStatisticsResponseBodyContainerGroupedFieldsVendorSummaries> vendorSummaries;

        public static DescribeContainerFieldStatisticsResponseBodyContainerGroupedFields build(java.util.Map<String, ?> map) throws Exception {
            DescribeContainerFieldStatisticsResponseBodyContainerGroupedFields self = new DescribeContainerFieldStatisticsResponseBodyContainerGroupedFields();
            return TeaModel.build(map, self);
        }

        public DescribeContainerFieldStatisticsResponseBodyContainerGroupedFields setAppCount(Integer appCount) {
            this.appCount = appCount;
            return this;
        }
        public Integer getAppCount() {
            return this.appCount;
        }

        public DescribeContainerFieldStatisticsResponseBodyContainerGroupedFields setClusterCount(Integer clusterCount) {
            this.clusterCount = clusterCount;
            return this;
        }
        public Integer getClusterCount() {
            return this.clusterCount;
        }

        public DescribeContainerFieldStatisticsResponseBodyContainerGroupedFields setContainerCount(Integer containerCount) {
            this.containerCount = containerCount;
            return this;
        }
        public Integer getContainerCount() {
            return this.containerCount;
        }

        public DescribeContainerFieldStatisticsResponseBodyContainerGroupedFields setImageCount(Integer imageCount) {
            this.imageCount = imageCount;
            return this;
        }
        public Integer getImageCount() {
            return this.imageCount;
        }

        public DescribeContainerFieldStatisticsResponseBodyContainerGroupedFields setInstallPolicyVersion(String installPolicyVersion) {
            this.installPolicyVersion = installPolicyVersion;
            return this;
        }
        public String getInstallPolicyVersion() {
            return this.installPolicyVersion;
        }

        public DescribeContainerFieldStatisticsResponseBodyContainerGroupedFields setInstanceCount(Integer instanceCount) {
            this.instanceCount = instanceCount;
            return this;
        }
        public Integer getInstanceCount() {
            return this.instanceCount;
        }

        public DescribeContainerFieldStatisticsResponseBodyContainerGroupedFields setNamespaceCount(Integer namespaceCount) {
            this.namespaceCount = namespaceCount;
            return this;
        }
        public Integer getNamespaceCount() {
            return this.namespaceCount;
        }

        public DescribeContainerFieldStatisticsResponseBodyContainerGroupedFields setPodCount(Integer podCount) {
            this.podCount = podCount;
            return this;
        }
        public Integer getPodCount() {
            return this.podCount;
        }

        public DescribeContainerFieldStatisticsResponseBodyContainerGroupedFields setRiskAppCount(Integer riskAppCount) {
            this.riskAppCount = riskAppCount;
            return this;
        }
        public Integer getRiskAppCount() {
            return this.riskAppCount;
        }

        public DescribeContainerFieldStatisticsResponseBodyContainerGroupedFields setRiskClusterCount(Integer riskClusterCount) {
            this.riskClusterCount = riskClusterCount;
            return this;
        }
        public Integer getRiskClusterCount() {
            return this.riskClusterCount;
        }

        public DescribeContainerFieldStatisticsResponseBodyContainerGroupedFields setRiskContainerCount(Integer riskContainerCount) {
            this.riskContainerCount = riskContainerCount;
            return this;
        }
        public Integer getRiskContainerCount() {
            return this.riskContainerCount;
        }

        public DescribeContainerFieldStatisticsResponseBodyContainerGroupedFields setRiskImageCount(Integer riskImageCount) {
            this.riskImageCount = riskImageCount;
            return this;
        }
        public Integer getRiskImageCount() {
            return this.riskImageCount;
        }

        public DescribeContainerFieldStatisticsResponseBodyContainerGroupedFields setRiskInstanceCount(Integer riskInstanceCount) {
            this.riskInstanceCount = riskInstanceCount;
            return this;
        }
        public Integer getRiskInstanceCount() {
            return this.riskInstanceCount;
        }

        public DescribeContainerFieldStatisticsResponseBodyContainerGroupedFields setRiskPodCount(Integer riskPodCount) {
            this.riskPodCount = riskPodCount;
            return this;
        }
        public Integer getRiskPodCount() {
            return this.riskPodCount;
        }

        public DescribeContainerFieldStatisticsResponseBodyContainerGroupedFields setUnifiedListSupported(Boolean unifiedListSupported) {
            this.unifiedListSupported = unifiedListSupported;
            return this;
        }
        public Boolean getUnifiedListSupported() {
            return this.unifiedListSupported;
        }

        public DescribeContainerFieldStatisticsResponseBodyContainerGroupedFields setVendorSummaries(java.util.List<DescribeContainerFieldStatisticsResponseBodyContainerGroupedFieldsVendorSummaries> vendorSummaries) {
            this.vendorSummaries = vendorSummaries;
            return this;
        }
        public java.util.List<DescribeContainerFieldStatisticsResponseBodyContainerGroupedFieldsVendorSummaries> getVendorSummaries() {
            return this.vendorSummaries;
        }

    }

}
