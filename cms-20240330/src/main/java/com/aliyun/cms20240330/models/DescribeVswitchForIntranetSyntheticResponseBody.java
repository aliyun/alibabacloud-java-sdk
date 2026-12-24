// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DescribeVswitchForIntranetSyntheticResponseBody extends TeaModel {
    /**
     * <p>The message returned by the API operation.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The page number of the query result. If <code>queryAll=true</code> and pagination information is returned, the value is 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Long pageNumber;

    /**
     * <p>The number of entries per page in a paged query. If <code>queryAll=true</code>, this value indicates the number of vSwitches returned in the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>12A3B45C-D67E-48F9-A012-3456789BCD01</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The processing status returned by the API operation. A value of <code>true</code> indicates success, and a value of <code>false</code> indicates failure.</p>
     */
    @NameInMap("success")
    public Boolean success;

    /**
     * <p>The total number of vSwitches that meet the query conditions. If <code>queryAll=true</code>, this value indicates the number of vSwitches returned in the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("totalCount")
    public Long totalCount;

    /**
     * <p>The list of vSwitches that meet the query conditions. Each item includes the vSwitch ID, name, zone, and internal network probing availability status.</p>
     */
    @NameInMap("vswitches")
    public java.util.List<DescribeVswitchForIntranetSyntheticResponseBodyVswitches> vswitches;

    public static DescribeVswitchForIntranetSyntheticResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeVswitchForIntranetSyntheticResponseBody self = new DescribeVswitchForIntranetSyntheticResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeVswitchForIntranetSyntheticResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeVswitchForIntranetSyntheticResponseBody setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public DescribeVswitchForIntranetSyntheticResponseBody setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public DescribeVswitchForIntranetSyntheticResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeVswitchForIntranetSyntheticResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DescribeVswitchForIntranetSyntheticResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public DescribeVswitchForIntranetSyntheticResponseBody setVswitches(java.util.List<DescribeVswitchForIntranetSyntheticResponseBodyVswitches> vswitches) {
        this.vswitches = vswitches;
        return this;
    }
    public java.util.List<DescribeVswitchForIntranetSyntheticResponseBodyVswitches> getVswitches() {
        return this.vswitches;
    }

    public static class DescribeVswitchForIntranetSyntheticResponseBodyVswitches extends TeaModel {
        /**
         * <p>Indicates whether the zone where the vSwitch resides supports internal network probing. A value of <code>true</code> indicates that internal network probing is supported, and a value of <code>false</code> indicates that internal network probing is not supported.</p>
         */
        @NameInMap("available")
        public Boolean available;

        /**
         * <p>The ID of the vSwitch.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-25bcdxs7pv1****</p>
         */
        @NameInMap("vswitchId")
        public String vswitchId;

        /**
         * <p>The name of the vSwitch.</p>
         * 
         * <strong>example:</strong>
         * <p>vSwitch</p>
         */
        @NameInMap("vswitchName")
        public String vswitchName;

        /**
         * <p>The ID of the zone where the vSwitch resides.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-d</p>
         */
        @NameInMap("zoneId")
        public String zoneId;

        public static DescribeVswitchForIntranetSyntheticResponseBodyVswitches build(java.util.Map<String, ?> map) throws Exception {
            DescribeVswitchForIntranetSyntheticResponseBodyVswitches self = new DescribeVswitchForIntranetSyntheticResponseBodyVswitches();
            return TeaModel.build(map, self);
        }

        public DescribeVswitchForIntranetSyntheticResponseBodyVswitches setAvailable(Boolean available) {
            this.available = available;
            return this;
        }
        public Boolean getAvailable() {
            return this.available;
        }

        public DescribeVswitchForIntranetSyntheticResponseBodyVswitches setVswitchId(String vswitchId) {
            this.vswitchId = vswitchId;
            return this;
        }
        public String getVswitchId() {
            return this.vswitchId;
        }

        public DescribeVswitchForIntranetSyntheticResponseBodyVswitches setVswitchName(String vswitchName) {
            this.vswitchName = vswitchName;
            return this;
        }
        public String getVswitchName() {
            return this.vswitchName;
        }

        public DescribeVswitchForIntranetSyntheticResponseBodyVswitches setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

}
