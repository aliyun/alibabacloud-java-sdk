// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class GetBasicStatisticsResponseBody extends TeaModel {
    /**
     * <p>The return code. A value of 200 indicates success.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The backup statistics across all regions.</p>
     */
    @NameInMap("GlobalStatistics")
    public GetBasicStatisticsResponseBodyGlobalStatistics globalStatistics;

    /**
     * <p>The return message. successful is returned if the request is successful. If an error occurs, the corresponding error message is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The backup statistics for each region.</p>
     */
    @NameInMap("RegionStatistics")
    public java.util.List<GetBasicStatisticsResponseBodyRegionStatistics> regionStatistics;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>EB526A5D-1FE2-51C1-B790-1732C1DBA969</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The backup type. Valid values:</p>
     * <ul>
     * <li><strong>ECS_FILE</strong>: ECS file backup.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ECS_FILE</p>
     */
    @NameInMap("SourceType")
    public String sourceType;

    /**
     * <p>Indicates whether the request is successful.</p>
     * <ul>
     * <li>true: The request is successful.</li>
     * <li>false: The request failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetBasicStatisticsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetBasicStatisticsResponseBody self = new GetBasicStatisticsResponseBody();
        return TeaModel.build(map, self);
    }

    public GetBasicStatisticsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetBasicStatisticsResponseBody setGlobalStatistics(GetBasicStatisticsResponseBodyGlobalStatistics globalStatistics) {
        this.globalStatistics = globalStatistics;
        return this;
    }
    public GetBasicStatisticsResponseBodyGlobalStatistics getGlobalStatistics() {
        return this.globalStatistics;
    }

    public GetBasicStatisticsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetBasicStatisticsResponseBody setRegionStatistics(java.util.List<GetBasicStatisticsResponseBodyRegionStatistics> regionStatistics) {
        this.regionStatistics = regionStatistics;
        return this;
    }
    public java.util.List<GetBasicStatisticsResponseBodyRegionStatistics> getRegionStatistics() {
        return this.regionStatistics;
    }

    public GetBasicStatisticsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetBasicStatisticsResponseBody setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

    public GetBasicStatisticsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetBasicStatisticsResponseBodyGlobalStatistics extends TeaModel {
        /**
         * <p>The size of backed-up data. Unit: bytes.</p>
         * <ul>
         * <li>If SourceType is set to ECS_FILE, this parameter indicates the capacity of backed-up cloud disks.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>42949672960</p>
         */
        @NameInMap("ProtectedDataSize")
        public Long protectedDataSize;

        /**
         * <p>The backup resource count.</p>
         * <ul>
         * <li>If SourceType is set to ECS_FILE, this parameter indicates the number of backup ECS instances.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("ProtectedResourceCount")
        public Integer protectedResourceCount;

        public static GetBasicStatisticsResponseBodyGlobalStatistics build(java.util.Map<String, ?> map) throws Exception {
            GetBasicStatisticsResponseBodyGlobalStatistics self = new GetBasicStatisticsResponseBodyGlobalStatistics();
            return TeaModel.build(map, self);
        }

        public GetBasicStatisticsResponseBodyGlobalStatistics setProtectedDataSize(Long protectedDataSize) {
            this.protectedDataSize = protectedDataSize;
            return this;
        }
        public Long getProtectedDataSize() {
            return this.protectedDataSize;
        }

        public GetBasicStatisticsResponseBodyGlobalStatistics setProtectedResourceCount(Integer protectedResourceCount) {
            this.protectedResourceCount = protectedResourceCount;
            return this;
        }
        public Integer getProtectedResourceCount() {
            return this.protectedResourceCount;
        }

    }

    public static class GetBasicStatisticsResponseBodyRegionStatistics extends TeaModel {
        /**
         * <p>The size of backed-up data. Unit: bytes.</p>
         * <ul>
         * <li>If SourceType is set to ECS_FILE, this parameter indicates the capacity of backed-up cloud disks.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>42949672960</p>
         */
        @NameInMap("ProtectedDataSize")
        public Long protectedDataSize;

        /**
         * <p>The backup resource count.</p>
         * <ul>
         * <li>If SourceType is set to ECS_FILE, this parameter indicates the number of backup ECS instances.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("ProtectedResourceCount")
        public Integer protectedResourceCount;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shenzhen</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        public static GetBasicStatisticsResponseBodyRegionStatistics build(java.util.Map<String, ?> map) throws Exception {
            GetBasicStatisticsResponseBodyRegionStatistics self = new GetBasicStatisticsResponseBodyRegionStatistics();
            return TeaModel.build(map, self);
        }

        public GetBasicStatisticsResponseBodyRegionStatistics setProtectedDataSize(Long protectedDataSize) {
            this.protectedDataSize = protectedDataSize;
            return this;
        }
        public Long getProtectedDataSize() {
            return this.protectedDataSize;
        }

        public GetBasicStatisticsResponseBodyRegionStatistics setProtectedResourceCount(Integer protectedResourceCount) {
            this.protectedResourceCount = protectedResourceCount;
            return this;
        }
        public Integer getProtectedResourceCount() {
            return this.protectedResourceCount;
        }

        public GetBasicStatisticsResponseBodyRegionStatistics setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

    }

}
