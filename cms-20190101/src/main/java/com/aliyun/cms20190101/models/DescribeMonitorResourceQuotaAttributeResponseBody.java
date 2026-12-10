// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DescribeMonitorResourceQuotaAttributeResponseBody extends TeaModel {
    /**
     * <p>The status code.</p>
     * <blockquote>
     * <p>A value of 200 indicates success.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>The specified resource is not found.</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>31BC7201-00F2-47B2-B7B9-6A173076ACE</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The quota details of CloudMonitor.</p>
     */
    @NameInMap("ResourceQuota")
    public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuota resourceQuota;

    public static DescribeMonitorResourceQuotaAttributeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeMonitorResourceQuotaAttributeResponseBody self = new DescribeMonitorResourceQuotaAttributeResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeMonitorResourceQuotaAttributeResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeMonitorResourceQuotaAttributeResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeMonitorResourceQuotaAttributeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeMonitorResourceQuotaAttributeResponseBody setResourceQuota(DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuota resourceQuota) {
        this.resourceQuota = resourceQuota;
        return this;
    }
    public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuota getResourceQuota() {
        return this.resourceQuota;
    }

    public static class DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaApi extends TeaModel {
        /**
         * <p>The total API quota. Unit: 10,000 calls.</p>
         * 
         * <strong>example:</strong>
         * <p>500</p>
         */
        @NameInMap("QuotaLimit")
        public Integer quotaLimit;

        /**
         * <p>The API quota within the plan. Unit: 10,000 calls.</p>
         * 
         * <strong>example:</strong>
         * <p>500</p>
         */
        @NameInMap("QuotaPackage")
        public Integer quotaPackage;

        /**
         * <p>The used API quota within the plan. Unit: calls.</p>
         * 
         * <strong>example:</strong>
         * <p>9987</p>
         */
        @NameInMap("QuotaUsed")
        public Integer quotaUsed;

        public static DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaApi build(java.util.Map<String, ?> map) throws Exception {
            DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaApi self = new DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaApi();
            return TeaModel.build(map, self);
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaApi setQuotaLimit(Integer quotaLimit) {
            this.quotaLimit = quotaLimit;
            return this;
        }
        public Integer getQuotaLimit() {
            return this.quotaLimit;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaApi setQuotaPackage(Integer quotaPackage) {
            this.quotaPackage = quotaPackage;
            return this;
        }
        public Integer getQuotaPackage() {
            return this.quotaPackage;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaApi setQuotaUsed(Integer quotaUsed) {
            this.quotaUsed = quotaUsed;
            return this;
        }
        public Integer getQuotaUsed() {
            return this.quotaUsed;
        }

    }

    public static class DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaCustomMonitor extends TeaModel {
        /**
         * <p>The total quota for custom monitoring time series. Unit: time series.</p>
         * 
         * <strong>example:</strong>
         * <p>1200</p>
         */
        @NameInMap("QuotaLimit")
        public Integer quotaLimit;

        /**
         * <p>The quota for custom monitoring time series within the plan. Unit: time series.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("QuotaPackage")
        public Integer quotaPackage;

        /**
         * <p>The used quota for custom monitoring time series within the plan. Unit: time series.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("QuotaUsed")
        public Integer quotaUsed;

        public static DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaCustomMonitor build(java.util.Map<String, ?> map) throws Exception {
            DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaCustomMonitor self = new DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaCustomMonitor();
            return TeaModel.build(map, self);
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaCustomMonitor setQuotaLimit(Integer quotaLimit) {
            this.quotaLimit = quotaLimit;
            return this;
        }
        public Integer getQuotaLimit() {
            return this.quotaLimit;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaCustomMonitor setQuotaPackage(Integer quotaPackage) {
            this.quotaPackage = quotaPackage;
            return this;
        }
        public Integer getQuotaPackage() {
            return this.quotaPackage;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaCustomMonitor setQuotaUsed(Integer quotaUsed) {
            this.quotaUsed = quotaUsed;
            return this;
        }
        public Integer getQuotaUsed() {
            return this.quotaUsed;
        }

    }

    public static class DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaEnterpriseQuota extends TeaModel {
        /**
         * <p>The instance ID of Hybrid Cloud Monitoring.</p>
         * 
         * <strong>example:</strong>
         * <p>cms_enterprise_public_cn-7mz27pd****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The description of Hybrid Cloud Monitoring.</p>
         * 
         * <strong>example:</strong>
         * <p>ENTERPRISE</p>
         */
        @NameInMap("SuitInfo")
        public String suitInfo;

        public static DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaEnterpriseQuota build(java.util.Map<String, ?> map) throws Exception {
            DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaEnterpriseQuota self = new DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaEnterpriseQuota();
            return TeaModel.build(map, self);
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaEnterpriseQuota setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaEnterpriseQuota setSuitInfo(String suitInfo) {
            this.suitInfo = suitInfo;
            return this;
        }
        public String getSuitInfo() {
            return this.suitInfo;
        }

    }

    public static class DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaEventMonitor extends TeaModel {
        /**
         * <p>The total quota for event monitoring. Unit: 10,000.</p>
         * 
         * <strong>example:</strong>
         * <p>55</p>
         */
        @NameInMap("QuotaLimit")
        public Integer quotaLimit;

        /**
         * <p>The quota for event monitoring within the plan. Unit: 10,000.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("QuotaPackage")
        public Integer quotaPackage;

        /**
         * <p>The used quota for event monitoring within the plan. Unit: 10,000.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("QuotaUsed")
        public Integer quotaUsed;

        public static DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaEventMonitor build(java.util.Map<String, ?> map) throws Exception {
            DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaEventMonitor self = new DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaEventMonitor();
            return TeaModel.build(map, self);
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaEventMonitor setQuotaLimit(Integer quotaLimit) {
            this.quotaLimit = quotaLimit;
            return this;
        }
        public Integer getQuotaLimit() {
            return this.quotaLimit;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaEventMonitor setQuotaPackage(Integer quotaPackage) {
            this.quotaPackage = quotaPackage;
            return this;
        }
        public Integer getQuotaPackage() {
            return this.quotaPackage;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaEventMonitor setQuotaUsed(Integer quotaUsed) {
            this.quotaUsed = quotaUsed;
            return this;
        }
        public Integer getQuotaUsed() {
            return this.quotaUsed;
        }

    }

    public static class DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaLogMonitor extends TeaModel {
        /**
         * <p>The total quota for log monitoring. Unit: MByte/min.</p>
         * 
         * <strong>example:</strong>
         * <p>150</p>
         */
        @NameInMap("QuotaLimit")
        public Integer quotaLimit;

        /**
         * <p>The quota for log monitoring within the plan. Unit: MByte/min.</p>
         * 
         * <strong>example:</strong>
         * <p>150</p>
         */
        @NameInMap("QuotaPackage")
        public Integer quotaPackage;

        /**
         * <p>The used quota for log monitoring within the plan. Unit: MByte/min.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("QuotaUsed")
        public Integer quotaUsed;

        public static DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaLogMonitor build(java.util.Map<String, ?> map) throws Exception {
            DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaLogMonitor self = new DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaLogMonitor();
            return TeaModel.build(map, self);
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaLogMonitor setQuotaLimit(Integer quotaLimit) {
            this.quotaLimit = quotaLimit;
            return this;
        }
        public Integer getQuotaLimit() {
            return this.quotaLimit;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaLogMonitor setQuotaPackage(Integer quotaPackage) {
            this.quotaPackage = quotaPackage;
            return this;
        }
        public Integer getQuotaPackage() {
            return this.quotaPackage;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaLogMonitor setQuotaUsed(Integer quotaUsed) {
            this.quotaUsed = quotaUsed;
            return this;
        }
        public Integer getQuotaUsed() {
            return this.quotaUsed;
        }

    }

    public static class DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaPhone extends TeaModel {
        /**
         * <p>The total quota for alert phone calls. Unit: calls.</p>
         * 
         * <strong>example:</strong>
         * <p>550</p>
         */
        @NameInMap("QuotaLimit")
        public Integer quotaLimit;

        /**
         * <p>The quota for alert phone call packages. Unit: calls.</p>
         * 
         * <strong>example:</strong>
         * <p>500</p>
         */
        @NameInMap("QuotaPackage")
        public Integer quotaPackage;

        /**
         * <p>The used quota for alert phone call packages. Unit: calls.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("QuotaUsed")
        public Integer quotaUsed;

        public static DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaPhone build(java.util.Map<String, ?> map) throws Exception {
            DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaPhone self = new DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaPhone();
            return TeaModel.build(map, self);
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaPhone setQuotaLimit(Integer quotaLimit) {
            this.quotaLimit = quotaLimit;
            return this;
        }
        public Integer getQuotaLimit() {
            return this.quotaLimit;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaPhone setQuotaPackage(Integer quotaPackage) {
            this.quotaPackage = quotaPackage;
            return this;
        }
        public Integer getQuotaPackage() {
            return this.quotaPackage;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaPhone setQuotaUsed(Integer quotaUsed) {
            this.quotaUsed = quotaUsed;
            return this;
        }
        public Integer getQuotaUsed() {
            return this.quotaUsed;
        }

    }

    public static class DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSMS extends TeaModel {
        /**
         * <p>The total quota for alert text messages. Unit: messages.</p>
         * 
         * <strong>example:</strong>
         * <p>550</p>
         */
        @NameInMap("QuotaLimit")
        public Integer quotaLimit;

        /**
         * <p>The quota for alert text message packages. Unit: messages.</p>
         * 
         * <strong>example:</strong>
         * <p>500</p>
         */
        @NameInMap("QuotaPackage")
        public Integer quotaPackage;

        /**
         * <p>The used quota for alert text message packages. Unit: messages.</p>
         * 
         * <strong>example:</strong>
         * <p>38</p>
         */
        @NameInMap("QuotaUsed")
        public Integer quotaUsed;

        public static DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSMS build(java.util.Map<String, ?> map) throws Exception {
            DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSMS self = new DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSMS();
            return TeaModel.build(map, self);
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSMS setQuotaLimit(Integer quotaLimit) {
            this.quotaLimit = quotaLimit;
            return this;
        }
        public Integer getQuotaLimit() {
            return this.quotaLimit;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSMS setQuotaPackage(Integer quotaPackage) {
            this.quotaPackage = quotaPackage;
            return this;
        }
        public Integer getQuotaPackage() {
            return this.quotaPackage;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSMS setQuotaUsed(Integer quotaUsed) {
            this.quotaUsed = quotaUsed;
            return this;
        }
        public Integer getQuotaUsed() {
            return this.quotaUsed;
        }

    }

    public static class DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorBrowser extends TeaModel {
        /**
         * <p>The total quota for browser probing tasks. Unit: tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("QuotaLimit")
        public Integer quotaLimit;

        /**
         * <p>The quota for browser probing tasks within the plan. Unit: tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("QuotaPackage")
        public Integer quotaPackage;

        /**
         * <p>The used quota for browser probing tasks within the plan. Unit: tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>15</p>
         */
        @NameInMap("QuotaUsed")
        public Integer quotaUsed;

        public static DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorBrowser build(java.util.Map<String, ?> map) throws Exception {
            DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorBrowser self = new DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorBrowser();
            return TeaModel.build(map, self);
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorBrowser setQuotaLimit(Integer quotaLimit) {
            this.quotaLimit = quotaLimit;
            return this;
        }
        public Integer getQuotaLimit() {
            return this.quotaLimit;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorBrowser setQuotaPackage(Integer quotaPackage) {
            this.quotaPackage = quotaPackage;
            return this;
        }
        public Integer getQuotaPackage() {
            return this.quotaPackage;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorBrowser setQuotaUsed(Integer quotaUsed) {
            this.quotaUsed = quotaUsed;
            return this;
        }
        public Integer getQuotaUsed() {
            return this.quotaUsed;
        }

    }

    public static class DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorEcsProbe extends TeaModel {
        /**
         * <p>The total quota for ECS detection points in site monitoring.</p>
         * <blockquote>
         * <p>The maximum number of ECS detection points that can be selected for a single site monitoring task.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("QuotaLimit")
        public Integer quotaLimit;

        /**
         * <p>The quota for ECS detection points in site monitoring within the plan.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("QuotaPackage")
        public Integer quotaPackage;

        /**
         * <p>The used quota for ECS detection points in site monitoring within the plan.</p>
         * <blockquote>
         * <p>The total number of ECS detection points for all created site monitoring tasks.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("QuotaUsed")
        public Integer quotaUsed;

        public static DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorEcsProbe build(java.util.Map<String, ?> map) throws Exception {
            DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorEcsProbe self = new DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorEcsProbe();
            return TeaModel.build(map, self);
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorEcsProbe setQuotaLimit(Integer quotaLimit) {
            this.quotaLimit = quotaLimit;
            return this;
        }
        public Integer getQuotaLimit() {
            return this.quotaLimit;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorEcsProbe setQuotaPackage(Integer quotaPackage) {
            this.quotaPackage = quotaPackage;
            return this;
        }
        public Integer getQuotaPackage() {
            return this.quotaPackage;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorEcsProbe setQuotaUsed(Integer quotaUsed) {
            this.quotaUsed = quotaUsed;
            return this;
        }
        public Integer getQuotaUsed() {
            return this.quotaUsed;
        }

    }

    public static class DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorMobile extends TeaModel {
        /**
         * <p>The total quota for mobile probing tasks. Unit: tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("QuotaLimit")
        public Integer quotaLimit;

        /**
         * <p>The quota for mobile probing tasks within the plan. Unit: tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("QuotaPackage")
        public Integer quotaPackage;

        /**
         * <p>The used quota for mobile probing tasks within the plan. Unit: tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>15</p>
         */
        @NameInMap("QuotaUsed")
        public Integer quotaUsed;

        public static DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorMobile build(java.util.Map<String, ?> map) throws Exception {
            DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorMobile self = new DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorMobile();
            return TeaModel.build(map, self);
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorMobile setQuotaLimit(Integer quotaLimit) {
            this.quotaLimit = quotaLimit;
            return this;
        }
        public Integer getQuotaLimit() {
            return this.quotaLimit;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorMobile setQuotaPackage(Integer quotaPackage) {
            this.quotaPackage = quotaPackage;
            return this;
        }
        public Integer getQuotaPackage() {
            return this.quotaPackage;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorMobile setQuotaUsed(Integer quotaUsed) {
            this.quotaUsed = quotaUsed;
            return this;
        }
        public Integer getQuotaUsed() {
            return this.quotaUsed;
        }

    }

    public static class DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorOperatorProbe extends TeaModel {
        /**
         * <p>The total quota for carrier detection points in site monitoring.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("QuotaLimit")
        public Integer quotaLimit;

        /**
         * <p>The quota for carrier detection points in site monitoring within the plan.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("QuotaPackage")
        public Integer quotaPackage;

        /**
         * <p>The used quota for carrier detection points in site monitoring within the plan.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("QuotaUsed")
        public Integer quotaUsed;

        public static DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorOperatorProbe build(java.util.Map<String, ?> map) throws Exception {
            DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorOperatorProbe self = new DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorOperatorProbe();
            return TeaModel.build(map, self);
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorOperatorProbe setQuotaLimit(Integer quotaLimit) {
            this.quotaLimit = quotaLimit;
            return this;
        }
        public Integer getQuotaLimit() {
            return this.quotaLimit;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorOperatorProbe setQuotaPackage(Integer quotaPackage) {
            this.quotaPackage = quotaPackage;
            return this;
        }
        public Integer getQuotaPackage() {
            return this.quotaPackage;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorOperatorProbe setQuotaUsed(Integer quotaUsed) {
            this.quotaUsed = quotaUsed;
            return this;
        }
        public Integer getQuotaUsed() {
            return this.quotaUsed;
        }

    }

    public static class DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorTask extends TeaModel {
        /**
         * <p>The total quota for site monitoring tasks. Unit: tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>25</p>
         */
        @NameInMap("QuotaLimit")
        public Integer quotaLimit;

        /**
         * <p>The quota for site monitoring tasks within the plan. Unit: tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("QuotaPackage")
        public Integer quotaPackage;

        /**
         * <p>The used quota for site monitoring tasks within the plan. Unit: tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>15</p>
         */
        @NameInMap("QuotaUsed")
        public Integer quotaUsed;

        public static DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorTask build(java.util.Map<String, ?> map) throws Exception {
            DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorTask self = new DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorTask();
            return TeaModel.build(map, self);
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorTask setQuotaLimit(Integer quotaLimit) {
            this.quotaLimit = quotaLimit;
            return this;
        }
        public Integer getQuotaLimit() {
            return this.quotaLimit;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorTask setQuotaPackage(Integer quotaPackage) {
            this.quotaPackage = quotaPackage;
            return this;
        }
        public Integer getQuotaPackage() {
            return this.quotaPackage;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorTask setQuotaUsed(Integer quotaUsed) {
            this.quotaUsed = quotaUsed;
            return this;
        }
        public Integer getQuotaUsed() {
            return this.quotaUsed;
        }

    }

    public static class DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuota extends TeaModel {
        /**
         * <p>The API quota.</p>
         */
        @NameInMap("Api")
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaApi api;

        /**
         * <p>The quota for custom monitoring.</p>
         */
        @NameInMap("CustomMonitor")
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaCustomMonitor customMonitor;

        /**
         * <p>The quota details of Hybrid Cloud Monitoring.</p>
         */
        @NameInMap("EnterpriseQuota")
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaEnterpriseQuota enterpriseQuota;

        /**
         * <p>The quota for event monitoring.</p>
         */
        @NameInMap("EventMonitor")
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaEventMonitor eventMonitor;

        /**
         * <p>The expiration time of the plan. The time is in the ISO 8601 standard YYYY-MM-DD format. The default time zone is UTC+8 (Beijing time).</p>
         * 
         * <strong>example:</strong>
         * <p>2021-02-28</p>
         */
        @NameInMap("ExpireTime")
        public String expireTime;

        /**
         * <p>The ID of the subscription plan.</p>
         * 
         * <strong>example:</strong>
         * <p>cms_edition-cn-n6w20rn****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The quota for log monitoring.</p>
         */
        @NameInMap("LogMonitor")
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaLogMonitor logMonitor;

        /**
         * <p>The quota for alert phone call packages.</p>
         */
        @NameInMap("Phone")
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaPhone phone;

        /**
         * <p>The quota for alert text message packages.</p>
         */
        @NameInMap("SMS")
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSMS SMS;

        /**
         * <p>The quota for browser probing tasks.</p>
         */
        @NameInMap("SiteMonitorBrowser")
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorBrowser siteMonitorBrowser;

        /**
         * <p>The quota for ECS detection points in site monitoring.</p>
         */
        @NameInMap("SiteMonitorEcsProbe")
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorEcsProbe siteMonitorEcsProbe;

        /**
         * <p>The quota for mobile probing tasks.</p>
         */
        @NameInMap("SiteMonitorMobile")
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorMobile siteMonitorMobile;

        /**
         * <p>The quota for carrier detection points in site monitoring.</p>
         */
        @NameInMap("SiteMonitorOperatorProbe")
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorOperatorProbe siteMonitorOperatorProbe;

        /**
         * <p>The quota for site monitoring tasks.</p>
         */
        @NameInMap("SiteMonitorTask")
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorTask siteMonitorTask;

        /**
         * <p>The current edition of CloudMonitor. Valid values:</p>
         * <ul>
         * <li>free: Free Edition.</li>
         * <li>pro: Professional Edition.</li>
         * <li>cms_post: Pay-as-you-go.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>pro</p>
         */
        @NameInMap("SuitInfo")
        public String suitInfo;

        public static DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuota build(java.util.Map<String, ?> map) throws Exception {
            DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuota self = new DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuota();
            return TeaModel.build(map, self);
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuota setApi(DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaApi api) {
            this.api = api;
            return this;
        }
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaApi getApi() {
            return this.api;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuota setCustomMonitor(DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaCustomMonitor customMonitor) {
            this.customMonitor = customMonitor;
            return this;
        }
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaCustomMonitor getCustomMonitor() {
            return this.customMonitor;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuota setEnterpriseQuota(DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaEnterpriseQuota enterpriseQuota) {
            this.enterpriseQuota = enterpriseQuota;
            return this;
        }
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaEnterpriseQuota getEnterpriseQuota() {
            return this.enterpriseQuota;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuota setEventMonitor(DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaEventMonitor eventMonitor) {
            this.eventMonitor = eventMonitor;
            return this;
        }
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaEventMonitor getEventMonitor() {
            return this.eventMonitor;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuota setExpireTime(String expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public String getExpireTime() {
            return this.expireTime;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuota setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuota setLogMonitor(DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaLogMonitor logMonitor) {
            this.logMonitor = logMonitor;
            return this;
        }
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaLogMonitor getLogMonitor() {
            return this.logMonitor;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuota setPhone(DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaPhone phone) {
            this.phone = phone;
            return this;
        }
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaPhone getPhone() {
            return this.phone;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuota setSMS(DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSMS SMS) {
            this.SMS = SMS;
            return this;
        }
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSMS getSMS() {
            return this.SMS;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuota setSiteMonitorBrowser(DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorBrowser siteMonitorBrowser) {
            this.siteMonitorBrowser = siteMonitorBrowser;
            return this;
        }
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorBrowser getSiteMonitorBrowser() {
            return this.siteMonitorBrowser;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuota setSiteMonitorEcsProbe(DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorEcsProbe siteMonitorEcsProbe) {
            this.siteMonitorEcsProbe = siteMonitorEcsProbe;
            return this;
        }
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorEcsProbe getSiteMonitorEcsProbe() {
            return this.siteMonitorEcsProbe;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuota setSiteMonitorMobile(DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorMobile siteMonitorMobile) {
            this.siteMonitorMobile = siteMonitorMobile;
            return this;
        }
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorMobile getSiteMonitorMobile() {
            return this.siteMonitorMobile;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuota setSiteMonitorOperatorProbe(DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorOperatorProbe siteMonitorOperatorProbe) {
            this.siteMonitorOperatorProbe = siteMonitorOperatorProbe;
            return this;
        }
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorOperatorProbe getSiteMonitorOperatorProbe() {
            return this.siteMonitorOperatorProbe;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuota setSiteMonitorTask(DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorTask siteMonitorTask) {
            this.siteMonitorTask = siteMonitorTask;
            return this;
        }
        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuotaSiteMonitorTask getSiteMonitorTask() {
            return this.siteMonitorTask;
        }

        public DescribeMonitorResourceQuotaAttributeResponseBodyResourceQuota setSuitInfo(String suitInfo) {
            this.suitInfo = suitInfo;
            return this;
        }
        public String getSuitInfo() {
            return this.suitInfo;
        }

    }

}
