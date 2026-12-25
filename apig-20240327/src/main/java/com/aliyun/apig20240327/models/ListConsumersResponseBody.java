// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class ListConsumersResponseBody extends TeaModel {
    /**
     * <p>The response code.</p>
     * 
     * <strong>example:</strong>
     * <p>Ok</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The response data.</p>
     */
    @NameInMap("data")
    public ListConsumersResponseBodyData data;

    /**
     * <p>The response message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>9BDD6A7C-CBA7-504F-B8C5-51B9F16590F7</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListConsumersResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListConsumersResponseBody self = new ListConsumersResponseBody();
        return TeaModel.build(map, self);
    }

    public ListConsumersResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListConsumersResponseBody setData(ListConsumersResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListConsumersResponseBodyData getData() {
        return this.data;
    }

    public ListConsumersResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListConsumersResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListConsumersResponseBodyDataExpirationSummary extends TeaModel {
        /**
         * <p>The number of unexpired consumers with a remaining validity period of no more than seven days, including those that are manually disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("aboutToExpire")
        public Long aboutToExpire;

        /**
         * <p>The number of expired consumers, including those that are manually disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("expired")
        public Long expired;

        public static ListConsumersResponseBodyDataExpirationSummary build(java.util.Map<String, ?> map) throws Exception {
            ListConsumersResponseBodyDataExpirationSummary self = new ListConsumersResponseBodyDataExpirationSummary();
            return TeaModel.build(map, self);
        }

        public ListConsumersResponseBodyDataExpirationSummary setAboutToExpire(Long aboutToExpire) {
            this.aboutToExpire = aboutToExpire;
            return this;
        }
        public Long getAboutToExpire() {
            return this.aboutToExpire;
        }

        public ListConsumersResponseBodyDataExpirationSummary setExpired(Long expired) {
            this.expired = expired;
            return this;
        }
        public Long getExpired() {
            return this.expired;
        }

    }

    public static class ListConsumersResponseBodyDataItems extends TeaModel {
        /**
         * <p>The consumer ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cs-csheiftlhtgmp0j0hp4g</p>
         */
        @NameInMap("consumerId")
        public String consumerId;

        /**
         * <p>The creation timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1721097861050</p>
         */
        @NameInMap("createTimestamp")
        public Long createTimestamp;

        /**
         * <p>The publish status of the API in the current environment.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("deployStatus")
        public String deployStatus;

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>Test consumer</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>Specifies whether the consumer is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enable")
        public Boolean enable;

        /**
         * <p>The expiration time of the consumer. The value is a UNIX timestamp in seconds in UTC. A null value indicates that the consumer is permanently valid.</p>
         * 
         * <strong>example:</strong>
         * <p>1893456000</p>
         */
        @NameInMap("expireAt")
        public Long expireAt;

        /**
         * <p>The expiration status. Valid values: Permanent, InEffect, AboutToExpire, and Expired. The status is accurate to the second. A remaining validity period of exactly seven days is considered AboutToExpire, and an expired period is considered Expired.</p>
         * 
         * <strong>example:</strong>
         * <p>InEffect</p>
         */
        @NameInMap("expireStatus")
        public String expireStatus;

        /**
         * <p>The saved extended information of the consumer.</p>
         * 
         * <strong>example:</strong>
         * <p>partner-a</p>
         */
        @NameInMap("extInfo")
        public String extInfo;

        /**
         * <p>The consumer name.</p>
         * 
         * <strong>example:</strong>
         * <p>user-service</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The update timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1721123855214</p>
         */
        @NameInMap("updateTimestamp")
        public Long updateTimestamp;

        public static ListConsumersResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            ListConsumersResponseBodyDataItems self = new ListConsumersResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public ListConsumersResponseBodyDataItems setConsumerId(String consumerId) {
            this.consumerId = consumerId;
            return this;
        }
        public String getConsumerId() {
            return this.consumerId;
        }

        public ListConsumersResponseBodyDataItems setCreateTimestamp(Long createTimestamp) {
            this.createTimestamp = createTimestamp;
            return this;
        }
        public Long getCreateTimestamp() {
            return this.createTimestamp;
        }

        public ListConsumersResponseBodyDataItems setDeployStatus(String deployStatus) {
            this.deployStatus = deployStatus;
            return this;
        }
        public String getDeployStatus() {
            return this.deployStatus;
        }

        public ListConsumersResponseBodyDataItems setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListConsumersResponseBodyDataItems setEnable(Boolean enable) {
            this.enable = enable;
            return this;
        }
        public Boolean getEnable() {
            return this.enable;
        }

        public ListConsumersResponseBodyDataItems setExpireAt(Long expireAt) {
            this.expireAt = expireAt;
            return this;
        }
        public Long getExpireAt() {
            return this.expireAt;
        }

        public ListConsumersResponseBodyDataItems setExpireStatus(String expireStatus) {
            this.expireStatus = expireStatus;
            return this;
        }
        public String getExpireStatus() {
            return this.expireStatus;
        }

        public ListConsumersResponseBodyDataItems setExtInfo(String extInfo) {
            this.extInfo = extInfo;
            return this;
        }
        public String getExtInfo() {
            return this.extInfo;
        }

        public ListConsumersResponseBodyDataItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListConsumersResponseBodyDataItems setUpdateTimestamp(Long updateTimestamp) {
            this.updateTimestamp = updateTimestamp;
            return this;
        }
        public Long getUpdateTimestamp() {
            return this.updateTimestamp;
        }

    }

    public static class ListConsumersResponseBodyData extends TeaModel {
        /**
         * <p>The count of expiration reminders for all consumers under the same account and gateway type. This count is not affected by the name, description, status filters, or pagination. This field is returned only when includeExpirationSummary is set to true.</p>
         */
        @NameInMap("expirationSummary")
        public ListConsumersResponseBodyDataExpirationSummary expirationSummary;

        /**
         * <p>The list of consumers.</p>
         */
        @NameInMap("items")
        public java.util.List<ListConsumersResponseBodyDataItems> items;

        /**
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("pageNumber")
        public Integer pageNumber;

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("pageSize")
        public Integer pageSize;

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>18</p>
         */
        @NameInMap("totalSize")
        public Integer totalSize;

        public static ListConsumersResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListConsumersResponseBodyData self = new ListConsumersResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListConsumersResponseBodyData setExpirationSummary(ListConsumersResponseBodyDataExpirationSummary expirationSummary) {
            this.expirationSummary = expirationSummary;
            return this;
        }
        public ListConsumersResponseBodyDataExpirationSummary getExpirationSummary() {
            return this.expirationSummary;
        }

        public ListConsumersResponseBodyData setItems(java.util.List<ListConsumersResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<ListConsumersResponseBodyDataItems> getItems() {
            return this.items;
        }

        public ListConsumersResponseBodyData setPageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Integer getPageNumber() {
            return this.pageNumber;
        }

        public ListConsumersResponseBodyData setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListConsumersResponseBodyData setTotalSize(Integer totalSize) {
            this.totalSize = totalSize;
            return this;
        }
        public Integer getTotalSize() {
            return this.totalSize;
        }

    }

}
