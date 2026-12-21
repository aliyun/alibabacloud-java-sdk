// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sasrasp20240727.models;

import com.aliyun.tea.*;

public class DescribeSasApplicationsResponseBody extends TeaModel {
    /**
     * <p>The application information.</p>
     */
    @NameInMap("Applications")
    public java.util.List<DescribeSasApplicationsResponseBodyApplications> applications;

    /**
     * <p>This parameter is not returned currently.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>This parameter is not returned currently.</p>
     * 
     * <strong>example:</strong>
     * <p>null</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The unique request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>50F8D79E-DE60-533E-892A-96D6C633D114</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of application groups that meet the query conditions. If a sort field is specified, TotalCount still returns the total number of matched application groups.</p>
     * 
     * <strong>example:</strong>
     * <p>39</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static DescribeSasApplicationsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSasApplicationsResponseBody self = new DescribeSasApplicationsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSasApplicationsResponseBody setApplications(java.util.List<DescribeSasApplicationsResponseBodyApplications> applications) {
        this.applications = applications;
        return this;
    }
    public java.util.List<DescribeSasApplicationsResponseBodyApplications> getApplications() {
        return this.applications;
    }

    public DescribeSasApplicationsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public DescribeSasApplicationsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeSasApplicationsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeSasApplicationsResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeSasApplicationsResponseBodyApplicationsApplicationConfig extends TeaModel {
        /**
         * <p>The detection timeout period. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("CheckTimeout")
        public Long checkTimeout;

        /**
         * <p>The check types.</p>
         */
        @NameInMap("CheckTypes")
        public java.util.List<String> checkTypes;

        /**
         * <p>Specifies whether to disable in-memory webshell detection. This parameter applies only to Java applications. Valid values:</p>
         * <ul>
         * <li>true: Disable detection.</li>
         * <li>false: Enable detection.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("CloseMem")
        public Boolean closeMem;

        /**
         * <p>Specifies whether to disable in-memory webshell detection. This parameter applies only to Java applications. Valid values:</p>
         * <ul>
         * <li>true: Disable detection.</li>
         * <li>false: Enable detection.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("CloseMemEnable")
        public String closeMemEnable;

        /**
         * <p>Specifies whether to disable weakness detection. This parameter applies only to Java application groups. Valid values:</p>
         * <ul>
         * <li>true: Disable detection.</li>
         * <li>false: Enable detection.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("CloseWeak")
        public Boolean closeWeak;

        /**
         * <p>Specifies whether to disable weakness detection. This parameter applies only to Java application groups. Valid values:</p>
         * <ul>
         * <li>true: Disable detection.</li>
         * <li>false: Enable detection.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("CloseWeakEnable")
        public String closeWeakEnable;

        /**
         * <p>The method used to determine the source IP address. A value of default indicates that the default request header configuration is used.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("CustomHeader")
        public String customHeader;

        /**
         * <p>Specifies whether to enable the Java RASP probe to detect the Dubbo protocol. This parameter applies only to Java applications. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         */
        @NameInMap("DubboEnable")
        public Boolean dubboEnable;

        /**
         * <p>The maximum CPU usage ratio in the host or container environment.</p>
         * 
         * <strong>example:</strong>
         * <p>95</p>
         */
        @NameInMap("MonitorCpuMax")
        public Long monitorCpuMax;

        /**
         * <p>The runtime circuit breaking configuration switch. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("MonitorEnable")
        public Boolean monitorEnable;

        /**
         * <p>The lower limit of the remaining JVM heap memory that triggers runtime circuit breaking. Unit: MB.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("MonitorJvmMemoryAvailableMin")
        public Long monitorJvmMemoryAvailableMin;

        /**
         * <p>The maximum percentage of JVM memory usage to monitor. The value is an integer percentage. For example, 95 indicates 95%.</p>
         * 
         * <strong>example:</strong>
         * <p>98</p>
         */
        @NameInMap("MonitorJvmMemoryPercentMax")
        public Long monitorJvmMemoryPercentMax;

        /**
         * <p>The PHP multipart hardening switch. This parameter applies only to PHP application groups. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         */
        @NameInMap("MultipartHardening")
        public Boolean multipartHardening;

        /**
         * <p>The protection pattern. Valid values:</p>
         * <ul>
         * <li>monitor: Monitoring.</li>
         * <li>block: Blocking.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>block</p>
         */
        @NameInMap("ProtectionMode")
        public String protectionMode;

