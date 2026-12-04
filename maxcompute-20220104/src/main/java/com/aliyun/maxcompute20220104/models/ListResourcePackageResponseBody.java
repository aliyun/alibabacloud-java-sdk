// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListResourcePackageResponseBody extends TeaModel {
    /**
     * <p>The list of resource plans that belong to the current account.</p>
     */
    @NameInMap("data")
    public java.util.List<ListResourcePackageResponseBodyData> data;

    /**
     * <p>The error code returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>INTERNAL_SERVER_ERROR</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>Internal Server Error</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code of the error response.</p>
     * 
     * <strong>example:</strong>
     * <p>500</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The ID of the request. You can use the request ID to query request logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListResourcePackageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListResourcePackageResponseBody self = new ListResourcePackageResponseBody();
        return TeaModel.build(map, self);
    }

    public ListResourcePackageResponseBody setData(java.util.List<ListResourcePackageResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListResourcePackageResponseBodyData> getData() {
        return this.data;
    }

    public ListResourcePackageResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListResourcePackageResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListResourcePackageResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListResourcePackageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListResourcePackageResponseBodyData extends TeaModel {
        /**
         * <p>The commodity code of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_storage_dp_cn</p>
         */
        @NameInMap("commodityCode")
        public String commodityCode;

        /**
         * <p>The time when the instance was created or took effect. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1793520000000</p>
         */
        @NameInMap("createTime")
        public Long createTime;

        /**
         * <p>The time when the instance expires. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1796112000000</p>
         */
        @NameInMap("expireDate")
        public Long expireDate;

        /**
         * <p>The ID of the commodity instance.</p>
         * 
         * <strong>example:</strong>
         * <p>example_instance_001</p>
         */
        @NameInMap("instanceId")
        public String instanceId;

        /**
         * <p>The status of the commodity instance. A value of NORMAL indicates that the instance is normal.</p>
         * 
         * <strong>example:</strong>
         * <p>NORMAL</p>
         */
        @NameInMap("instanceStatus")
        public String instanceStatus;

        /**
         * <p>The region ID of the resource plan. This field may be omitted in the current API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The specification code of the commodity to which the instance belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>OdpsPlusStandardPackage</p>
         */
        @NameInMap("specCode")
        public String specCode;

        public static ListResourcePackageResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListResourcePackageResponseBodyData self = new ListResourcePackageResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListResourcePackageResponseBodyData setCommodityCode(String commodityCode) {
            this.commodityCode = commodityCode;
            return this;
        }
        public String getCommodityCode() {
            return this.commodityCode;
        }

        public ListResourcePackageResponseBodyData setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public ListResourcePackageResponseBodyData setExpireDate(Long expireDate) {
            this.expireDate = expireDate;
            return this;
        }
        public Long getExpireDate() {
            return this.expireDate;
        }

        public ListResourcePackageResponseBodyData setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListResourcePackageResponseBodyData setInstanceStatus(String instanceStatus) {
            this.instanceStatus = instanceStatus;
            return this;
        }
        public String getInstanceStatus() {
            return this.instanceStatus;
        }

        public ListResourcePackageResponseBodyData setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListResourcePackageResponseBodyData setSpecCode(String specCode) {
            this.specCode = specCode;
            return this;
        }
        public String getSpecCode() {
            return this.specCode;
        }

    }

}
