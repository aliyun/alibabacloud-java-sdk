// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rocketmq20220801.models;

import com.aliyun.tea.*;

public class ListInstancesResponseBody extends TeaModel {
    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>MissingPageNumber</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The response data.</p>
     */
    @NameInMap("data")
    public ListInstancesResponseBodyData data;

    /**
     * <p>The dynamic error code.</p>
     * 
     * <strong>example:</strong>
     * <p>PageNumber</p>
     */
    @NameInMap("dynamicCode")
    public String dynamicCode;

    /**
     * <p>The dynamic error message.</p>
     * 
     * <strong>example:</strong>
     * <p>pageNumber</p>
     */
    @NameInMap("dynamicMessage")
    public String dynamicMessage;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>400</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>Parameter pageNumber is mandatory for this action .</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID. Each request ID is unique and can be used for troubleshooting and issue resolution.</p>
     * 
     * <strong>example:</strong>
     * <p>84445A20-2B50-5306-A3C0-AF99FC1833C6</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the operation is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static ListInstancesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListInstancesResponseBody self = new ListInstancesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListInstancesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListInstancesResponseBody setData(ListInstancesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListInstancesResponseBodyData getData() {
        return this.data;
    }

    public ListInstancesResponseBody setDynamicCode(String dynamicCode) {
        this.dynamicCode = dynamicCode;
        return this;
    }
    public String getDynamicCode() {
        return this.dynamicCode;
    }

    public ListInstancesResponseBody setDynamicMessage(String dynamicMessage) {
        this.dynamicMessage = dynamicMessage;
        return this;
    }
    public String getDynamicMessage() {
        return this.dynamicMessage;
    }

    public ListInstancesResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListInstancesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListInstancesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListInstancesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListInstancesResponseBodyDataListProductInfo extends TeaModel {
        /**
         * <p>The capacity pattern. Valid values:</p>
         * <ul>
         * <li>provisioned: Provisioned and elastic.</li>
         * <li>ondemand: Pay-as-you-go.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>provisioned</p>
         */
        @NameInMap("capacityType")
        public String capacityType;

        /**
         * <p>Specifies whether the message trace feature is enabled. Valid values:</p>
         * <ul>
         * <li>true: The message trace feature is enabled.</li>
         * <li>false: The message trace feature is disabled.</li>
         * </ul>
         * <p>&lt;props=&quot;intl&quot;&gt;This parameter does not take effect. The instance supports the message trace feature by default regardless of the parameter value.
         * &lt;props=&quot;china&quot;&gt;This parameter takes effect only for serverless instances. If the message trace feature is enabled, message trace fees are incurred. For more information about billing, see <a href="https://help.aliyun.com/document_detail/2586280.html">Serverless billing</a>.</p>
         * <p>&lt;props=&quot;china&quot;&gt;This parameter does not take effect for pay-as-you-go and subscription instances. These instances support the message trace feature by default regardless of the parameter value.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("traceOn")
        public Boolean traceOn;

        public static ListInstancesResponseBodyDataListProductInfo build(java.util.Map<String, ?> map) throws Exception {
            ListInstancesResponseBodyDataListProductInfo self = new ListInstancesResponseBodyDataListProductInfo();
            return TeaModel.build(map, self);
        }

        public ListInstancesResponseBodyDataListProductInfo setCapacityType(String capacityType) {
            this.capacityType = capacityType;
            return this;
        }
        public String getCapacityType() {
            return this.capacityType;
        }

        public ListInstancesResponseBodyDataListProductInfo setTraceOn(Boolean traceOn) {
            this.traceOn = traceOn;
            return this;
        }
        public Boolean getTraceOn() {
            return this.traceOn;
        }

    }

    public static class ListInstancesResponseBodyDataListTags extends TeaModel {
        /**
         * <p>The key of the resource tag.</p>
         * 
         * <strong>example:</strong>
         * <p>key</p>
         */
        @NameInMap("key")
        public String key;

        /**
         * <p>The value of the resource tag.</p>
         * 
         * <strong>example:</strong>
         * <p>value</p>
         */
        @NameInMap("value")
        public String value;

        public static ListInstancesResponseBodyDataListTags build(java.util.Map<String, ?> map) throws Exception {
            ListInstancesResponseBodyDataListTags self = new ListInstancesResponseBodyDataListTags();
            return TeaModel.build(map, self);
        }

        public ListInstancesResponseBodyDataListTags setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ListInstancesResponseBodyDataListTags setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class ListInstancesResponseBodyDataList extends TeaModel {
        /**
         * <p>The commodity code of the MSMQ queue RocketMQ 5.x series instance, such as ons_rmqsub_public_cn.</p>
         * 
         * <strong>example:</strong>
         * <p>ons_rmqsub_public_cn</p>
         */
        @NameInMap("commodityCode")
        public String commodityCode;

        /**
         * <p>The time when the instance version was updated. The format is YYYY-MM-DD HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-08-01 00:00:00</p>
         */
        @NameInMap("createTime")
        @Deprecated
        public String createTime;

        /**
         * <p>The creation timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1794463060974</p>
         */
        @NameInMap("createTimestamp")
        public Long createTimestamp;

        /**
         * <p>The time when the instance expires. The format is YYYY-MM-DD HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-09-01 00:00:00</p>
         */
        @NameInMap("expireTime")
        @Deprecated
        public String expireTime;

        /**
         * <p>The time when the instance expires.</p>
         * 
         * <strong>example:</strong>
         * <p>1794463060974</p>
         */
        @NameInMap("expireTimestamp")
        public Long expireTimestamp;

        /**
         * <p>The version end timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1797411322000</p>
         */
        @NameInMap("gmtEndTimestamp")
        public Long gmtEndTimestamp;

        /**
         * <p>The version start timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1797324922000</p>
         */
        @NameInMap("gmtStartTimestamp")
        public Long gmtStartTimestamp;

        /**
         * <p>The number of consumer groups created in the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("groupCount")
        public Long groupCount;

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rmq-cn-7e22ody****</p>
         */
        @NameInMap("instanceId")
        public String instanceId;

        /**
         * <p>The instance name.</p>
         * 
         * <strong>example:</strong>
         * <p>test instance</p>
         */
        @NameInMap("instanceName")
        public String instanceName;

        /**
         * <p>The billing method of the instance. Valid values:</p>
         * <ul>
         * <li>PayAsYouGo: Pay-as-you-go.</li>
         * <li>Subscription: Subscription.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Subscription</p>
         */
        @NameInMap("paymentType")
        public String paymentType;

        /**
         * <p>The product information.</p>
         */
        @NameInMap("productInfo")
        public ListInstancesResponseBodyDataListProductInfo productInfo;

        /**
         * <p>The ID of the region to which the instance belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The time when the instance is released. The format is YYYY-MM-DD HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-09-07 00:00:00</p>
         */
        @NameInMap("releaseTime")
        @Deprecated
        public String releaseTime;

        /**
         * <p>The instance release time.</p>
         * 
         * <strong>example:</strong>
         * <p>1794463060974</p>
         */
        @NameInMap("releaseTimestamp")
        public Long releaseTimestamp;

        /**
         * <p>The remarks of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>This is remark for instance.</p>
         */
        @NameInMap("remark")
        public String remark;

        /**
         * <p>The ID of the resource group to which the instance belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfmx7caj******</p>
         */
        @NameInMap("resourceGroupId")
        public String resourceGroupId;

        /**
         * <p>The primary series code of the instance. Valid values:</p>
         * <ul>
         * <li>standard: Standard Edition.</li>
         * <li>ultimate: Platinum Edition.</li>
         * <li>professional: Professional Edition.</li>
         * <li>shared: Shared Edition.</li>
         * <li>dedicated: Exclusive Edition.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>standard</p>
         */
        @NameInMap("seriesCode")
        public String seriesCode;

        /**
         * <p>The service encoding of the instance. The service encoding for MSMQ queue RocketMQ is rmq.</p>
         * 
         * <strong>example:</strong>
         * <p>rmq</p>
         */
        @NameInMap("serviceCode")
        public String serviceCode;

        /**
         * <p>The time when the instance was created. The format is YYYY-MM-DD HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-08-01 00:00:00</p>
         */
        @NameInMap("startTime")
        @Deprecated
        public String startTime;

        /**
         * <p>The instance start time.</p>
         * 
         * <strong>example:</strong>
         * <p>1794463060974</p>
         */
        @NameInMap("startTimestamp")
        public Long startTimestamp;

        /**
         * <p>The instance status. Valid values:</p>
         * <ul>
         * <li>RELEASED: Released.</li>
         * <li>RUNNING: Running.</li>
         * <li>STOPPED: Stopped.</li>
         * <li>CHANGING: Changing.</li>
         * <li>CREATING: Creating.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>RUNNING</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The sub-series code of the instance. Valid values:</p>
         * <ul>
         * <li>cluster_ha: Cluster High-availability Edition.</li>
         * <li>single_node: Single-node Edition.</li>
         * <li>serverless: Serverless Edition.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cluster_ha</p>
         */
        @NameInMap("subSeriesCode")
        public String subSeriesCode;

        /**
         * <p>The list of resource tags.</p>
         */
        @NameInMap("tags")
        public java.util.List<ListInstancesResponseBodyDataListTags> tags;

        /**
         * <p>The number of topics created in the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("topicCount")
        public Long topicCount;

        /**
         * <p>The time when the instance was last modified. The format is YYYY-MM-DD HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-08-02 00:00:00</p>
         */
        @NameInMap("updateTime")
        @Deprecated
        public String updateTime;

        /**
         * <p>The modification timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1794463060974</p>
         */
        @NameInMap("updateTimestamp")
        public Long updateTimestamp;

        /**
         * <p>The ID of the user who owns the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>6W0xz2uPfiwp****</p>
         */
        @NameInMap("userId")
        public String userId;

        public static ListInstancesResponseBodyDataList build(java.util.Map<String, ?> map) throws Exception {
            ListInstancesResponseBodyDataList self = new ListInstancesResponseBodyDataList();
            return TeaModel.build(map, self);
        }

        public ListInstancesResponseBodyDataList setCommodityCode(String commodityCode) {
            this.commodityCode = commodityCode;
            return this;
        }
        public String getCommodityCode() {
            return this.commodityCode;
        }

        @Deprecated
        public ListInstancesResponseBodyDataList setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListInstancesResponseBodyDataList setCreateTimestamp(Long createTimestamp) {
            this.createTimestamp = createTimestamp;
            return this;
        }
        public Long getCreateTimestamp() {
            return this.createTimestamp;
        }

        @Deprecated
        public ListInstancesResponseBodyDataList setExpireTime(String expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public String getExpireTime() {
            return this.expireTime;
        }

        public ListInstancesResponseBodyDataList setExpireTimestamp(Long expireTimestamp) {
            this.expireTimestamp = expireTimestamp;
            return this;
        }
        public Long getExpireTimestamp() {
            return this.expireTimestamp;
        }

        public ListInstancesResponseBodyDataList setGmtEndTimestamp(Long gmtEndTimestamp) {
            this.gmtEndTimestamp = gmtEndTimestamp;
            return this;
        }
        public Long getGmtEndTimestamp() {
            return this.gmtEndTimestamp;
        }

        public ListInstancesResponseBodyDataList setGmtStartTimestamp(Long gmtStartTimestamp) {
            this.gmtStartTimestamp = gmtStartTimestamp;
            return this;
        }
        public Long getGmtStartTimestamp() {
            return this.gmtStartTimestamp;
        }

        public ListInstancesResponseBodyDataList setGroupCount(Long groupCount) {
            this.groupCount = groupCount;
            return this;
        }
        public Long getGroupCount() {
            return this.groupCount;
        }

        public ListInstancesResponseBodyDataList setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListInstancesResponseBodyDataList setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public ListInstancesResponseBodyDataList setPaymentType(String paymentType) {
            this.paymentType = paymentType;
            return this;
        }
        public String getPaymentType() {
            return this.paymentType;
        }

        public ListInstancesResponseBodyDataList setProductInfo(ListInstancesResponseBodyDataListProductInfo productInfo) {
            this.productInfo = productInfo;
            return this;
        }
        public ListInstancesResponseBodyDataListProductInfo getProductInfo() {
            return this.productInfo;
        }

        public ListInstancesResponseBodyDataList setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        @Deprecated
        public ListInstancesResponseBodyDataList setReleaseTime(String releaseTime) {
            this.releaseTime = releaseTime;
            return this;
        }
        public String getReleaseTime() {
            return this.releaseTime;
        }

        public ListInstancesResponseBodyDataList setReleaseTimestamp(Long releaseTimestamp) {
            this.releaseTimestamp = releaseTimestamp;
            return this;
        }
        public Long getReleaseTimestamp() {
            return this.releaseTimestamp;
        }

        public ListInstancesResponseBodyDataList setRemark(String remark) {
            this.remark = remark;
            return this;
        }
        public String getRemark() {
            return this.remark;
        }

        public ListInstancesResponseBodyDataList setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public ListInstancesResponseBodyDataList setSeriesCode(String seriesCode) {
            this.seriesCode = seriesCode;
            return this;
        }
        public String getSeriesCode() {
            return this.seriesCode;
        }

        public ListInstancesResponseBodyDataList setServiceCode(String serviceCode) {
            this.serviceCode = serviceCode;
            return this;
        }
        public String getServiceCode() {
            return this.serviceCode;
        }

        @Deprecated
        public ListInstancesResponseBodyDataList setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

        public ListInstancesResponseBodyDataList setStartTimestamp(Long startTimestamp) {
            this.startTimestamp = startTimestamp;
            return this;
        }
        public Long getStartTimestamp() {
            return this.startTimestamp;
        }

        public ListInstancesResponseBodyDataList setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListInstancesResponseBodyDataList setSubSeriesCode(String subSeriesCode) {
            this.subSeriesCode = subSeriesCode;
            return this;
        }
        public String getSubSeriesCode() {
            return this.subSeriesCode;
        }

        public ListInstancesResponseBodyDataList setTags(java.util.List<ListInstancesResponseBodyDataListTags> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<ListInstancesResponseBodyDataListTags> getTags() {
            return this.tags;
        }

        public ListInstancesResponseBodyDataList setTopicCount(Long topicCount) {
            this.topicCount = topicCount;
            return this;
        }
        public Long getTopicCount() {
            return this.topicCount;
        }

        @Deprecated
        public ListInstancesResponseBodyDataList setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

        public ListInstancesResponseBodyDataList setUpdateTimestamp(Long updateTimestamp) {
            this.updateTimestamp = updateTimestamp;
            return this;
        }
        public Long getUpdateTimestamp() {
            return this.updateTimestamp;
        }

        public ListInstancesResponseBodyDataList setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

    }

    public static class ListInstancesResponseBodyData extends TeaModel {
        /**
         * <p>The paginated data.</p>
         */
        @NameInMap("list")
        public java.util.List<ListInstancesResponseBodyDataList> list;

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("pageNumber")
        public Long pageNumber;

        /**
         * <p>The page size.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("pageSize")
        public Long pageSize;

        /**
         * <p>The total number of returned results.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("totalCount")
        public Long totalCount;

        public static ListInstancesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListInstancesResponseBodyData self = new ListInstancesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListInstancesResponseBodyData setList(java.util.List<ListInstancesResponseBodyDataList> list) {
            this.list = list;
            return this;
        }
        public java.util.List<ListInstancesResponseBodyDataList> getList() {
            return this.list;
        }

        public ListInstancesResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public ListInstancesResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public ListInstancesResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