        /**
         * <p>The protection status. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ProtectionSwitch")
        public Boolean protectionSwitch;

        /**
         * <p>The ID of the mitigation policies group.</p>
         * 
         * <strong>example:</strong>
         * <p>65792b190befc52f9e3b****</p>
         */
        @NameInMap("RuleGroupId")
        public String ruleGroupId;

        /**
         * <p>The URL request timeout period. Unit: milliseconds. Default value: 200.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("URLCheckTimeout")
        public Long URLCheckTimeout;

        /**
         * <p>The intelligent whitelisting switch. After this feature is enabled, the large language model can automatically generate intelligent whitelists for alerts generated by the application group to assist in protection. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         */
        @NameInMap("WhitelistAISwitch")
        public Boolean whitelistAISwitch;

        public static DescribeSasApplicationsResponseBodyApplicationsApplicationConfig build(java.util.Map<String, ?> map) throws Exception {
            DescribeSasApplicationsResponseBodyApplicationsApplicationConfig self = new DescribeSasApplicationsResponseBodyApplicationsApplicationConfig();
            return TeaModel.build(map, self);
        }

        public DescribeSasApplicationsResponseBodyApplicationsApplicationConfig setCheckTimeout(Long checkTimeout) {
            this.checkTimeout = checkTimeout;
            return this;
        }
        public Long getCheckTimeout() {
            return this.checkTimeout;
        }

        public DescribeSasApplicationsResponseBodyApplicationsApplicationConfig setCheckTypes(java.util.List<String> checkTypes) {
            this.checkTypes = checkTypes;
            return this;
        }
        public java.util.List<String> getCheckTypes() {
            return this.checkTypes;
        }

        public DescribeSasApplicationsResponseBodyApplicationsApplicationConfig setCloseMem(Boolean closeMem) {
            this.closeMem = closeMem;
            return this;
        }
        public Boolean getCloseMem() {
            return this.closeMem;
        }

        public DescribeSasApplicationsResponseBodyApplicationsApplicationConfig setCloseMemEnable(String closeMemEnable) {
            this.closeMemEnable = closeMemEnable;
            return this;
        }
        public String getCloseMemEnable() {
            return this.closeMemEnable;
        }

        public DescribeSasApplicationsResponseBodyApplicationsApplicationConfig setCloseWeak(Boolean closeWeak) {
            this.closeWeak = closeWeak;
            return this;
        }
        public Boolean getCloseWeak() {
            return this.closeWeak;
        }

        public DescribeSasApplicationsResponseBodyApplicationsApplicationConfig setCloseWeakEnable(String closeWeakEnable) {
            this.closeWeakEnable = closeWeakEnable;
            return this;
        }
        public String getCloseWeakEnable() {
            return this.closeWeakEnable;
        }

        public DescribeSasApplicationsResponseBodyApplicationsApplicationConfig setCustomHeader(String customHeader) {
            this.customHeader = customHeader;
            return this;
        }
        public String getCustomHeader() {
            return this.customHeader;
        }

        public DescribeSasApplicationsResponseBodyApplicationsApplicationConfig setDubboEnable(Boolean dubboEnable) {
            this.dubboEnable = dubboEnable;
            return this;
        }
        public Boolean getDubboEnable() {
            return this.dubboEnable;
        }

        public DescribeSasApplicationsResponseBodyApplicationsApplicationConfig setMonitorCpuMax(Long monitorCpuMax) {
            this.monitorCpuMax = monitorCpuMax;
            return this;
        }
        public Long getMonitorCpuMax() {
            return this.monitorCpuMax;
        }

        public DescribeSasApplicationsResponseBodyApplicationsApplicationConfig setMonitorEnable(Boolean monitorEnable) {
            this.monitorEnable = monitorEnable;
            return this;
        }
        public Boolean getMonitorEnable() {
            return this.monitorEnable;
        }

        public DescribeSasApplicationsResponseBodyApplicationsApplicationConfig setMonitorJvmMemoryAvailableMin(Long monitorJvmMemoryAvailableMin) {
            this.monitorJvmMemoryAvailableMin = monitorJvmMemoryAvailableMin;
            return this;
        }
        public Long getMonitorJvmMemoryAvailableMin() {
            return this.monitorJvmMemoryAvailableMin;
        }

        public DescribeSasApplicationsResponseBodyApplicationsApplicationConfig setMonitorJvmMemoryPercentMax(Long monitorJvmMemoryPercentMax) {
            this.monitorJvmMemoryPercentMax = monitorJvmMemoryPercentMax;
            return this;
        }
        public Long getMonitorJvmMemoryPercentMax() {
            return this.monitorJvmMemoryPercentMax;
        }

