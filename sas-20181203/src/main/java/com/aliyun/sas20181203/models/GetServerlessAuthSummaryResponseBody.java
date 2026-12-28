// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetServerlessAuthSummaryResponseBody extends TeaModel {
    /**
     * <p>The returned data details.</p>
     */
    @NameInMap("Data")
    public GetServerlessAuthSummaryResponseBodyData data;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>F8B6F758-BCD4-597A-8A2C-DA5A552C****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the API call was successful. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Successful.</li>
     * <li><strong>false</strong>: Failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetServerlessAuthSummaryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetServerlessAuthSummaryResponseBody self = new GetServerlessAuthSummaryResponseBody();
        return TeaModel.build(map, self);
    }

    public GetServerlessAuthSummaryResponseBody setData(GetServerlessAuthSummaryResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetServerlessAuthSummaryResponseBodyData getData() {
        return this.data;
    }

    public GetServerlessAuthSummaryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetServerlessAuthSummaryResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetServerlessAuthSummaryResponseBodyData extends TeaModel {
        /**
         * <p>Specifies whether automatic binding is enabled. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Disabled.</li>
         * <li><strong>1</strong>: Enabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AutoBind")
        public Integer autoBind;

        /**
         * <p>Specifies whether pre-bound asset configurations exist. Pre-binding refers to the asset binding configurations selected in advance during purchase. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Does not exist.</li>
         * <li><strong>1</strong>: Exists.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("HasPreBindSetting")
        public Boolean hasPreBindSetting;

        /**
         * <p>Specifies whether the instance is a pay-as-you-go instance. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsPostPaid")
        public Boolean isPostPaid;

        /**
         * <p>The pay-as-you-go status of Serverless. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Active.</li>
         * <li><strong>false</strong>: Inactive.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsServerlessPostPaidValid")
        public Boolean isServerlessPostPaidValid;

        /**
         * <p>The pay-as-you-go module switch. Valid values:</p>
         * <ul>
         * <li><strong>VUL</strong>: Vulnerability fixing module.</li>
         * <li><strong>CSPM</strong>: Cloud Security Posture Management (CSPM) module.</li>
         * <li><strong>AGENTLESS</strong>: Agentless detection module.</li>
         * <li><strong>SERVERLESS</strong>: Serverless security module.</li>
         * <li><strong>CTDR</strong>: Cloud Threat Detection and Response (CTDR) module.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SERVERLESS</p>
         */
        @NameInMap("PostPaidModuleSwitch")
        public String postPaidModuleSwitch;

        /**
         * <p>The time when the pay-as-you-go billing method was activated. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1655432638000</p>
         */
        @NameInMap("PostPaidOpenTime")
        public Long postPaidOpenTime;

        /**
         * <p>The pay-as-you-go instance status. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: Active.</li>
         * <li><strong>2</strong>: Stopped due to overdue payment.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PostPaidStatus")
        public Integer postPaidStatus;

        /**
         * <p>The pay-as-you-go instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sas-postpay-**</p>
         */
        @NameInMap("PostpaidInstanceId")
        public String postpaidInstanceId;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The total number of bound applications.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("TotalBindAppCount")
        public Integer totalBindAppCount;

        /**
         * <p>The total number of bound cores.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TotalBindCoreCount")
        public Integer totalBindCoreCount;

        /**
         * <p>The total number of bound instances.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TotalBindInstanceCount")
        public Integer totalBindInstanceCount;

        /**
         * <p>The total number of unbound applications.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TotalUnBindAppCount")
        public Integer totalUnBindAppCount;

        /**
         * <p>The total number of unbound cores.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TotalUnBindCoreCount")
        public Integer totalUnBindCoreCount;

        /**
         * <p>The total number of unbound instances.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("TotalUnBindInstanceCount")
        public Integer totalUnBindInstanceCount;

        public static GetServerlessAuthSummaryResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetServerlessAuthSummaryResponseBodyData self = new GetServerlessAuthSummaryResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetServerlessAuthSummaryResponseBodyData setAutoBind(Integer autoBind) {
            this.autoBind = autoBind;
            return this;
        }
        public Integer getAutoBind() {
            return this.autoBind;
        }

        public GetServerlessAuthSummaryResponseBodyData setHasPreBindSetting(Boolean hasPreBindSetting) {
            this.hasPreBindSetting = hasPreBindSetting;
            return this;
        }
        public Boolean getHasPreBindSetting() {
            return this.hasPreBindSetting;
        }

        public GetServerlessAuthSummaryResponseBodyData setIsPostPaid(Boolean isPostPaid) {
            this.isPostPaid = isPostPaid;
            return this;
        }
        public Boolean getIsPostPaid() {
            return this.isPostPaid;
        }

        public GetServerlessAuthSummaryResponseBodyData setIsServerlessPostPaidValid(Boolean isServerlessPostPaidValid) {
            this.isServerlessPostPaidValid = isServerlessPostPaidValid;
            return this;
        }
        public Boolean getIsServerlessPostPaidValid() {
            return this.isServerlessPostPaidValid;
        }

        public GetServerlessAuthSummaryResponseBodyData setPostPaidModuleSwitch(String postPaidModuleSwitch) {
            this.postPaidModuleSwitch = postPaidModuleSwitch;
            return this;
        }
        public String getPostPaidModuleSwitch() {
            return this.postPaidModuleSwitch;
        }

        public GetServerlessAuthSummaryResponseBodyData setPostPaidOpenTime(Long postPaidOpenTime) {
            this.postPaidOpenTime = postPaidOpenTime;
            return this;
        }
        public Long getPostPaidOpenTime() {
            return this.postPaidOpenTime;
        }

        public GetServerlessAuthSummaryResponseBodyData setPostPaidStatus(Integer postPaidStatus) {
            this.postPaidStatus = postPaidStatus;
            return this;
        }
        public Integer getPostPaidStatus() {
            return this.postPaidStatus;
        }

        public GetServerlessAuthSummaryResponseBodyData setPostpaidInstanceId(String postpaidInstanceId) {
            this.postpaidInstanceId = postpaidInstanceId;
            return this;
        }
        public String getPostpaidInstanceId() {
            return this.postpaidInstanceId;
        }

        public GetServerlessAuthSummaryResponseBodyData setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetServerlessAuthSummaryResponseBodyData setTotalBindAppCount(Integer totalBindAppCount) {
            this.totalBindAppCount = totalBindAppCount;
            return this;
        }
        public Integer getTotalBindAppCount() {
            return this.totalBindAppCount;
        }

        public GetServerlessAuthSummaryResponseBodyData setTotalBindCoreCount(Integer totalBindCoreCount) {
            this.totalBindCoreCount = totalBindCoreCount;
            return this;
        }
        public Integer getTotalBindCoreCount() {
            return this.totalBindCoreCount;
        }

        public GetServerlessAuthSummaryResponseBodyData setTotalBindInstanceCount(Integer totalBindInstanceCount) {
            this.totalBindInstanceCount = totalBindInstanceCount;
            return this;
        }
        public Integer getTotalBindInstanceCount() {
            return this.totalBindInstanceCount;
        }

        public GetServerlessAuthSummaryResponseBodyData setTotalUnBindAppCount(Integer totalUnBindAppCount) {
            this.totalUnBindAppCount = totalUnBindAppCount;
            return this;
        }
        public Integer getTotalUnBindAppCount() {
            return this.totalUnBindAppCount;
        }

        public GetServerlessAuthSummaryResponseBodyData setTotalUnBindCoreCount(Integer totalUnBindCoreCount) {
            this.totalUnBindCoreCount = totalUnBindCoreCount;
            return this;
        }
        public Integer getTotalUnBindCoreCount() {
            return this.totalUnBindCoreCount;
        }

        public GetServerlessAuthSummaryResponseBodyData setTotalUnBindInstanceCount(Integer totalUnBindInstanceCount) {
            this.totalUnBindInstanceCount = totalUnBindInstanceCount;
            return this;
        }
        public Integer getTotalUnBindInstanceCount() {
            return this.totalUnBindInstanceCount;
        }

    }

}
