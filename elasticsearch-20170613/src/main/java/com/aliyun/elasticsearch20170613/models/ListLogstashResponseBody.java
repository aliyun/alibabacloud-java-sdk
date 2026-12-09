// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.elasticsearch20170613.models;

import com.aliyun.tea.*;

public class ListLogstashResponseBody extends TeaModel {
    /**
     * <p>The request headers.</p>
     */
    @NameInMap("Headers")
    public ListLogstashResponseBodyHeaders headers;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>AC442F2F-5068-4434-AA21-E78947A9****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The list of instances returned by the current request.</p>
     */
    @NameInMap("Result")
    public java.util.List<ListLogstashResponseBodyResult> result;

    public static ListLogstashResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListLogstashResponseBody self = new ListLogstashResponseBody();
        return TeaModel.build(map, self);
    }

    public ListLogstashResponseBody setHeaders(ListLogstashResponseBodyHeaders headers) {
        this.headers = headers;
        return this;
    }
    public ListLogstashResponseBodyHeaders getHeaders() {
        return this.headers;
    }

    public ListLogstashResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListLogstashResponseBody setResult(java.util.List<ListLogstashResponseBodyResult> result) {
        this.result = result;
        return this;
    }
    public java.util.List<ListLogstashResponseBodyResult> getResult() {
        return this.result;
    }

    public static class ListLogstashResponseBodyHeaders extends TeaModel {
        /**
         * <p>The total number of instances.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("X-Total-Count")
        public Integer xTotalCount;

        public static ListLogstashResponseBodyHeaders build(java.util.Map<String, ?> map) throws Exception {
            ListLogstashResponseBodyHeaders self = new ListLogstashResponseBodyHeaders();
            return TeaModel.build(map, self);
        }

        public ListLogstashResponseBodyHeaders setXTotalCount(Integer xTotalCount) {
            this.xTotalCount = xTotalCount;
            return this;
        }
        public Integer getXTotalCount() {
            return this.xTotalCount;
        }

    }

    public static class ListLogstashResponseBodyResultTags extends TeaModel {
        /**
         * <p>The tag key.</p>
         * 
         * <strong>example:</strong>
         * <p>env</p>
         */
        @NameInMap("TagKey")
        public String tagKey;

        /**
         * <p>The tag value.</p>
         * 
         * <strong>example:</strong>
         * <p>dev</p>
         */
        @NameInMap("TagValue")
        public String tagValue;

        public static ListLogstashResponseBodyResultTags build(java.util.Map<String, ?> map) throws Exception {
            ListLogstashResponseBodyResultTags self = new ListLogstashResponseBodyResultTags();
            return TeaModel.build(map, self);
        }

        public ListLogstashResponseBodyResultTags setTagKey(String tagKey) {
            this.tagKey = tagKey;
            return this;
        }
        public String getTagKey() {
            return this.tagKey;
        }

        public ListLogstashResponseBodyResultTags setTagValue(String tagValue) {
            this.tagValue = tagValue;
            return this;
        }
        public String getTagValue() {
            return this.tagValue;
        }

    }

    public static class ListLogstashResponseBodyResultNetworkConfig extends TeaModel {
        /**
         * <p>The network type. Only VPC is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The ID of the virtual private cloud (VPC).</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-abc</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        /**
         * <p>The zone where the instance is deployed.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-*</p>
         */
        @NameInMap("vsArea")
        public String vsArea;

        /**
         * <p>The ID of the vSwitch.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-def</p>
         */
        @NameInMap("vswitchId")
        public String vswitchId;

        public static ListLogstashResponseBodyResultNetworkConfig build(java.util.Map<String, ?> map) throws Exception {
            ListLogstashResponseBodyResultNetworkConfig self = new ListLogstashResponseBodyResultNetworkConfig();
            return TeaModel.build(map, self);
        }

        public ListLogstashResponseBodyResultNetworkConfig setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public ListLogstashResponseBodyResultNetworkConfig setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

        public ListLogstashResponseBodyResultNetworkConfig setVsArea(String vsArea) {
            this.vsArea = vsArea;
            return this;
        }
        public String getVsArea() {
            return this.vsArea;
        }

        public ListLogstashResponseBodyResultNetworkConfig setVswitchId(String vswitchId) {
            this.vswitchId = vswitchId;
            return this;
        }
        public String getVswitchId() {
            return this.vswitchId;
        }

    }

    public static class ListLogstashResponseBodyResultNodeSpec extends TeaModel {
        /**
         * <p>The disk size of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("disk")
        public Integer disk;

        /**
         * <p>Specifies whether disk encryption is enabled. Valid values:</p>
         * <ul>
         * <li>true: enabled.</li>
         * <li>false: disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("diskEncryption")
        public Boolean diskEncryption;

        /**
         * <p>The disk type.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud_ssd</p>
         */
        @NameInMap("diskType")
        public String diskType;

        /**
         * <p>The node specifications.</p>
         * 
         * <strong>example:</strong>
         * <p>logstash.n4.small</p>
         */
        @NameInMap("spec")
        public String spec;

        public static ListLogstashResponseBodyResultNodeSpec build(java.util.Map<String, ?> map) throws Exception {
            ListLogstashResponseBodyResultNodeSpec self = new ListLogstashResponseBodyResultNodeSpec();
            return TeaModel.build(map, self);
        }

        public ListLogstashResponseBodyResultNodeSpec setDisk(Integer disk) {
            this.disk = disk;
            return this;
        }
        public Integer getDisk() {
            return this.disk;
        }

        public ListLogstashResponseBodyResultNodeSpec setDiskEncryption(Boolean diskEncryption) {
            this.diskEncryption = diskEncryption;
            return this;
        }
        public Boolean getDiskEncryption() {
            return this.diskEncryption;
        }

        public ListLogstashResponseBodyResultNodeSpec setDiskType(String diskType) {
            this.diskType = diskType;
            return this;
        }
        public String getDiskType() {
            return this.diskType;
        }

        public ListLogstashResponseBodyResultNodeSpec setSpec(String spec) {
            this.spec = spec;
            return this;
        }
        public String getSpec() {
            return this.spec;
        }

    }

    public static class ListLogstashResponseBodyResult extends TeaModel {
        /**
         * <p>The instance tags.</p>
         */
        @NameInMap("Tags")
        public java.util.List<ListLogstashResponseBodyResultTags> tags;

        /**
         * <p>The time when the instance was created.</p>
         * 
         * <strong>example:</strong>
         * <p>2018-07-13T03:58:07.253Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The name of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>ls-cn-abc</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The expiration time of the subscription instance.</p>
         * 
         * <strong>example:</strong>
         * <p>4928745600000</p>
         */
        @NameInMap("endTime")
        public Long endTime;

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ls-cn-n6w1o5jq****</p>
         */
        @NameInMap("instanceId")
        public String instanceId;

        /**
         * <p>The network configurations.</p>
         */
        @NameInMap("networkConfig")
        public ListLogstashResponseBodyResultNetworkConfig networkConfig;

        /**
         * <p>The number of nodes in the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("nodeAmount")
        public Integer nodeAmount;

        /**
         * <p>The configurations of the data node.</p>
         */
        @NameInMap("nodeSpec")
        public ListLogstashResponseBodyResultNodeSpec nodeSpec;

        /**
         * <p>The billing method of the instance. Valid values:</p>
         * <ul>
         * <li>prepaid: subscription.</li>
         * <li>postpaid: pay-as-you-go.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>postpaid</p>
         */
        @NameInMap("paymentType")
        public String paymentType;

        /**
         * <p>The ID of the resource group to which the Logstash instance belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfm2h5vbzd****</p>
         */
        @NameInMap("resourceGroupId")
        public String resourceGroupId;

        /**
         * <p>The status of the instance. Valid values:</p>
         * <ul>
         * <li>active: normal.</li>
         * <li>activating: activating.</li>
         * <li>inactive: frozen.</li>
         * <li>invalid: invalid.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>active</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The time when the instance was last updated.</p>
         * 
         * <strong>example:</strong>
         * <p>2018-07-18T10:10:04.484Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        /**
         * <p>The version of the instance. Only 6.7.0_with_X-Pack and 7.4.0_with_X-Pack are supported.</p>
         * 
         * <strong>example:</strong>
         * <p>6.7.0_with_X-Pack</p>
         */
        @NameInMap("version")
        public String version;

        public static ListLogstashResponseBodyResult build(java.util.Map<String, ?> map) throws Exception {
            ListLogstashResponseBodyResult self = new ListLogstashResponseBodyResult();
            return TeaModel.build(map, self);
        }

        public ListLogstashResponseBodyResult setTags(java.util.List<ListLogstashResponseBodyResultTags> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<ListLogstashResponseBodyResultTags> getTags() {
            return this.tags;
        }

        public ListLogstashResponseBodyResult setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListLogstashResponseBodyResult setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListLogstashResponseBodyResult setEndTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }
        public Long getEndTime() {
            return this.endTime;
        }

        public ListLogstashResponseBodyResult setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListLogstashResponseBodyResult setNetworkConfig(ListLogstashResponseBodyResultNetworkConfig networkConfig) {
            this.networkConfig = networkConfig;
            return this;
        }
        public ListLogstashResponseBodyResultNetworkConfig getNetworkConfig() {
            return this.networkConfig;
        }

        public ListLogstashResponseBodyResult setNodeAmount(Integer nodeAmount) {
            this.nodeAmount = nodeAmount;
            return this;
        }
        public Integer getNodeAmount() {
            return this.nodeAmount;
        }

        public ListLogstashResponseBodyResult setNodeSpec(ListLogstashResponseBodyResultNodeSpec nodeSpec) {
            this.nodeSpec = nodeSpec;
            return this;
        }
        public ListLogstashResponseBodyResultNodeSpec getNodeSpec() {
            return this.nodeSpec;
        }

        public ListLogstashResponseBodyResult setPaymentType(String paymentType) {
            this.paymentType = paymentType;
            return this;
        }
        public String getPaymentType() {
            return this.paymentType;
        }

        public ListLogstashResponseBodyResult setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public ListLogstashResponseBodyResult setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListLogstashResponseBodyResult setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public ListLogstashResponseBodyResult setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

}