        public DescribeSasApplicationsResponseBodyApplicationsApplicationConfig setMultipartHardening(Boolean multipartHardening) {
            this.multipartHardening = multipartHardening;
            return this;
        }
        public Boolean getMultipartHardening() {
            return this.multipartHardening;
        }

        public DescribeSasApplicationsResponseBodyApplicationsApplicationConfig setProtectionMode(String protectionMode) {
            this.protectionMode = protectionMode;
            return this;
        }
        public String getProtectionMode() {
            return this.protectionMode;
        }

        public DescribeSasApplicationsResponseBodyApplicationsApplicationConfig setProtectionSwitch(Boolean protectionSwitch) {
            this.protectionSwitch = protectionSwitch;
            return this;
        }
        public Boolean getProtectionSwitch() {
            return this.protectionSwitch;
        }

        public DescribeSasApplicationsResponseBodyApplicationsApplicationConfig setRuleGroupId(String ruleGroupId) {
            this.ruleGroupId = ruleGroupId;
            return this;
        }
        public String getRuleGroupId() {
            return this.ruleGroupId;
        }

        public DescribeSasApplicationsResponseBodyApplicationsApplicationConfig setURLCheckTimeout(Long URLCheckTimeout) {
            this.URLCheckTimeout = URLCheckTimeout;
            return this;
        }
        public Long getURLCheckTimeout() {
            return this.URLCheckTimeout;
        }

        public DescribeSasApplicationsResponseBodyApplicationsApplicationConfig setWhitelistAISwitch(Boolean whitelistAISwitch) {
            this.whitelistAISwitch = whitelistAISwitch;
            return this;
        }
        public Boolean getWhitelistAISwitch() {
            return this.whitelistAISwitch;
        }

    }

    public static class DescribeSasApplicationsResponseBodyApplications extends TeaModel {
        /**
         * <p>The application configuration.</p>
         */
        @NameInMap("ApplicationConfig")
        public DescribeSasApplicationsResponseBodyApplicationsApplicationConfig applicationConfig;

        /**
         * <p>The application ID.</p>
         * 
         * <strong>example:</strong>
         * <p>67e280fb866f097cf07d****</p>
         */
        @NameInMap("ApplicationId")
        public String applicationId;

        /**
         * <p>The name of the application group.</p>
         * 
         * <strong>example:</strong>
         * <p>PAIMON</p>
         */
        @NameInMap("ApplicationName")
        public String applicationName;

        /**
         * <p>The remark.</p>
         * 
         * <strong>example:</strong>
         * <p>PHP application protection</p>
         */
        @NameInMap("ApplicationNote")
        public String applicationNote;

        /**
         * <p>The application language.</p>
         * 
         * <strong>example:</strong>
         * <p>java</p>
         */
        @NameInMap("RaspType")
        public String raspType;

        public static DescribeSasApplicationsResponseBodyApplications build(java.util.Map<String, ?> map) throws Exception {
            DescribeSasApplicationsResponseBodyApplications self = new DescribeSasApplicationsResponseBodyApplications();
            return TeaModel.build(map, self);
        }

        public DescribeSasApplicationsResponseBodyApplications setApplicationConfig(DescribeSasApplicationsResponseBodyApplicationsApplicationConfig applicationConfig) {
            this.applicationConfig = applicationConfig;
            return this;
        }
        public DescribeSasApplicationsResponseBodyApplicationsApplicationConfig getApplicationConfig() {
            return this.applicationConfig;
        }

        public DescribeSasApplicationsResponseBodyApplications setApplicationId(String applicationId) {
            this.applicationId = applicationId;
            return this;
        }
        public String getApplicationId() {
            return this.applicationId;
        }

        public DescribeSasApplicationsResponseBodyApplications setApplicationName(String applicationName) {
            this.applicationName = applicationName;
            return this;
        }
        public String getApplicationName() {
            return this.applicationName;
        }

        public DescribeSasApplicationsResponseBodyApplications setApplicationNote(String applicationNote) {
            this.applicationNote = applicationNote;
            return this;
        }
        public String getApplicationNote() {
            return this.applicationNote;
        }

        public DescribeSasApplicationsResponseBodyApplications setRaspType(String raspType) {
            this.raspType = raspType;
            return this;
        }
        public String getRaspType() {
            return this.raspType;
        }

    }

}
